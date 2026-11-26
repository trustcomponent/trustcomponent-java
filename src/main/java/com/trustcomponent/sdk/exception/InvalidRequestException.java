package com.trustcomponent.sdk.exception;

public class InvalidRequestException extends TrustComponentException {

    public InvalidRequestException(String message, int status, String code, String detail) {
        super(message, status, code, detail, null);
    }
}
