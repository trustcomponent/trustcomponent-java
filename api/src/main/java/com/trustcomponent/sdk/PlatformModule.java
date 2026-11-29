package com.trustcomponent.sdk;

import com.trustcomponent.sdk.client.ApiClient;
import com.trustcomponent.sdk.api.PlatformProjectsApi;
import com.trustcomponent.sdk.api.PlatformEventsApi;

/** The resources of Platform. */
public class PlatformModule {

    private final PlatformProjectsApi projects;
    private final PlatformEventsApi events;

    public PlatformModule(ApiClient apiClient) {
        this.projects = new PlatformProjectsApi(apiClient);
        this.events = new PlatformEventsApi(apiClient);
    }

    public PlatformProjectsApi projects() {
        return projects;
    }

    public PlatformEventsApi events() {
        return events;
    }
}
