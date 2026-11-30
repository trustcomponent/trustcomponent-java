package com.trustcomponent.sdk;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.trustcomponent.sdk.exception.ConnectionException;
import com.trustcomponent.sdk.exception.TrustComponentException;

import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSession;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.Authenticator;
import java.net.CookieHandler;
import java.net.ProxySelector;
import java.net.URI;
import java.net.http.HttpHeaders;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Consumer;

/**
 * The single HTTP path of the SDK: retries what the API reserves for retries (429 with Retry-After, 502/503/504,
 * no response at all), warns once per deprecated operation and turns every other non-2xx answer into a typed
 * {@link TrustComponentException} before the generated code sees it. Every write carries an Idempotency-Key (the
 * caller's or a new one) that stays the same across the retries, so a retry never acts twice.
 */
final class SdkHttpClient extends HttpClient {

    private static final Set<Integer> RETRYABLE_STATUS = Set.of(502, 503, 504);
    private static final int MAX_RETRY_AFTER_SECONDS = 60;
    private static final Set<String> WRITE_METHODS = Set.of("POST", "PUT", "PATCH", "DELETE");
    private static final String IDEMPOTENCY_KEY = "Idempotency-Key";
    private static final Set<String> WARNED_OPERATIONS = ConcurrentHashMap.newKeySet();
    private static final ObjectMapper JSON = new ObjectMapper();

    private final HttpClient delegate;
    private final int maxRetries;
    private final boolean deprecationWarnings;
    private final Consumer<String> logger;

    SdkHttpClient(HttpClient delegate, int maxRetries, boolean deprecationWarnings, Consumer<String> logger) {
        this.delegate = delegate;
        this.maxRetries = maxRetries;
        this.deprecationWarnings = deprecationWarnings;
        this.logger = logger;
    }

    @Override
    public <T> HttpResponse<T> send(HttpRequest original, HttpResponse.BodyHandler<T> handler) throws IOException, InterruptedException {
        HttpRequest request = withIdempotencyKey(original);
        for (int attempt = 0; ; attempt++) {
            HttpResponse<T> response;
            try {
                response = buffered(delegate.send(request, handler));
            } catch (IOException e) {
                if (attempt < maxRetries) {
                    Thread.sleep(backoffMs(attempt));
                    continue;
                }
                throw new ConnectionException("TrustComponent API not reachable: " + (e.getMessage() != null ? e.getMessage() : e.getClass().getSimpleName()), e);
            }
            warnIfDeprecated(request, response);
            int status = response.statusCode();
            if (status / 100 == 2) return response;

            String body = bodyOf(response.body());
            Integer retryAfter = retryAfterSeconds(response);
            boolean retryable = RETRYABLE_STATUS.contains(status) || (status == 429 && retryAfter != null);
            if (retryable && attempt < maxRetries && (retryAfter == null || retryAfter <= MAX_RETRY_AFTER_SECONDS)) {
                Thread.sleep(retryAfter != null ? retryAfter * 1000L : backoffMs(attempt));
                continue;
            }
            throw TrustComponentException.of(status, problemOf(body), retryAfter);
        }
    }

    @Override
    public <T> CompletableFuture<HttpResponse<T>> sendAsync(HttpRequest request, HttpResponse.BodyHandler<T> handler) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                return send(request, handler);
            } catch (IOException e) {
                throw new ConnectionException("TrustComponent API not reachable: " + (e.getMessage() != null ? e.getMessage() : e.getClass().getSimpleName()), e);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new ConnectionException("Interrupted", e);
            }
        });
    }

    @Override
    public <T> CompletableFuture<HttpResponse<T>> sendAsync(HttpRequest request, HttpResponse.BodyHandler<T> handler, HttpResponse.PushPromiseHandler<T> pushPromiseHandler) {
        return sendAsync(request, handler);
    }

    // HttpRequest.newBuilder(request, filter) needs Java 16; the SDK runs on 11.
    private static HttpRequest withIdempotencyKey(HttpRequest request) {
        if (!WRITE_METHODS.contains(request.method()) || request.headers().firstValue(IDEMPOTENCY_KEY).isPresent()) return request;
        HttpRequest.Builder copy = HttpRequest.newBuilder(request.uri())
                .method(request.method(), request.bodyPublisher().orElse(HttpRequest.BodyPublishers.noBody()))
                .expectContinue(request.expectContinue());
        request.timeout().ifPresent(copy::timeout);
        request.version().ifPresent(copy::version);
        request.headers().map().forEach((name, values) -> values.forEach(value -> copy.header(name, value)));
        return copy.header(IDEMPOTENCY_KEY, UUID.randomUUID().toString()).build();
    }

    // Read here, so a connection lost in the middle of the answer is retried like one lost before it.
    @SuppressWarnings("unchecked")
    private static <T> HttpResponse<T> buffered(HttpResponse<T> response) throws IOException {
        if (response.statusCode() / 100 != 2 || !(response.body() instanceof InputStream)) return response;
        byte[] body;
        try (InputStream in = (InputStream) response.body()) {
            body = in.readAllBytes();
        }
        T bufferedBody = (T) new ByteArrayInputStream(body);
        return new HttpResponse<T>() {
            @Override public int statusCode() { return response.statusCode(); }
            @Override public HttpRequest request() { return response.request(); }
            @Override public Optional<HttpResponse<T>> previousResponse() { return response.previousResponse(); }
            @Override public HttpHeaders headers() { return response.headers(); }
            @Override public T body() { return bufferedBody; }
            @Override public Optional<SSLSession> sslSession() { return response.sslSession(); }
            @Override public URI uri() { return response.uri(); }
            @Override public HttpClient.Version version() { return response.version(); }
        };
    }

    private static long backoffMs(int attempt) {
        return Math.min(500L << attempt, 8000L) + ThreadLocalRandom.current().nextInt(250);
    }

    private static String bodyOf(Object body) throws IOException {
        if (body instanceof InputStream) {
            try (InputStream in = (InputStream) body) {
                return new String(in.readAllBytes(), StandardCharsets.UTF_8);
            }
        }
        if (body instanceof byte[]) return new String((byte[]) body, StandardCharsets.UTF_8);
        return body == null ? null : body.toString();
    }

    @SuppressWarnings("unchecked")
    private static Map<String, Object> problemOf(String body) {
        try {
            return body == null || body.isBlank() ? null : JSON.readValue(body, Map.class);
        } catch (IOException | RuntimeException e) {
            return null;
        }
    }

    private static Integer retryAfterSeconds(HttpResponse<?> response) {
        Optional<String> value = response.headers().firstValue("Retry-After");
        if (value.isEmpty()) return null;
        try {
            return Math.max(0, Integer.parseInt(value.get().trim()));
        } catch (NumberFormatException e) {
            try {
                long seconds = Duration.between(ZonedDateTime.now(), ZonedDateTime.parse(value.get(), DateTimeFormatter.RFC_1123_DATE_TIME)).getSeconds();
                return (int) Math.max(0, seconds);
            } catch (RuntimeException ignored) {
                return null;
            }
        }
    }

    private void warnIfDeprecated(HttpRequest request, HttpResponse<?> response) {
        if (!deprecationWarnings || response.headers().firstValue("Deprecation").isEmpty()) return;
        String operation = request.method() + " " + request.uri().getPath().replaceAll("(?i)[0-9a-f]{8}-[0-9a-f-]{27}", "{id}");
        if (!WARNED_OPERATIONS.add(operation)) return;
        String sunset = response.headers().firstValue("Sunset").map(s -> " and will be switched off on " + s).orElse("");
        logger.accept("TrustComponent: " + operation + " is deprecated" + sunset + ". Update the TrustComponent SDK.");
    }

    @Override public Optional<CookieHandler> cookieHandler() { return delegate.cookieHandler(); }
    @Override public Optional<Duration> connectTimeout() { return delegate.connectTimeout(); }
    @Override public Redirect followRedirects() { return delegate.followRedirects(); }
    @Override public Optional<ProxySelector> proxy() { return delegate.proxy(); }
    @Override public SSLContext sslContext() { return delegate.sslContext(); }
    @Override public SSLParameters sslParameters() { return delegate.sslParameters(); }
    @Override public Optional<Authenticator> authenticator() { return delegate.authenticator(); }
    @Override public Version version() { return delegate.version(); }
    @Override public Optional<Executor> executor() { return delegate.executor(); }
}
