package com.trustcomponent.sdk;

import com.trustcomponent.sdk.client.ApiClient;
import com.trustcomponent.sdk.api.AnalyticsServerEventsApi;
import com.trustcomponent.sdk.api.AnalyticsWebsitesApi;

/** The resources of Analytics. */
public class AnalyticsModule {

    private final AnalyticsServerEventsApi serverEvents;
    private final AnalyticsWebsitesApi websites;

    public AnalyticsModule(ApiClient apiClient) {
        this.serverEvents = new AnalyticsServerEventsApi(apiClient);
        this.websites = new AnalyticsWebsitesApi(apiClient);
    }

    public AnalyticsServerEventsApi serverEvents() {
        return serverEvents;
    }

    public AnalyticsWebsitesApi websites() {
        return websites;
    }
}
