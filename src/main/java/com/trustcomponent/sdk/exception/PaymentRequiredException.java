package com.trustcomponent.sdk.exception;

public class PaymentRequiredException extends TrustComponentException {

    public PaymentRequiredException(String message, int status, String code, String detail) {
        super(message, status, code, detail, null);
    }
}
