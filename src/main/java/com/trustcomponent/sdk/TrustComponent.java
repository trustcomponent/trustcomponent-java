package com.trustcomponent.sdk;

import com.trustcomponent.sdk.generated.ApiClient;
import com.trustcomponent.sdk.generated.modules.AnalyticsModule;
import com.trustcomponent.sdk.generated.modules.MonitoringModule;
import com.trustcomponent.sdk.generated.modules.PlatformModule;
import com.trustcomponent.sdk.generated.modules.SdkVersion;
import com.trustcomponent.sdk.generated.modules.TaxValidationModule;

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
    private final PlatformModule platform;

    public TrustComponent(String apiKey) {
        this(builder(apiKey));
    }

    TrustComponent(TrustComponentBuilder s) {
        String apiKey = s.apiKey == null ? "" : s.apiKey.trim();
        if (apiKey.isEmpty()) throw new IllegalArgumentException("apiKey must not be empty");
        HttpClient.Builder httpBuilder = HttpClient.newBuilder().connectTimeout(s.connectTimeout);
        if (s.proxy != null) httpBuilder.proxy(s.proxy);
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

    private static String sdkHeader(String integration) {
        String json = "{\"sdk\":\"java\",\"version\":\"" + SdkVersion.SDK + "\",\"api\":\"" + SdkVersion.API + "\",\"runtime\":\"java/" + escape(System.getProperty("java.version"))
                + "\",\"os\":\"" + escape(System.getProperty("os.name")) + "\"" + (integration != null ? ",\"integration\":\"" + escape(integration) + "\"" : "") + "}";
        return Base64.getEncoder().encodeToString(json.getBytes(StandardCharsets.UTF_8));
    }

    private static String escape(String value) {
        return value == null ? "" : value.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
