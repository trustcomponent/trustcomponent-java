

package com.trustcomponent.sdk.client;

import com.trustcomponent.sdk.exception.TrustComponentException;
import java.net.http.HttpHeaders;


// Error statuses already arrive as typed TrustComponentExceptions from SdkHttpClient and an unreadable answer as a
// ConnectionException, so what is left here (an interrupted wait, a missing required argument) is unchecked and never
// forces a caller to declare an exception.
public class ApiException extends TrustComponentException {
    private static final long serialVersionUID = 1L;

    private final HttpHeaders responseHeaders;
    private final String responseBody;

    public ApiException() {
        this((String) null, (Throwable) null, 0, null, null);
    }

    public ApiException(Throwable throwable) {
        this(throwable == null ? null : throwable.toString(), throwable, 0, null, null);
    }

    public ApiException(String message) {
        this(message, (Throwable) null, 0, null, null);
    }

    public ApiException(String message, Throwable throwable, int code, HttpHeaders responseHeaders, String responseBody) {
        super(message, code, null, null, throwable);
        this.responseHeaders = responseHeaders;
        this.responseBody = responseBody;
    }

    public ApiException(String message, int code, HttpHeaders responseHeaders, String responseBody) {
        this(message, (Throwable) null, code, responseHeaders, responseBody);
    }

    public ApiException(String message, Throwable throwable, int code, HttpHeaders responseHeaders) {
        this(message, throwable, code, responseHeaders, null);
    }

    public ApiException(int code, HttpHeaders responseHeaders, String responseBody) {
        this((String) null, (Throwable) null, code, responseHeaders, responseBody);
    }

    public ApiException(int code, String message) {
        this(message, (Throwable) null, code, null, null);
    }

    public ApiException(int code, String message, HttpHeaders responseHeaders, String responseBody) {
        this(message, (Throwable) null, code, responseHeaders, responseBody);
    }

    public HttpHeaders getResponseHeaders() {
        return responseHeaders;
    }

    public String getResponseBody() {
        return responseBody;
    }
}
