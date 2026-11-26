package com.trustcomponent.sdk.exception;

public class ConflictException extends TrustComponentException {

    public ConflictException(String message, int status, String code, String detail) {
        super(message, status, code, detail, null);
    }
}
