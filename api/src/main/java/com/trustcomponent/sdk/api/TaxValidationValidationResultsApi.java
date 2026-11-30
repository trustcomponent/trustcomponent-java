
package com.trustcomponent.sdk.api;

import com.trustcomponent.sdk.client.ApiClient;
import com.trustcomponent.sdk.client.ApiException;
import com.trustcomponent.sdk.client.ApiResponse;
import com.trustcomponent.sdk.client.Configuration;
import com.trustcomponent.sdk.client.Pair;

import com.trustcomponent.sdk.model.TaxValidationValidationResult;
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


public class TaxValidationValidationResultsApi {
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

  public TaxValidationValidationResultsApi() {
    this(Configuration.getDefaultApiClient());
  }

  public TaxValidationValidationResultsApi(ApiClient apiClient) {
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
   * Returns a single validation result (e.g. the one referenced in a webhook notification)
   * The result of a finished validation, with the input it was run with, the outcome, what the registry returned and the match verdicts. The result names its project, so any key of the project or of an agency that reaches the project can read it, also while the project is locked. 
   * @param validationResultId Id of the validation result (required)
   * @return TaxValidationValidationResult
   * @throws ApiException if fails to make API call
   */
  public TaxValidationValidationResult getValidationResult(UUID validationResultId) throws ApiException {
    return getValidationResult(validationResultId, null);
  }

  /**
   * Returns a single validation result (e.g. the one referenced in a webhook notification)
   * The result of a finished validation, with the input it was run with, the outcome, what the registry returned and the match verdicts. The result names its project, so any key of the project or of an agency that reaches the project can read it, also while the project is locked. 
   * @param validationResultId Id of the validation result (required)
   * @param headers Optional headers to include in the request
   * @return TaxValidationValidationResult
   * @throws ApiException if fails to make API call
   */
  public TaxValidationValidationResult getValidationResult(UUID validationResultId, Map<String, String> headers) throws ApiException {
    ApiResponse<TaxValidationValidationResult> localVarResponse = getValidationResultWithHttpInfo(validationResultId, headers);
    return localVarResponse.getData();
  }

  /**
   * Returns a single validation result (e.g. the one referenced in a webhook notification)
   * The result of a finished validation, with the input it was run with, the outcome, what the registry returned and the match verdicts. The result names its project, so any key of the project or of an agency that reaches the project can read it, also while the project is locked. 
   * @param validationResultId Id of the validation result (required)
   * @return ApiResponse&lt;TaxValidationValidationResult&gt;
   * @throws ApiException if fails to make API call
   */
  public ApiResponse<TaxValidationValidationResult> getValidationResultWithHttpInfo(UUID validationResultId) throws ApiException {
    return getValidationResultWithHttpInfo(validationResultId, null);
  }

  /**
   * Returns a single validation result (e.g. the one referenced in a webhook notification)
   * The result of a finished validation, with the input it was run with, the outcome, what the registry returned and the match verdicts. The result names its project, so any key of the project or of an agency that reaches the project can read it, also while the project is locked. 
   * @param validationResultId Id of the validation result (required)
   * @param headers Optional headers to include in the request
   * @return ApiResponse&lt;TaxValidationValidationResult&gt;
   * @throws ApiException if fails to make API call
   */
  public ApiResponse<TaxValidationValidationResult> getValidationResultWithHttpInfo(UUID validationResultId, Map<String, String> headers) throws ApiException {
    HttpRequest.Builder localVarRequestBuilder = getValidationResultRequestBuilder(validationResultId, headers);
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
          throw getApiException("getValidationResult", localVarResponse);
        }
        localVarResponseBody = ApiClient.getResponseBody(localVarResponse);
        if (localVarResponseBody == null) {
          return new ApiResponse<TaxValidationValidationResult>(
              localVarResponse.statusCode(),
              localVarResponse.headers().map(),
              null
          );
        }

        
        
        String responseBody = new String(localVarResponseBody.readAllBytes());
        TaxValidationValidationResult responseValue = responseBody.isBlank()? null: memberVarObjectMapper.readValue(responseBody, new TypeReference<TaxValidationValidationResult>() {});
        

        return new ApiResponse<TaxValidationValidationResult>(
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

  private HttpRequest.Builder getValidationResultRequestBuilder(UUID validationResultId, Map<String, String> headers) throws ApiException {
    // verify the required parameter 'validationResultId' is set
    if (validationResultId == null) {
      throw new IllegalArgumentException("Missing the required parameter 'validationResultId' when calling getValidationResult");
    }

    HttpRequest.Builder localVarRequestBuilder = HttpRequest.newBuilder();

    String localVarPath = "/taxvalidation/v2/validation-results/{validationResultId}"
        .replace("{validationResultId}", ApiClient.urlEncode(validationResultId.toString()));

    localVarRequestBuilder.uri(URI.create(memberVarBaseUri + localVarPath));

    localVarRequestBuilder.header("Accept", "application/json");

    localVarRequestBuilder.method("GET", HttpRequest.BodyPublishers.noBody());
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
