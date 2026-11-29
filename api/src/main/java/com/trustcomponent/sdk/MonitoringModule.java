package com.trustcomponent.sdk;

import com.trustcomponent.sdk.client.ApiClient;
import com.trustcomponent.sdk.api.MonitoringMonitorsApi;

/** The resources of Monitoring. */
public class MonitoringModule {

    private final MonitoringMonitorsApi monitors;

    public MonitoringModule(ApiClient apiClient) {
        this.monitors = new MonitoringMonitorsApi(apiClient);
    }

    public MonitoringMonitorsApi monitors() {
        return monitors;
    }
}
