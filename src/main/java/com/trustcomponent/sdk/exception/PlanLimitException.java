package com.trustcomponent.sdk.exception;

public class PlanLimitException extends TrustComponentException {

    public PlanLimitException(String message, int status, String code, String detail) {
        super(message, status, code, detail, null);
    }
}
