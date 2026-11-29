package com.trustcomponent.sdk.exception;

import java.util.Map;

/** Every error the SDK raises. {@code status} is the HTTP status (0 when no response arrived), {@code code} the stable reason of the API. */
public class TrustComponentException extends RuntimeException {

    private final int status;
    private final String code;
    private final String detail;

    public TrustComponentException(String message, int status, String code, String detail, Throwable cause) {
        super(message, cause);
        this.status = status;
        this.code = code;
        this.detail = detail;
    }

    public int getStatus() {
        return status;
    }

    public String getCode() {
        return code;
    }

    public String getDetail() {
        return detail;
    }

    public static TrustComponentException of(int status, Map<String, Object> problem, Integer retryAfterSeconds) {
        String code = problem != null && problem.get("code") instanceof String ? (String) problem.get("code") : null;
        String detail = problem != null && problem.get("detail") instanceof String ? (String) problem.get("detail") : null;
        String message = status == 407 ? "The proxy answered 407 Proxy Authentication Required: check the proxy credentials" : "TrustComponent API answered " + status + (code != null ? " (" + code + ")" : "") + (detail != null ? ": " + detail : "");
        if (status == 410 && "operation_retired".equals(code)) return new OperationRetiredException(message + ". Update the TrustComponent SDK.", status, code, detail);
        switch (status) {
            case 400: case 422: return new InvalidRequestException(message, status, code, detail);
            case 401: return new AuthenticationException(message, status, code, detail);
            case 402: return new PaymentRequiredException(message, status, code, detail);
            case 403: return new PermissionException(message, status, code, detail);
            case 404: return new NotFoundException(message, status, code, detail);
            case 409: case 412: return new ConflictException(message, status, code, detail);
            case 423: return new LockedException(message, status, code, detail);
            case 410: return new GoneException(message, status, code, detail);
            case 429: return new RateLimitException(message, status, code, detail, retryAfterSeconds);
            default: return status >= 500 ? new ServerException(message, status, code, detail) : new TrustComponentException(message, status, code, detail, null);
        }
    }
}
