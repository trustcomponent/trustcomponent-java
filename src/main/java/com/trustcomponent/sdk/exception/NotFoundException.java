package com.trustcomponent.sdk.exception;

public class NotFoundException extends TrustComponentException {

    public NotFoundException(String message, int status, String code, String detail) {
        super(message, status, code, detail, null);
    }
}
