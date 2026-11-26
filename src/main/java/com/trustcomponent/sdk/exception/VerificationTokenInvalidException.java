package com.trustcomponent.sdk.exception;

/** The string is not a token of the TrustCaptcha widget. */
public class VerificationTokenInvalidException extends TrustComponentException {

    public VerificationTokenInvalidException(String message, int status, String code, String detail) {
        super(message, status, code, detail, null);
    }
}
