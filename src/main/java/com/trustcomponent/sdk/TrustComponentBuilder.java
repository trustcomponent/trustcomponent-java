package com.trustcomponent.sdk;

import java.net.InetSocketAddress;
import java.net.ProxySelector;
import java.time.Duration;
import java.util.function.Consumer;
import java.util.logging.Logger;

public final class TrustComponentBuilder {

    final String apiKey;
    String host = "https://api.trustcomponent.com";
    Duration connectTimeout = Duration.ofSeconds(3);
    Duration timeout = Duration.ofSeconds(10);
    ProxySelector proxy;
    int maxRetries = 2;
    boolean deprecationWarnings = true;
    String integration;
    Consumer<String> logger = Logger.getLogger("com.trustcomponent.sdk")::warning;

    TrustComponentBuilder(String apiKey) {
        this.apiKey = apiKey;
    }

    /** Another API host, e.g. a local stack for tests. */
    public TrustComponentBuilder host(String host) { this.host = host; return this; }

    /** Time to open the connection. */
    public TrustComponentBuilder connectTimeout(Duration connectTimeout) { this.connectTimeout = connectTimeout; return this; }

    /** Time for one attempt, from sending until the answer arrived. */
    public TrustComponentBuilder timeout(Duration timeout) { this.timeout = timeout; return this; }

    public TrustComponentBuilder proxy(String host, int port) { this.proxy = ProxySelector.of(new InetSocketAddress(host, port)); return this; }

    public TrustComponentBuilder proxy(ProxySelector proxy) { this.proxy = proxy; return this; }

    /** Retries after 429 with Retry-After, 502/503/504 and lost connections. 0 switches retries off. */
    public TrustComponentBuilder maxRetries(int maxRetries) { this.maxRetries = Math.max(0, maxRetries); return this; }

    /** Logs a warning once per deprecated operation; off for quiet logs. */
    public TrustComponentBuilder deprecationWarnings(boolean enabled) { this.deprecationWarnings = enabled; return this; }

    /** Name and version of the plugin or product built on the SDK, e.g. {@code wordpress-plugin/1.2.0}. */
    public TrustComponentBuilder integration(String integration) { this.integration = integration; return this; }

    public TrustComponentBuilder logger(Consumer<String> logger) { this.logger = logger; return this; }

    public TrustComponent build() {
        return new TrustComponent(this);
    }
}
