package com.trustcomponent.sdk;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import com.trustcomponent.sdk.exception.TrustComponentException;
import com.trustcomponent.sdk.model.TaxValidationValidationCreateParams;
import com.trustcomponent.sdk.exception.ConflictException;
import com.trustcomponent.sdk.exception.ConnectionException;
import com.trustcomponent.sdk.exception.LockedException;
import com.trustcomponent.sdk.exception.NotFoundException;
import com.trustcomponent.sdk.exception.OperationRetiredException;
import com.trustcomponent.sdk.exception.RateLimitException;
import com.trustcomponent.sdk.exception.VerificationTokenInvalidException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.SSLException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TrustComponentTest {

    private static final String ID = "cc2e2d5e-d1ef-4a7f-a7bd-dec5b37df47a";
    private static final String RESULT = "{\"captchaId\":\"" + ID + "\",\"verificationId\":\"" + ID + "\",\"isVerificationPassed\":true,\"score\":0.3,"
            + "\"decisionType\":\"STANDARD\",\"decisionAction\":\"ALLOW\",\"isGatewayFailoverActive\":false,\"isRiskScoringEnabled\":true,\"isMinimalDataModeEnabled\":false,"
            + "\"origin\":\"https://example.com\",\"ipAddress\":\"1.2.3.4\",\"countryCode\":\"DE\",\"deviceFamily\":\"Desktop\",\"operatingSystem\":\"Linux\",\"browser\":\"Firefox\","
            + "\"verificationStartedAt\":\"2020-01-01T13:30:05.941Z\",\"verificationFinishedAt\":\"2020-01-01T13:30:05.941Z\",\"resultExpiresAt\":\"2020-01-01T13:30:05.941Z\","
            + "\"resultFirstFetchedAt\":\"2020-01-01T13:30:05.941Z\",\"resultLastFetchedAt\":\"2020-01-01T13:30:05.941Z\"}";

    private record Answer(int status, Map<String, String> headers, String body) {}

    private final List<HttpExchange> requests = new CopyOnWriteArrayList<>();
    private final List<String> warnings = new ArrayList<>();
    private HttpServer server;

    private TrustComponent client(Answer... answers) throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            requests.add(exchange);
            Answer answer = answers[Math.min(requests.size() - 1, answers.length - 1)];
            answer.headers.forEach(exchange.getResponseHeaders()::set);
            byte[] body = answer.body.getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(answer.status, body.length == 0 ? -1 : body.length);
            if (body.length > 0) exchange.getResponseBody().write(body);
            exchange.close();
        });
        server.start();
        return TrustComponent.builder("ak_test").host("http://127.0.0.1:" + server.getAddress().getPort()).integration("test-suite/1.0").logger(warnings::add).build();
    }

    @AfterEach
    void stop() {
        if (server != null) server.stop(0);
    }

    private static Answer ok(Map<String, String> headers) {
        return new Answer(200, new java.util.HashMap<>(Map.of("Content-Type", "application/json")) {{ putAll(headers); }}, RESULT);
    }

    private static Answer problem(int status, String code) {
        return new Answer(status, Map.of("Content-Type", "application/problem+json"), "{\"status\":" + status + ",\"code\":\"" + code + "\",\"detail\":\"detail\"}");
    }

    private static String token(boolean clientFailover) {
        return Base64.getEncoder().encodeToString(("{\"verificationId\":\"" + ID + "\",\"clientFailover\":" + clientFailover + "}").getBytes(StandardCharsets.UTF_8));
    }

    @Test
    void everyWriteCarriesOneIdempotencyKeyTheSameOnEveryRetryAndAKeyOfTheCallerWins() throws Exception {
        Answer created = new Answer(201, Map.of("Content-Type", "application/json"), "{\"validationRequestId\":\"" + ID + "\",\"taxIdentifierId\":\"" + ID
                + "\",\"status\":\"PENDING\",\"input\":{\"countryCode\":\"DE\",\"rawValue\":\"DE123456789\",\"scheme\":\"EU_VAT\",\"normalizedValue\":\"DE123456789\",\"customerMetadata\":{}}}");
        var validations = client(new Answer(503, Map.of(), ""), new Answer(502, Map.of(), ""), created, created, created, ok(Map.of())).taxValidation().validations();
        var params = new TaxValidationValidationCreateParams().countryCode("DE").rawValue("DE123456789");

        validations.createValidation(UUID.fromString(ID), params);
        validations.createValidation(UUID.fromString(ID), params);
        validations.createValidation(UUID.fromString(ID), params, Map.of("Idempotency-Key", "order-4711"));
        stop();
        client(ok(Map.of())).captcha().verifications().getResult(UUID.fromString(ID), null);

        List<String> keys = new ArrayList<>();
        requests.forEach(r -> keys.add(r.getRequestHeaders().getFirst("Idempotency-Key")));
        assertTrue(keys.get(0).matches("[0-9a-f]{8}-[0-9a-f]{4}-4[0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12}"), keys.get(0));
        assertEquals(List.of(keys.get(0), keys.get(0), keys.get(0)), keys.subList(0, 3));
        assertTrue(!keys.get(3).equals(keys.get(0)));
        assertEquals("order-4711", keys.get(4));
        assertEquals(null, keys.get(5));
    }

    @Test
    void anIntegrationThatIsNotNameSlashVersionFailsWhenTheClientIsBuilt() {
        var e = assertThrows(IllegalArgumentException.class, () -> TrustComponent.builder("ak_test").integration("My Plugin").build());
        assertTrue(e.getMessage().startsWith("integration must look like name/version"));
        TrustComponent.builder("ak_test").integration("trustcomponent-wordpress-plugin/1.2.3").build();
    }

    @Test
    void proxyUrlWithCredentialsSetsProxyAuthentication() {
        var builder = TrustComponent.builder("ak_test").proxy("http://user:p%40ss@proxy.example.com:3128");
        assertEquals("user", builder.proxyCredentials.getUserName());
        assertEquals("p@ss", new String(builder.proxyCredentials.getPassword()));
        assertNull(TrustComponent.builder("ak_test").proxy("http://proxy.example.com:3128").proxyCredentials);
    }

    @Test
    void sendsKeyUserAgentAndMetadataAndDecodesTheWidgetToken() throws Exception {
        var result = client(ok(Map.of())).captcha().getVerificationResult(token(true));

        assertEquals(true, result.getIsVerificationPassed());
        HttpExchange request = requests.get(0);
        assertEquals("/captcha/v3/verifications/" + ID + "/results", request.getRequestURI().getPath());
        assertEquals("clientFailover=true", request.getRequestURI().getQuery());
        assertEquals("Bearer ak_test", request.getRequestHeaders().getFirst("Authorization"));
        assertTrue(request.getRequestHeaders().getFirst("User-Agent").startsWith("trustcomponent-java/"));
        String metadata = new String(Base64.getDecoder().decode(request.getRequestHeaders().getFirst("TrustComponent-Sdk")), StandardCharsets.UTF_8);
        assertTrue(metadata.contains("\"sdk\":\"java\"") && metadata.contains("\"integration\":\"test-suite/1.0\""), metadata);
    }

    @Test
    void anUnreadableResultIsAConnectionExceptionAndNotRetried() throws Exception {
        TrustComponent tc = client(new Answer(200, Map.of("Content-Type", "application/json"), "<html>proxy login</html>"), ok(Map.of()));
        ConnectionException e = assertThrows(ConnectionException.class, () -> tc.captcha().getVerificationResult(token(false)));
        assertEquals(0, e.getStatus());
        assertNotNull(e.getCause());
        assertEquals(1, requests.size());
    }

    @Test
    void aTlsFailureIsRetriedAndThenAConnectionExceptionWithTheOriginalAsCause() throws Exception {
        AtomicInteger accepted = new AtomicInteger();
        try (ServerSocket plain = new ServerSocket(0, 0, InetAddress.getLoopbackAddress())) {
            Thread fake = new Thread(() -> {
                while (true) {
                    try (Socket socket = plain.accept()) {
                        accepted.incrementAndGet();
                        socket.getInputStream().read(new byte[1024]);
                        socket.getOutputStream().write("HTTP/1.1 400 Bad Request\r\nContent-Length: 0\r\n\r\n".getBytes(StandardCharsets.US_ASCII));
                    } catch (IOException closed) {
                        return;
                    }
                }
            });
            fake.setDaemon(true);
            fake.start();
            TrustComponent tc = TrustComponent.builder("ak_test").host("https://127.0.0.1:" + plain.getLocalPort()).maxRetries(1).build();
            ConnectionException e = assertThrows(ConnectionException.class, () -> tc.captcha().verifications().getResult(UUID.fromString(ID), null));
            assertInstanceOf(SSLException.class, e.getCause());
            assertEquals(2, accepted.get());
        }
    }

    @Test
    void anUnreachableHostIsAConnectionException() throws Exception {
        int port;
        try (ServerSocket socket = new ServerSocket(0, 0, InetAddress.getLoopbackAddress())) {
            port = socket.getLocalPort();
        }
        TrustComponent tc = TrustComponent.builder("ak_test").host("http://127.0.0.1:" + port).maxRetries(0).build();
        ConnectionException e = assertThrows(ConnectionException.class, () -> tc.captcha().verifications().getResult(UUID.fromString(ID), null));
        assertInstanceOf(IOException.class, e.getCause());
    }

    @Test
    void anInvalidWidgetTokenFailsBeforeAnyRequest() throws Exception {
        TrustComponent tc = client(ok(Map.of()));
        assertThrows(VerificationTokenInvalidException.class, () -> tc.captcha().getVerificationResult("not-a-token"));
        assertEquals(0, requests.size());
    }

    @Test
    void retries503And429WithRetryAfterThenSucceeds() throws Exception {
        client(new Answer(503, Map.of(), ""), new Answer(429, Map.of("Retry-After", "0"), ""), ok(Map.of())).captcha().verifications().getResult(UUID.fromString(ID), null);
        assertEquals(3, requests.size());
    }

    @Test
    void a429WithoutRetryAfterIsFinalAndNotRetried() throws Exception {
        TrustComponent tc = client(new Answer(429, Map.of(), ""), ok(Map.of()));
        RateLimitException e = assertThrows(RateLimitException.class, () -> tc.captcha().verifications().getResult(UUID.fromString(ID), null));
        assertEquals(null, e.getRetryAfterSeconds());
        assertEquals(1, requests.size());
    }

    @Test
    void problemDetailsBecomeTypedExceptionsWithTheCodeOfTheApi() throws Exception {
        TrustComponent tc = client(problem(404, "validation_result_not_found"));
        NotFoundException e = assertThrows(NotFoundException.class, () -> tc.taxValidation().validationResults().getValidationResult(UUID.fromString(ID)));
        assertEquals("validation_result_not_found", e.getCode());
    }

    @Test
    void aProjectLockedByTrustComponentIsItsOwnException() throws Exception {
        TrustComponent tc = client(problem(423, "project_locked"));
        LockedException e = assertThrows(LockedException.class, () -> tc.taxValidation().validationResults().getValidationResult(UUID.fromString(ID)));
        assertEquals("project_locked", e.getCode());
    }

    @Test
    void aClientFailoverRejectedByTheGatewayIsAConflict() throws Exception {
        TrustComponent tc = client(new Answer(412, Map.of(), "{\"reason\":\"CLIENT_FAILOVER_REJECTED\"}"));
        assertThrows(ConflictException.class, () -> tc.captcha().getVerificationResult(token(true)));
    }

    @Test
    void aDeprecatedOperationWarnsOnceARetiredOneAsksForAnUpdate() throws Exception {
        Map<String, String> deprecated = Map.of("Deprecation", "@1799971200", "Sunset", "Thu, 15 Jul 2027 00:00:00 GMT");
        TrustComponent tc = client(ok(deprecated), ok(deprecated), problem(410, "operation_retired"));
        tc.captcha().verifications().getResult(UUID.fromString(ID), null);
        tc.captcha().verifications().getResult(UUID.fromString(ID), null);

        assertEquals(1, warnings.size());
        assertTrue(warnings.get(0).contains("15 Jul 2027"));
        assertThrows(OperationRetiredException.class, () -> tc.platform().events().getEvents(null, null, null, null, null));
    }
}
