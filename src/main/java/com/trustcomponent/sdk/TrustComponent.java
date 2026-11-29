package com.trustcomponent.sdk;

import com.trustcomponent.sdk.client.ApiClient;

import java.net.Authenticator;
import java.net.PasswordAuthentication;
import java.net.ProxySelector;
import java.net.URI;
import java.net.http.HttpClient;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

/**
 * Entry point of the SDK. {@code new TrustComponent("ak_…")} is all most integrations need;
 * {@code TrustComponent.builder("ak_…")} changes host, timeouts, proxy, retries and the rest.
 */
public final class TrustComponent {

    public static final String VERSION = SdkVersion.SDK;

    private final CaptchaModule captcha;
    private final AnalyticsModule analytics;
    private final MonitoringModule monitoring;
    private final TaxValidationModule taxValidation;
    private static final java.util.regex.Pattern INTEGRATION = java.util.regex.Pattern.compile("[a-z0-9][a-z0-9._-]{0,49}/\\S{1,32}");
    private static final String TUNNELING_DISABLED_SCHEMES = "jdk.http.auth.tunneling.disabledSchemes";

    private final PlatformModule platform;

    public TrustComponent(String apiKey) {
        this(builder(apiKey));
    }

    TrustComponent(TrustComponentBuilder s) {
        String apiKey = s.apiKey == null ? "" : s.apiKey.trim();
        if (apiKey.isEmpty()) throw new IllegalArgumentException("apiKey must not be empty");
        if (s.integration != null && !INTEGRATION.matcher(s.integration).matches()) throw new IllegalArgumentException("integration must look like name/version, e.g. my-plugin/1.2.0");
        HttpClient.Builder httpBuilder = HttpClient.newBuilder().connectTimeout(s.connectTimeout);
        httpBuilder.proxy(s.proxy != null ? s.proxy : ProxySelector.getDefault());
        if (s.proxyCredentials != null) httpBuilder.authenticator(proxyAuthenticator(s.proxyCredentials));
        HttpClient http = new SdkHttpClient(httpBuilder.build(), s.maxRetries, s.deprecationWarnings, s.logger);
        String sdkHeader = sdkHeader(s.integration);
        ApiClient apiClient = new ApiClient() {
            @Override
            public HttpClient getHttpClient() {
                return http;
            }
        };
        URI host = URI.create(s.host.replaceAll("/+$", ""));
        apiClient.updateBaseUri(host.toString());
        apiClient.setReadTimeout(s.timeout);
        apiClient.setRequestInterceptor(request -> request
                .setHeader("Authorization", "Bearer " + apiKey)
                .setHeader("User-Agent", "trustcomponent-java/" + SdkVersion.SDK)
                .setHeader("TrustComponent-Sdk", sdkHeader));
        this.captcha = new CaptchaModule(apiClient);
        this.analytics = new AnalyticsModule(apiClient);
        this.monitoring = new MonitoringModule(apiClient);
        this.taxValidation = new TaxValidationModule(apiClient);
        this.platform = new PlatformModule(apiClient);
    }

    public static TrustComponentBuilder builder(String apiKey) {
        return new TrustComponentBuilder(apiKey);
    }

    public CaptchaModule captcha() {
        return captcha;
    }

    public AnalyticsModule analytics() {
        return analytics;
    }

    public MonitoringModule monitoring() {
        return monitoring;
    }

    public TaxValidationModule taxValidation() {
        return taxValidation;
    }

    public PlatformModule platform() {
        return platform;
    }

    private static Authenticator proxyAuthenticator(PasswordAuthentication credentials) {

        // the JDK refuses Basic for HTTPS tunnels unless this property says otherwise; an explicit setting of the application wins
        if (System.getProperty(TUNNELING_DISABLED_SCHEMES) == null) System.setProperty(TUNNELING_DISABLED_SCHEMES, "");
        return new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return getRequestorType() == RequestorType.PROXY ? credentials : null;
            }
        };
    }

    private static String sdkHeader(String integration) {
        String json = "{\"sdk\":\"java\",\"version\":\"" + SdkVersion.SDK + "\",\"api\":\"" + SdkVersion.API + "\",\"runtime\":\"java/" + escape(System.getProperty("java.version"))
                + "\",\"os\":\"" + escape(System.getProperty("os.name")) + "\"" + (integration != null ? ",\"integration\":\"" + escape(integration) + "\"" : "") + "}";
        return Base64.getEncoder().encodeToString(json.getBytes(StandardCharsets.UTF_8));
    }

    private static String escape(String value) {
        return value == null ? "" : value.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
