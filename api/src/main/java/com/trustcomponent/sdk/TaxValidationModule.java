package com.trustcomponent.sdk;

import com.trustcomponent.sdk.client.ApiClient;
import com.trustcomponent.sdk.api.TaxValidationValidationsApi;
import com.trustcomponent.sdk.api.TaxValidationSchedulesApi;
import com.trustcomponent.sdk.api.TaxValidationValidationResultsApi;

/** The resources of TaxValidation. */
public class TaxValidationModule {

    private final TaxValidationValidationsApi validations;
    private final TaxValidationSchedulesApi schedules;
    private final TaxValidationValidationResultsApi validationResults;

    public TaxValidationModule(ApiClient apiClient) {
        this.validations = new TaxValidationValidationsApi(apiClient);
        this.schedules = new TaxValidationSchedulesApi(apiClient);
        this.validationResults = new TaxValidationValidationResultsApi(apiClient);
    }

    public TaxValidationValidationsApi validations() {
        return validations;
    }

    public TaxValidationSchedulesApi schedules() {
        return schedules;
    }

    public TaxValidationValidationResultsApi validationResults() {
        return validationResults;
    }
}
