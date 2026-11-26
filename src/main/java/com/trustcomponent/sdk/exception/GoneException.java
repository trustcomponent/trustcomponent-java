package com.trustcomponent.sdk.exception;

public class GoneException extends TrustComponentException {

    public GoneException(String message, int status, String code, String detail) {
        super(message, status, code, detail, null);
    }
}
