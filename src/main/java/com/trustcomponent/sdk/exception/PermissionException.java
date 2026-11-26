package com.trustcomponent.sdk.exception;

public class PermissionException extends TrustComponentException {

    public PermissionException(String message, int status, String code, String detail) {
        super(message, status, code, detail, null);
    }
}
