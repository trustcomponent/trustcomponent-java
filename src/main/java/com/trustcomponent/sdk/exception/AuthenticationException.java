package com.trustcomponent.sdk.exception;

public class AuthenticationException extends TrustComponentException {

    public AuthenticationException(String message, int status, String code, String detail) {
        super(message, status, code, detail, null);
    }
}
