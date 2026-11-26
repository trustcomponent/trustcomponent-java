package com.trustcomponent.sdk.exception;

/** No response arrived: timeout, DNS, connection refused. */
public class ConnectionException extends TrustComponentException {

    public ConnectionException(String message, Throwable cause) {
        super(message, 0, null, null, cause);
    }
}
