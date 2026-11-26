package com.trustcomponent.sdk.exception;

/** The operation was switched off after its sunset. A newer SDK calls its successor. */
public class OperationRetiredException extends TrustComponentException {

    public OperationRetiredException(String message, int status, String code, String detail) {
        super(message, status, code, detail, null);
    }
}
