
package com.trustcomponent.sdk.api;

import com.trustcomponent.sdk.client.ApiClient;
import com.trustcomponent.sdk.client.ApiException;
import com.trustcomponent.sdk.client.ApiResponse;
import com.trustcomponent.sdk.client.Configuration;
import com.trustcomponent.sdk.client.Pair;

import com.trustcomponent.sdk.model.AnalyticsServerEventBatchCreateParams;
import com.trustcomponent.sdk.model.AnalyticsServerEventBatchResult;
import java.util.UUID;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.http.HttpRequest;
import java.nio.channels.Channels;
import java.nio.channels.Pipe;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

import java.util.ArrayList;
import java.util.StringJoiner;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;


public class AnalyticsServerEventsApi {
  /**
   * Utility class for extending HttpRequest.Builder functionality.
   */
  private static class HttpRequestBuilderExtensions {
    /**
     * Adds additional headers to the provided HttpRequest.Builder. Useful for adding method/endpoint specific headers.
     *
     * @param builder the HttpRequest.Builder to which headers will be added
     * @param headers a map of header names and values to add; may be null
     * @return the same HttpRequest.Builder instance with the additional headers set
     */
    static HttpRequest.Builder withAdditionalHeaders(HttpRequest.Builder builder, Map<String, String> headers) {
        if (headers != null) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                builder.header(entry.getKey(), entry.getValue());
            }
        }
        return builder;
    }
  }
  private final HttpClient memberVarHttpClient;
  private final ObjectMapper memberVarObjectMapper;
  private final String memberVarBaseUri;
  private final Consumer<HttpRequest.Builder> memberVarInterceptor;
  private final Duration memberVarReadTimeout;
  private final Consumer<HttpResponse<InputStream>> memberVarResponseInterceptor;
  private final Consumer<HttpResponse<InputStream>> memberVarAsyncResponseInterceptor;

  public AnalyticsServerEventsApi() {
    this(Configuration.getDefaultApiClient());
  }

  public AnalyticsServerEventsApi(ApiClient apiClient) {
    memberVarHttpClient = apiClient.getHttpClient();
    memberVarObjectMapper = apiClient.getObjectMapper();
    memberVarBaseUri = apiClient.getBaseUri();
    memberVarInterceptor = apiClient.getRequestInterceptor();
    memberVarReadTimeout = apiClient.getReadTimeout();
    memberVarResponseInterceptor = apiClient.getResponseInterceptor();
    memberVarAsyncResponseInterceptor = apiClient.getAsyncResponseInterceptor();
  }


  protected ApiException getApiException(String operationId, HttpResponse<InputStream> response) throws IOException {
    InputStream responseBody = ApiClient.getResponseBody(response);
    String body = null;
    try {
      body = responseBody == null ? null : new String(responseBody.readAllBytes());
    } finally {
      if (responseBody != null) {
        responseBody.close();
      }
    }
    String message = formatExceptionMessage(operationId, response.statusCode(), body);
    return new ApiException(response.statusCode(), message, response.headers(), body);
  }

  private String formatExceptionMessage(String operationId, int statusCode, String body) {
    if (body == null || body.isEmpty()) {
      body = "[no body]";
    }
    return operationId + " call failed with: " + statusCode + " - " + body;
  }

  /**
   * Download file from the given response.
   *
   * @param response Response
   * @return File
   * @throws ApiException If fail to read file content from response and write to disk
   */
  public File downloadFileFromResponse(HttpResponse<InputStream> response, InputStream responseBody) throws ApiException {
    if (responseBody == null) {
      throw new ApiException(new IOException("Response body is empty"));
    }
    try {
      File file = prepareDownloadFile(response);
      java.nio.file.Files.copy(responseBody, file.toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
      return file;
    } catch (IOException e) {
      throw new ApiException(e);
    }
  }

  /**
   * <p>Prepare the file for download from the response.</p>
   *
   * @param response a {@link java.net.http.HttpResponse} object.
   * @return a {@link java.io.File} object.
   * @throws java.io.IOException if any.
   */
  private File prepareDownloadFile(HttpResponse<InputStream> response) throws IOException {
    String filename = null;
    java.util.Optional<String> contentDisposition = response.headers().firstValue("Content-Disposition");
    if (contentDisposition.isPresent() && !"".equals(contentDisposition.get())) {
      // Get filename from the Content-Disposition header.
      java.util.regex.Pattern pattern = java.util.regex.Pattern.compile("filename=['\"]?([^'\"\\s]+)['\"]?");
      java.util.regex.Matcher matcher = pattern.matcher(contentDisposition.get());
      if (matcher.find())
        filename = matcher.group(1);
    }
    File file = null;
    if (filename != null) {
      java.nio.file.Path tempDir = java.nio.file.Files.createTempDirectory("swagger-gen-native");
      java.nio.file.Path filePath = java.nio.file.Files.createFile(tempDir.resolve(filename));
      file = filePath.toFile();
      tempDir.toFile().deleteOnExit();   // best effort cleanup
      file.deleteOnExit(); // best effort cleanup
    } else {
      file = java.nio.file.Files.createTempFile("download-", "").toFile();
      file.deleteOnExit(); // best effort cleanup
    }
    return file;
  }

  /**
   * Accepts a batch of events from a customer backend
   * Verified business events that do not depend on a browser: a completed order, a refund, a signup confirmed by e-mail, a backend error. Authenticated with an API key of the website&#39;s project, or of an agency that reaches it with the Member role. Every event carries a stable id, so a retried batch never creates a second copy. The address and user agent of the request belong to the sending server and are never used for geo, device or bot detection; the end user&#39;s address and user agent are taken from the event only when the backend sends them explicitly, and neither is stored. A purchase sent from the server replaces the browser purchase of the same order id, a browser purchase never replaces a server one. A session that holds only server events counts for goals and revenue, but is no visit: sessions, visitors and bounce rate count sessions with at least one browser event. The server answers 202 as soon as the accepted events are written and lists per reason how many events it dropped. 
   * @param websiteId Id of the website, shown in the website settings next to the site key and listed by getWebsitesV2 (required)
   * @param analyticsServerEventBatchCreateParams The consent the operator vouches for, and the events (required)
   * @return AnalyticsServerEventBatchResult
   * @throws ApiException if fails to make API call
   */
  public AnalyticsServerEventBatchResult createServerEventBatch(UUID websiteId, AnalyticsServerEventBatchCreateParams analyticsServerEventBatchCreateParams) throws ApiException {
    return createServerEventBatch(websiteId, analyticsServerEventBatchCreateParams, null);
  }

  /**
   * Accepts a batch of events from a customer backend
   * Verified business events that do not depend on a browser: a completed order, a refund, a signup confirmed by e-mail, a backend error. Authenticated with an API key of the website&#39;s project, or of an agency that reaches it with the Member role. Every event carries a stable id, so a retried batch never creates a second copy. The address and user agent of the request belong to the sending server and are never used for geo, device or bot detection; the end user&#39;s address and user agent are taken from the event only when the backend sends them explicitly, and neither is stored. A purchase sent from the server replaces the browser purchase of the same order id, a browser purchase never replaces a server one. A session that holds only server events counts for goals and revenue, but is no visit: sessions, visitors and bounce rate count sessions with at least one browser event. The server answers 202 as soon as the accepted events are written and lists per reason how many events it dropped. 
   * @param websiteId Id of the website, shown in the website settings next to the site key and listed by getWebsitesV2 (required)
   * @param analyticsServerEventBatchCreateParams The consent the operator vouches for, and the events (required)
   * @param headers Optional headers to include in the request
   * @return AnalyticsServerEventBatchResult
   * @throws ApiException if fails to make API call
   */
  public AnalyticsServerEventBatchResult createServerEventBatch(UUID websiteId, AnalyticsServerEventBatchCreateParams analyticsServerEventBatchCreateParams, Map<String, String> headers) throws ApiException {
    ApiResponse<AnalyticsServerEventBatchResult> localVarResponse = createServerEventBatchWithHttpInfo(websiteId, analyticsServerEventBatchCreateParams, headers);
    return localVarResponse.getData();
  }

  /**
   * Accepts a batch of events from a customer backend
   * Verified business events that do not depend on a browser: a completed order, a refund, a signup confirmed by e-mail, a backend error. Authenticated with an API key of the website&#39;s project, or of an agency that reaches it with the Member role. Every event carries a stable id, so a retried batch never creates a second copy. The address and user agent of the request belong to the sending server and are never used for geo, device or bot detection; the end user&#39;s address and user agent are taken from the event only when the backend sends them explicitly, and neither is stored. A purchase sent from the server replaces the browser purchase of the same order id, a browser purchase never replaces a server one. A session that holds only server events counts for goals and revenue, but is no visit: sessions, visitors and bounce rate count sessions with at least one browser event. The server answers 202 as soon as the accepted events are written and lists per reason how many events it dropped. 
   * @param websiteId Id of the website, shown in the website settings next to the site key and listed by getWebsitesV2 (required)
   * @param analyticsServerEventBatchCreateParams The consent the operator vouches for, and the events (required)
   * @return ApiResponse&lt;AnalyticsServerEventBatchResult&gt;
   * @throws ApiException if fails to make API call
   */
  public ApiResponse<AnalyticsServerEventBatchResult> createServerEventBatchWithHttpInfo(UUID websiteId, AnalyticsServerEventBatchCreateParams analyticsServerEventBatchCreateParams) throws ApiException {
    return createServerEventBatchWithHttpInfo(websiteId, analyticsServerEventBatchCreateParams, null);
  }

  /**
   * Accepts a batch of events from a customer backend
   * Verified business events that do not depend on a browser: a completed order, a refund, a signup confirmed by e-mail, a backend error. Authenticated with an API key of the website&#39;s project, or of an agency that reaches it with the Member role. Every event carries a stable id, so a retried batch never creates a second copy. The address and user agent of the request belong to the sending server and are never used for geo, device or bot detection; the end user&#39;s address and user agent are taken from the event only when the backend sends them explicitly, and neither is stored. A purchase sent from the server replaces the browser purchase of the same order id, a browser purchase never replaces a server one. A session that holds only server events counts for goals and revenue, but is no visit: sessions, visitors and bounce rate count sessions with at least one browser event. The server answers 202 as soon as the accepted events are written and lists per reason how many events it dropped. 
   * @param websiteId Id of the website, shown in the website settings next to the site key and listed by getWebsitesV2 (required)
   * @param analyticsServerEventBatchCreateParams The consent the operator vouches for, and the events (required)
   * @param headers Optional headers to include in the request
   * @return ApiResponse&lt;AnalyticsServerEventBatchResult&gt;
   * @throws ApiException if fails to make API call
   */
  public ApiResponse<AnalyticsServerEventBatchResult> createServerEventBatchWithHttpInfo(UUID websiteId, AnalyticsServerEventBatchCreateParams analyticsServerEventBatchCreateParams, Map<String, String> headers) throws ApiException {
    HttpRequest.Builder localVarRequestBuilder = createServerEventBatchRequestBuilder(websiteId, analyticsServerEventBatchCreateParams, headers);
    try {
      HttpResponse<InputStream> localVarResponse = memberVarHttpClient.send(
          localVarRequestBuilder.build(),
          HttpResponse.BodyHandlers.ofInputStream());
      if (memberVarResponseInterceptor != null) {
        memberVarResponseInterceptor.accept(localVarResponse);
      }
      InputStream localVarResponseBody = null;
      try {
        if (localVarResponse.statusCode()/ 100 != 2) {
          throw getApiException("createServerEventBatch", localVarResponse);
        }
        localVarResponseBody = ApiClient.getResponseBody(localVarResponse);
        if (localVarResponseBody == null) {
          return new ApiResponse<AnalyticsServerEventBatchResult>(
              localVarResponse.statusCode(),
              localVarResponse.headers().map(),
              null
          );
        }

        
        
        String responseBody = new String(localVarResponseBody.readAllBytes());
        AnalyticsServerEventBatchResult responseValue = responseBody.isBlank()? null: memberVarObjectMapper.readValue(responseBody, new TypeReference<AnalyticsServerEventBatchResult>() {});
        

        return new ApiResponse<AnalyticsServerEventBatchResult>(
            localVarResponse.statusCode(),
            localVarResponse.headers().map(),
            responseValue
        );
      } finally {
        if (localVarResponseBody != null) {
          localVarResponseBody.close();
        }
      }
    } catch (IOException e) {
      throw new com.trustcomponent.sdk.exception.ConnectionException("TrustComponent API answer could not be read: " + e.getMessage(), e);
    }
    catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw new ApiException(e);
    }
  }

  private HttpRequest.Builder createServerEventBatchRequestBuilder(UUID websiteId, AnalyticsServerEventBatchCreateParams analyticsServerEventBatchCreateParams, Map<String, String> headers) throws ApiException {
    // verify the required parameter 'websiteId' is set
    if (websiteId == null) {
      throw new IllegalArgumentException("Missing the required parameter 'websiteId' when calling createServerEventBatch");
    }
    // verify the required parameter 'analyticsServerEventBatchCreateParams' is set
    if (analyticsServerEventBatchCreateParams == null) {
      throw new IllegalArgumentException("Missing the required parameter 'analyticsServerEventBatchCreateParams' when calling createServerEventBatch");
    }

    HttpRequest.Builder localVarRequestBuilder = HttpRequest.newBuilder();

    String localVarPath = "/analytics/v1/websites/{websiteId}/server-events/batches"
        .replace("{websiteId}", ApiClient.urlEncode(websiteId.toString()));

    localVarRequestBuilder.uri(URI.create(memberVarBaseUri + localVarPath));

    localVarRequestBuilder.header("Content-Type", "application/json");
    localVarRequestBuilder.header("Accept", "application/json");

    try {
      byte[] localVarPostBody = memberVarObjectMapper.writeValueAsBytes(analyticsServerEventBatchCreateParams);
      localVarRequestBuilder.method("POST", HttpRequest.BodyPublishers.ofByteArray(localVarPostBody));
    } catch (IOException e) {
      throw new ApiException(e);
    }
    if (memberVarReadTimeout != null) {
      localVarRequestBuilder.timeout(memberVarReadTimeout);
    }
    // Add custom headers if provided
    localVarRequestBuilder = HttpRequestBuilderExtensions.withAdditionalHeaders(localVarRequestBuilder, headers);
    if (memberVarInterceptor != null) {
      memberVarInterceptor.accept(localVarRequestBuilder);
    }
    return localVarRequestBuilder;
  }

}
