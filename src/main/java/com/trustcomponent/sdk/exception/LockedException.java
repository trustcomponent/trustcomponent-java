package com.trustcomponent.sdk.exception;

/** 423: TrustComponent locked the project; only support lifts it. */
public class LockedException extends TrustComponentException {

    public LockedException(String message, int status, String code, String detail) {
        super(message, status, code, detail, null);
    }
}
