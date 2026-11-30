package com.trustcomponent.sdk.exception;

/**
 * No usable response arrived: timeout, DNS, connection refused, TLS failure, or an answer that is not one of the API
 * (e.g. the page of a proxy). The original exception is the {@link #getCause() cause}.
 */
public class ConnectionException extends TrustComponentException {

    public ConnectionException(String message, Throwable cause) {
        super(message, 0, null, null, cause);
    }
}
