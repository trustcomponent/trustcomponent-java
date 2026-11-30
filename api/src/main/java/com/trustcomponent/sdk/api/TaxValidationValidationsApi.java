
package com.trustcomponent.sdk.api;

import com.trustcomponent.sdk.client.ApiClient;
import com.trustcomponent.sdk.client.ApiException;
import com.trustcomponent.sdk.client.ApiResponse;
import com.trustcomponent.sdk.client.Configuration;
import com.trustcomponent.sdk.client.Pair;

import com.trustcomponent.sdk.model.TaxValidationValidation;
import com.trustcomponent.sdk.model.TaxValidationValidationBatchCreateParams;
import com.trustcomponent.sdk.model.TaxValidationValidationCreateParams;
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


public class TaxValidationValidationsApi {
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

  public TaxValidationValidationsApi() {
    this(Configuration.getDefaultApiClient());
  }

  public TaxValidationValidationsApi(ApiClient apiClient) {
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
   * Validates a tax identifier for a project
   * Checks one tax identifier against the registry of its country. Most checks finish within the request and answer 201 with the outcome; when the registry is slow or unavailable the answer is 202 with status PENDING, and the result follows by webhook or through getValidationResultV1. A key of an agency validates for each client project it reaches; a key of a project uses its own project id. 
   * @param projectId Id of the project (required)
   * @param taxValidationValidationCreateParams Validation input (required)
   * @return TaxValidationValidation
   * @throws ApiException if fails to make API call
   */
  public TaxValidationValidation createValidation(UUID projectId, TaxValidationValidationCreateParams taxValidationValidationCreateParams) throws ApiException {
    return createValidation(projectId, taxValidationValidationCreateParams, null);
  }

  /**
   * Validates a tax identifier for a project
   * Checks one tax identifier against the registry of its country. Most checks finish within the request and answer 201 with the outcome; when the registry is slow or unavailable the answer is 202 with status PENDING, and the result follows by webhook or through getValidationResultV1. A key of an agency validates for each client project it reaches; a key of a project uses its own project id. 
   * @param projectId Id of the project (required)
   * @param taxValidationValidationCreateParams Validation input (required)
   * @param headers Optional headers to include in the request
   * @return TaxValidationValidation
   * @throws ApiException if fails to make API call
   */
  public TaxValidationValidation createValidation(UUID projectId, TaxValidationValidationCreateParams taxValidationValidationCreateParams, Map<String, String> headers) throws ApiException {
    ApiResponse<TaxValidationValidation> localVarResponse = createValidationWithHttpInfo(projectId, taxValidationValidationCreateParams, headers);
    return localVarResponse.getData();
  }

  /**
   * Validates a tax identifier for a project
   * Checks one tax identifier against the registry of its country. Most checks finish within the request and answer 201 with the outcome; when the registry is slow or unavailable the answer is 202 with status PENDING, and the result follows by webhook or through getValidationResultV1. A key of an agency validates for each client project it reaches; a key of a project uses its own project id. 
   * @param projectId Id of the project (required)
   * @param taxValidationValidationCreateParams Validation input (required)
   * @return ApiResponse&lt;TaxValidationValidation&gt;
   * @throws ApiException if fails to make API call
   */
  public ApiResponse<TaxValidationValidation> createValidationWithHttpInfo(UUID projectId, TaxValidationValidationCreateParams taxValidationValidationCreateParams) throws ApiException {
    return createValidationWithHttpInfo(projectId, taxValidationValidationCreateParams, null);
  }

  /**
   * Validates a tax identifier for a project
   * Checks one tax identifier against the registry of its country. Most checks finish within the request and answer 201 with the outcome; when the registry is slow or unavailable the answer is 202 with status PENDING, and the result follows by webhook or through getValidationResultV1. A key of an agency validates for each client project it reaches; a key of a project uses its own project id. 
   * @param projectId Id of the project (required)
   * @param taxValidationValidationCreateParams Validation input (required)
   * @param headers Optional headers to include in the request
   * @return ApiResponse&lt;TaxValidationValidation&gt;
   * @throws ApiException if fails to make API call
   */
  public ApiResponse<TaxValidationValidation> createValidationWithHttpInfo(UUID projectId, TaxValidationValidationCreateParams taxValidationValidationCreateParams, Map<String, String> headers) throws ApiException {
    HttpRequest.Builder localVarRequestBuilder = createValidationRequestBuilder(projectId, taxValidationValidationCreateParams, headers);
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
          throw getApiException("createValidation", localVarResponse);
        }
        localVarResponseBody = ApiClient.getResponseBody(localVarResponse);
        if (localVarResponseBody == null) {
          return new ApiResponse<TaxValidationValidation>(
              localVarResponse.statusCode(),
              localVarResponse.headers().map(),
              null
          );
        }

        
        
        String responseBody = new String(localVarResponseBody.readAllBytes());
        TaxValidationValidation responseValue = responseBody.isBlank()? null: memberVarObjectMapper.readValue(responseBody, new TypeReference<TaxValidationValidation>() {});
        

        return new ApiResponse<TaxValidationValidation>(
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

  private HttpRequest.Builder createValidationRequestBuilder(UUID projectId, TaxValidationValidationCreateParams taxValidationValidationCreateParams, Map<String, String> headers) throws ApiException {
    // verify the required parameter 'projectId' is set
    if (projectId == null) {
      throw new IllegalArgumentException("Missing the required parameter 'projectId' when calling createValidation");
    }
    // verify the required parameter 'taxValidationValidationCreateParams' is set
    if (taxValidationValidationCreateParams == null) {
      throw new IllegalArgumentException("Missing the required parameter 'taxValidationValidationCreateParams' when calling createValidation");
    }

    HttpRequest.Builder localVarRequestBuilder = HttpRequest.newBuilder();

    String localVarPath = "/taxvalidation/v2/projects/{projectId}/validations"
        .replace("{projectId}", ApiClient.urlEncode(projectId.toString()));

    localVarRequestBuilder.uri(URI.create(memberVarBaseUri + localVarPath));

    localVarRequestBuilder.header("Content-Type", "application/json");
    localVarRequestBuilder.header("Accept", "application/json");

    try {
      byte[] localVarPostBody = memberVarObjectMapper.writeValueAsBytes(taxValidationValidationCreateParams);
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

  /**
   * Submits multiple validation requests for a project in one call
   * Accepts up to 1,000 tax identifiers at once. Every item becomes a validation with status PENDING and is checked in the background; each result arrives by webhook or through getValidationResultV1. The answer lists the validations in the order of the items. A batch is accepted or rejected as a whole: one invalid item rejects all of them. 
   * @param projectId Id of the project (required)
   * @param taxValidationValidationBatchCreateParams Batch of validation inputs (required)
   * @return List&lt;TaxValidationValidation&gt;
   * @throws ApiException if fails to make API call
   */
  public List<TaxValidationValidation> createValidationBatch(UUID projectId, TaxValidationValidationBatchCreateParams taxValidationValidationBatchCreateParams) throws ApiException {
    return createValidationBatch(projectId, taxValidationValidationBatchCreateParams, null);
  }

  /**
   * Submits multiple validation requests for a project in one call
   * Accepts up to 1,000 tax identifiers at once. Every item becomes a validation with status PENDING and is checked in the background; each result arrives by webhook or through getValidationResultV1. The answer lists the validations in the order of the items. A batch is accepted or rejected as a whole: one invalid item rejects all of them. 
   * @param projectId Id of the project (required)
   * @param taxValidationValidationBatchCreateParams Batch of validation inputs (required)
   * @param headers Optional headers to include in the request
   * @return List&lt;TaxValidationValidation&gt;
   * @throws ApiException if fails to make API call
   */
  public List<TaxValidationValidation> createValidationBatch(UUID projectId, TaxValidationValidationBatchCreateParams taxValidationValidationBatchCreateParams, Map<String, String> headers) throws ApiException {
    ApiResponse<List<TaxValidationValidation>> localVarResponse = createValidationBatchWithHttpInfo(projectId, taxValidationValidationBatchCreateParams, headers);
    return localVarResponse.getData();
  }

  /**
   * Submits multiple validation requests for a project in one call
   * Accepts up to 1,000 tax identifiers at once. Every item becomes a validation with status PENDING and is checked in the background; each result arrives by webhook or through getValidationResultV1. The answer lists the validations in the order of the items. A batch is accepted or rejected as a whole: one invalid item rejects all of them. 
   * @param projectId Id of the project (required)
   * @param taxValidationValidationBatchCreateParams Batch of validation inputs (required)
   * @return ApiResponse&lt;List&lt;TaxValidationValidation&gt;&gt;
   * @throws ApiException if fails to make API call
   */
  public ApiResponse<List<TaxValidationValidation>> createValidationBatchWithHttpInfo(UUID projectId, TaxValidationValidationBatchCreateParams taxValidationValidationBatchCreateParams) throws ApiException {
    return createValidationBatchWithHttpInfo(projectId, taxValidationValidationBatchCreateParams, null);
  }

  /**
   * Submits multiple validation requests for a project in one call
   * Accepts up to 1,000 tax identifiers at once. Every item becomes a validation with status PENDING and is checked in the background; each result arrives by webhook or through getValidationResultV1. The answer lists the validations in the order of the items. A batch is accepted or rejected as a whole: one invalid item rejects all of them. 
   * @param projectId Id of the project (required)
   * @param taxValidationValidationBatchCreateParams Batch of validation inputs (required)
   * @param headers Optional headers to include in the request
   * @return ApiResponse&lt;List&lt;TaxValidationValidation&gt;&gt;
   * @throws ApiException if fails to make API call
   */
  public ApiResponse<List<TaxValidationValidation>> createValidationBatchWithHttpInfo(UUID projectId, TaxValidationValidationBatchCreateParams taxValidationValidationBatchCreateParams, Map<String, String> headers) throws ApiException {
    HttpRequest.Builder localVarRequestBuilder = createValidationBatchRequestBuilder(projectId, taxValidationValidationBatchCreateParams, headers);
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
          throw getApiException("createValidationBatch", localVarResponse);
        }
        localVarResponseBody = ApiClient.getResponseBody(localVarResponse);
        if (localVarResponseBody == null) {
          return new ApiResponse<List<TaxValidationValidation>>(
              localVarResponse.statusCode(),
              localVarResponse.headers().map(),
              null
          );
        }

        
        
        String responseBody = new String(localVarResponseBody.readAllBytes());
        List<TaxValidationValidation> responseValue = responseBody.isBlank()? null: memberVarObjectMapper.readValue(responseBody, new TypeReference<List<TaxValidationValidation>>() {});
        

        return new ApiResponse<List<TaxValidationValidation>>(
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

  private HttpRequest.Builder createValidationBatchRequestBuilder(UUID projectId, TaxValidationValidationBatchCreateParams taxValidationValidationBatchCreateParams, Map<String, String> headers) throws ApiException {
    // verify the required parameter 'projectId' is set
    if (projectId == null) {
      throw new IllegalArgumentException("Missing the required parameter 'projectId' when calling createValidationBatch");
    }
    // verify the required parameter 'taxValidationValidationBatchCreateParams' is set
    if (taxValidationValidationBatchCreateParams == null) {
      throw new IllegalArgumentException("Missing the required parameter 'taxValidationValidationBatchCreateParams' when calling createValidationBatch");
    }

    HttpRequest.Builder localVarRequestBuilder = HttpRequest.newBuilder();

    String localVarPath = "/taxvalidation/v2/projects/{projectId}/validations/batch"
        .replace("{projectId}", ApiClient.urlEncode(projectId.toString()));

    localVarRequestBuilder.uri(URI.create(memberVarBaseUri + localVarPath));

    localVarRequestBuilder.header("Content-Type", "application/json");
    localVarRequestBuilder.header("Accept", "application/json");

    try {
      byte[] localVarPostBody = memberVarObjectMapper.writeValueAsBytes(taxValidationValidationBatchCreateParams);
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
