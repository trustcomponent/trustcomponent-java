package com.trustcomponent.sdk.exception;

public class ServerException extends TrustComponentException {

    public ServerException(String message, int status, String code, String detail) {
        super(message, status, code, detail, null);
    }
}
