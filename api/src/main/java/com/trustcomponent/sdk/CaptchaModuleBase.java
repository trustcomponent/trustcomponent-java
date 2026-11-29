package com.trustcomponent.sdk;

import com.trustcomponent.sdk.client.ApiClient;
import com.trustcomponent.sdk.api.CaptchaVerificationsApi;

/** The resources of Captcha. */
public abstract class CaptchaModuleBase {

    private final CaptchaVerificationsApi verifications;

    protected CaptchaModuleBase(ApiClient apiClient) {
        this.verifications = new CaptchaVerificationsApi(apiClient);
    }

    public CaptchaVerificationsApi verifications() {
        return verifications;
    }
}
