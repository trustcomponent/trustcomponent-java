package com.trustcomponent.sdk.exception;

public class RateLimitException extends TrustComponentException {

    private final Integer retryAfterSeconds;

    public RateLimitException(String message, int status, String code, String detail, Integer retryAfterSeconds) {
        super(message, status, code, detail, null);
        this.retryAfterSeconds = retryAfterSeconds;
    }

    /** Seconds the API asked to wait, or {@code null} when the limit is final (the captcha retrieval limit). */
    public Integer getRetryAfterSeconds() {
        return retryAfterSeconds;
    }
}
