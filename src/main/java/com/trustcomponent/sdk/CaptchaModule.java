package com.trustcomponent.sdk;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.trustcomponent.sdk.exception.VerificationTokenInvalidException;
import com.trustcomponent.sdk.generated.ApiClient;
import com.trustcomponent.sdk.generated.ApiException;
import com.trustcomponent.sdk.generated.model.CaptchaVerificationResult;
import com.trustcomponent.sdk.generated.modules.CaptchaModuleBase;

import java.util.Base64;
import java.util.UUID;

public final class CaptchaModule extends CaptchaModuleBase {

    private static final ObjectMapper JSON = new ObjectMapper();

    CaptchaModule(ApiClient apiClient) {
        super(apiClient);
    }

    /**
     * Returns the result of the verification behind a widget token, the one call a form handler needs.
     * When the widget could not reach TrustCaptcha ({@code clientFailover} in the token), the public gateway decides
     * whether the visitor may pass.
     */
    public CaptchaVerificationResult getVerificationResult(String verificationToken) throws ApiException {
        VerificationToken token = parseVerificationToken(verificationToken);
        return verifications().getResult(token.verificationId, token.clientFailover ? Boolean.TRUE : null);
    }

    public static VerificationToken parseVerificationToken(String verificationToken) {
        try {
            JsonNode token = JSON.readTree(Base64.getDecoder().decode(verificationToken.trim()));
            return new VerificationToken(UUID.fromString(token.get("verificationId").asText()), token.path("clientFailover").asBoolean(false));
        } catch (Exception e) {
            throw new VerificationTokenInvalidException("The verification token is not a TrustCaptcha token", 0, "verification_token_invalid", null);
        }
    }

    public static final class VerificationToken {

        public final UUID verificationId;
        public final boolean clientFailover;

        VerificationToken(UUID verificationId, boolean clientFailover) {
            this.verificationId = verificationId;
            this.clientFailover = clientFailover;
        }
    }
}
