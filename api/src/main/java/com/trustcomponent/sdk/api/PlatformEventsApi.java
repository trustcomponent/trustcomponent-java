
package com.trustcomponent.sdk.api;

import com.trustcomponent.sdk.client.ApiClient;
import com.trustcomponent.sdk.client.ApiException;
import com.trustcomponent.sdk.client.ApiResponse;
import com.trustcomponent.sdk.client.Configuration;
import com.trustcomponent.sdk.client.Pair;

import com.trustcomponent.sdk.model.PlatformEventsPage;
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


public class PlatformEventsApi {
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

  public PlatformEventsApi() {
    this(Configuration.getDefaultApiClient());
  }

  public PlatformEventsApi(ApiClient apiClient) {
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
   * Returns the audit log events of a time range
   * Returns the audit log events of the project or agency the API key belongs to, newest first. Events older than the audit log retention of your plan are not returned. To read a time range completely, keep &#x60;from&#x60; and &#x60;to&#x60; fixed and pass the &#x60;nextCursor&#x60; of each response as &#x60;cursor&#x60; of the next request until &#x60;nextCursor&#x60; is null. Paging with &#x60;page&#x60; still works but shifts when new events arrive during the read. 
   * @param from Start of the time range (inclusive), ISO 8601 in UTC. Defaults to 24 hours before &#x60;to&#x60;. (optional)
   * @param to End of the time range (inclusive), ISO 8601 in UTC. Defaults to now. (optional)
   * @param cursor Position to continue after, taken from &#x60;nextCursor&#x60; of the previous response. When set, &#x60;page&#x60; is ignored. (optional)
   * @param page Zero-based page index, ignored when &#x60;cursor&#x60; is set (optional, default to 0)
   * @param pageSize Number of entries per page (optional, default to 100)
   * @return PlatformEventsPage
   * @throws ApiException if fails to make API call
   */
  public PlatformEventsPage getEvents(String from, String to, String cursor, Integer page, Integer pageSize) throws ApiException {
    return getEvents(from, to, cursor, page, pageSize, null);
  }

  /**
   * Returns the audit log events of a time range
   * Returns the audit log events of the project or agency the API key belongs to, newest first. Events older than the audit log retention of your plan are not returned. To read a time range completely, keep &#x60;from&#x60; and &#x60;to&#x60; fixed and pass the &#x60;nextCursor&#x60; of each response as &#x60;cursor&#x60; of the next request until &#x60;nextCursor&#x60; is null. Paging with &#x60;page&#x60; still works but shifts when new events arrive during the read. 
   * @param from Start of the time range (inclusive), ISO 8601 in UTC. Defaults to 24 hours before &#x60;to&#x60;. (optional)
   * @param to End of the time range (inclusive), ISO 8601 in UTC. Defaults to now. (optional)
   * @param cursor Position to continue after, taken from &#x60;nextCursor&#x60; of the previous response. When set, &#x60;page&#x60; is ignored. (optional)
   * @param page Zero-based page index, ignored when &#x60;cursor&#x60; is set (optional, default to 0)
   * @param pageSize Number of entries per page (optional, default to 100)
   * @param headers Optional headers to include in the request
   * @return PlatformEventsPage
   * @throws ApiException if fails to make API call
   */
  public PlatformEventsPage getEvents(String from, String to, String cursor, Integer page, Integer pageSize, Map<String, String> headers) throws ApiException {
    ApiResponse<PlatformEventsPage> localVarResponse = getEventsWithHttpInfo(from, to, cursor, page, pageSize, headers);
    return localVarResponse.getData();
  }

  /**
   * Returns the audit log events of a time range
   * Returns the audit log events of the project or agency the API key belongs to, newest first. Events older than the audit log retention of your plan are not returned. To read a time range completely, keep &#x60;from&#x60; and &#x60;to&#x60; fixed and pass the &#x60;nextCursor&#x60; of each response as &#x60;cursor&#x60; of the next request until &#x60;nextCursor&#x60; is null. Paging with &#x60;page&#x60; still works but shifts when new events arrive during the read. 
   * @param from Start of the time range (inclusive), ISO 8601 in UTC. Defaults to 24 hours before &#x60;to&#x60;. (optional)
   * @param to End of the time range (inclusive), ISO 8601 in UTC. Defaults to now. (optional)
   * @param cursor Position to continue after, taken from &#x60;nextCursor&#x60; of the previous response. When set, &#x60;page&#x60; is ignored. (optional)
   * @param page Zero-based page index, ignored when &#x60;cursor&#x60; is set (optional, default to 0)
   * @param pageSize Number of entries per page (optional, default to 100)
   * @return ApiResponse&lt;PlatformEventsPage&gt;
   * @throws ApiException if fails to make API call
   */
  public ApiResponse<PlatformEventsPage> getEventsWithHttpInfo(String from, String to, String cursor, Integer page, Integer pageSize) throws ApiException {
    return getEventsWithHttpInfo(from, to, cursor, page, pageSize, null);
  }

  /**
   * Returns the audit log events of a time range
   * Returns the audit log events of the project or agency the API key belongs to, newest first. Events older than the audit log retention of your plan are not returned. To read a time range completely, keep &#x60;from&#x60; and &#x60;to&#x60; fixed and pass the &#x60;nextCursor&#x60; of each response as &#x60;cursor&#x60; of the next request until &#x60;nextCursor&#x60; is null. Paging with &#x60;page&#x60; still works but shifts when new events arrive during the read. 
   * @param from Start of the time range (inclusive), ISO 8601 in UTC. Defaults to 24 hours before &#x60;to&#x60;. (optional)
   * @param to End of the time range (inclusive), ISO 8601 in UTC. Defaults to now. (optional)
   * @param cursor Position to continue after, taken from &#x60;nextCursor&#x60; of the previous response. When set, &#x60;page&#x60; is ignored. (optional)
   * @param page Zero-based page index, ignored when &#x60;cursor&#x60; is set (optional, default to 0)
   * @param pageSize Number of entries per page (optional, default to 100)
   * @param headers Optional headers to include in the request
   * @return ApiResponse&lt;PlatformEventsPage&gt;
   * @throws ApiException if fails to make API call
   */
  public ApiResponse<PlatformEventsPage> getEventsWithHttpInfo(String from, String to, String cursor, Integer page, Integer pageSize, Map<String, String> headers) throws ApiException {
    HttpRequest.Builder localVarRequestBuilder = getEventsRequestBuilder(from, to, cursor, page, pageSize, headers);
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
          throw getApiException("getEvents", localVarResponse);
        }
        localVarResponseBody = ApiClient.getResponseBody(localVarResponse);
        if (localVarResponseBody == null) {
          return new ApiResponse<PlatformEventsPage>(
              localVarResponse.statusCode(),
              localVarResponse.headers().map(),
              null
          );
        }

        
        
        String responseBody = new String(localVarResponseBody.readAllBytes());
        PlatformEventsPage responseValue = responseBody.isBlank()? null: memberVarObjectMapper.readValue(responseBody, new TypeReference<PlatformEventsPage>() {});
        

        return new ApiResponse<PlatformEventsPage>(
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

  private HttpRequest.Builder getEventsRequestBuilder(String from, String to, String cursor, Integer page, Integer pageSize, Map<String, String> headers) throws ApiException {

    HttpRequest.Builder localVarRequestBuilder = HttpRequest.newBuilder();

    String localVarPath = "/platform/v1/events";

    List<Pair> localVarQueryParams = new ArrayList<>();
    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    localVarQueryParameterBaseName = "from";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("from", from));
    localVarQueryParameterBaseName = "to";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("to", to));
    localVarQueryParameterBaseName = "cursor";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("cursor", cursor));
    localVarQueryParameterBaseName = "page";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("page", page));
    localVarQueryParameterBaseName = "pageSize";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("pageSize", pageSize));

    if (!localVarQueryParams.isEmpty() || localVarQueryStringJoiner.length() != 0) {
      StringJoiner queryJoiner = new StringJoiner("&");
      localVarQueryParams.forEach(p -> queryJoiner.add(p.getName() + '=' + p.getValue()));
      if (localVarQueryStringJoiner.length() != 0) {
        queryJoiner.add(localVarQueryStringJoiner.toString());
      }
      localVarRequestBuilder.uri(URI.create(memberVarBaseUri + localVarPath + '?' + queryJoiner.toString()));
    } else {
      localVarRequestBuilder.uri(URI.create(memberVarBaseUri + localVarPath));
    }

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

  /**
   * Returns the audit log events of an agency
   * Returns the audit log events of the agency itself, newest first, within the audit log retention of its plan. Only a key of this agency with the Auditor role reads it; client projects are read with getEventsOfProjectV1. Paging works as in getEventsV1. 
   * @param agencyId Id of the agency (required)
   * @param from Start of the time range (inclusive), ISO 8601 in UTC. Defaults to 24 hours before &#x60;to&#x60;. (optional)
   * @param to End of the time range (inclusive), ISO 8601 in UTC. Defaults to now. (optional)
   * @param cursor Position to continue after, taken from &#x60;nextCursor&#x60; of the previous response. When set, &#x60;page&#x60; is ignored. (optional)
   * @param page Zero-based page index, ignored when &#x60;cursor&#x60; is set (optional, default to 0)
   * @param pageSize Number of entries per page (optional, default to 100)
   * @return PlatformEventsPage
   * @throws ApiException if fails to make API call
   */
  public PlatformEventsPage getEventsOfAgency(UUID agencyId, String from, String to, String cursor, Integer page, Integer pageSize) throws ApiException {
    return getEventsOfAgency(agencyId, from, to, cursor, page, pageSize, null);
  }

  /**
   * Returns the audit log events of an agency
   * Returns the audit log events of the agency itself, newest first, within the audit log retention of its plan. Only a key of this agency with the Auditor role reads it; client projects are read with getEventsOfProjectV1. Paging works as in getEventsV1. 
   * @param agencyId Id of the agency (required)
   * @param from Start of the time range (inclusive), ISO 8601 in UTC. Defaults to 24 hours before &#x60;to&#x60;. (optional)
   * @param to End of the time range (inclusive), ISO 8601 in UTC. Defaults to now. (optional)
   * @param cursor Position to continue after, taken from &#x60;nextCursor&#x60; of the previous response. When set, &#x60;page&#x60; is ignored. (optional)
   * @param page Zero-based page index, ignored when &#x60;cursor&#x60; is set (optional, default to 0)
   * @param pageSize Number of entries per page (optional, default to 100)
   * @param headers Optional headers to include in the request
   * @return PlatformEventsPage
   * @throws ApiException if fails to make API call
   */
  public PlatformEventsPage getEventsOfAgency(UUID agencyId, String from, String to, String cursor, Integer page, Integer pageSize, Map<String, String> headers) throws ApiException {
    ApiResponse<PlatformEventsPage> localVarResponse = getEventsOfAgencyWithHttpInfo(agencyId, from, to, cursor, page, pageSize, headers);
    return localVarResponse.getData();
  }

  /**
   * Returns the audit log events of an agency
   * Returns the audit log events of the agency itself, newest first, within the audit log retention of its plan. Only a key of this agency with the Auditor role reads it; client projects are read with getEventsOfProjectV1. Paging works as in getEventsV1. 
   * @param agencyId Id of the agency (required)
   * @param from Start of the time range (inclusive), ISO 8601 in UTC. Defaults to 24 hours before &#x60;to&#x60;. (optional)
   * @param to End of the time range (inclusive), ISO 8601 in UTC. Defaults to now. (optional)
   * @param cursor Position to continue after, taken from &#x60;nextCursor&#x60; of the previous response. When set, &#x60;page&#x60; is ignored. (optional)
   * @param page Zero-based page index, ignored when &#x60;cursor&#x60; is set (optional, default to 0)
   * @param pageSize Number of entries per page (optional, default to 100)
   * @return ApiResponse&lt;PlatformEventsPage&gt;
   * @throws ApiException if fails to make API call
   */
  public ApiResponse<PlatformEventsPage> getEventsOfAgencyWithHttpInfo(UUID agencyId, String from, String to, String cursor, Integer page, Integer pageSize) throws ApiException {
    return getEventsOfAgencyWithHttpInfo(agencyId, from, to, cursor, page, pageSize, null);
  }

  /**
   * Returns the audit log events of an agency
   * Returns the audit log events of the agency itself, newest first, within the audit log retention of its plan. Only a key of this agency with the Auditor role reads it; client projects are read with getEventsOfProjectV1. Paging works as in getEventsV1. 
   * @param agencyId Id of the agency (required)
   * @param from Start of the time range (inclusive), ISO 8601 in UTC. Defaults to 24 hours before &#x60;to&#x60;. (optional)
   * @param to End of the time range (inclusive), ISO 8601 in UTC. Defaults to now. (optional)
   * @param cursor Position to continue after, taken from &#x60;nextCursor&#x60; of the previous response. When set, &#x60;page&#x60; is ignored. (optional)
   * @param page Zero-based page index, ignored when &#x60;cursor&#x60; is set (optional, default to 0)
   * @param pageSize Number of entries per page (optional, default to 100)
   * @param headers Optional headers to include in the request
   * @return ApiResponse&lt;PlatformEventsPage&gt;
   * @throws ApiException if fails to make API call
   */
  public ApiResponse<PlatformEventsPage> getEventsOfAgencyWithHttpInfo(UUID agencyId, String from, String to, String cursor, Integer page, Integer pageSize, Map<String, String> headers) throws ApiException {
    HttpRequest.Builder localVarRequestBuilder = getEventsOfAgencyRequestBuilder(agencyId, from, to, cursor, page, pageSize, headers);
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
          throw getApiException("getEventsOfAgency", localVarResponse);
        }
        localVarResponseBody = ApiClient.getResponseBody(localVarResponse);
        if (localVarResponseBody == null) {
          return new ApiResponse<PlatformEventsPage>(
              localVarResponse.statusCode(),
              localVarResponse.headers().map(),
              null
          );
        }

        
        
        String responseBody = new String(localVarResponseBody.readAllBytes());
        PlatformEventsPage responseValue = responseBody.isBlank()? null: memberVarObjectMapper.readValue(responseBody, new TypeReference<PlatformEventsPage>() {});
        

        return new ApiResponse<PlatformEventsPage>(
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

  private HttpRequest.Builder getEventsOfAgencyRequestBuilder(UUID agencyId, String from, String to, String cursor, Integer page, Integer pageSize, Map<String, String> headers) throws ApiException {
    // verify the required parameter 'agencyId' is set
    if (agencyId == null) {
      throw new IllegalArgumentException("Missing the required parameter 'agencyId' when calling getEventsOfAgency");
    }

    HttpRequest.Builder localVarRequestBuilder = HttpRequest.newBuilder();

    String localVarPath = "/platform/v1/agencies/{agencyId}/events"
        .replace("{agencyId}", ApiClient.urlEncode(agencyId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<>();
    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    localVarQueryParameterBaseName = "from";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("from", from));
    localVarQueryParameterBaseName = "to";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("to", to));
    localVarQueryParameterBaseName = "cursor";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("cursor", cursor));
    localVarQueryParameterBaseName = "page";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("page", page));
    localVarQueryParameterBaseName = "pageSize";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("pageSize", pageSize));

    if (!localVarQueryParams.isEmpty() || localVarQueryStringJoiner.length() != 0) {
      StringJoiner queryJoiner = new StringJoiner("&");
      localVarQueryParams.forEach(p -> queryJoiner.add(p.getName() + '=' + p.getValue()));
      if (localVarQueryStringJoiner.length() != 0) {
        queryJoiner.add(localVarQueryStringJoiner.toString());
      }
      localVarRequestBuilder.uri(URI.create(memberVarBaseUri + localVarPath + '?' + queryJoiner.toString()));
    } else {
      localVarRequestBuilder.uri(URI.create(memberVarBaseUri + localVarPath));
    }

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

  /**
   * Returns the audit log events of a project
   * Returns the audit log events of the project and of all its modules, newest first, within the audit log retention of the project&#39;s plan. A key of a project reads its own project; a key of an agency reads every client project it reaches on which it holds the Auditor role. The audit log stays readable while the project is locked. Paging works as in getEventsV1. 
   * @param projectId Id of the project (required)
   * @param from Start of the time range (inclusive), ISO 8601 in UTC. Defaults to 24 hours before &#x60;to&#x60;. (optional)
   * @param to End of the time range (inclusive), ISO 8601 in UTC. Defaults to now. (optional)
   * @param cursor Position to continue after, taken from &#x60;nextCursor&#x60; of the previous response. When set, &#x60;page&#x60; is ignored. (optional)
   * @param page Zero-based page index, ignored when &#x60;cursor&#x60; is set (optional, default to 0)
   * @param pageSize Number of entries per page (optional, default to 100)
   * @return PlatformEventsPage
   * @throws ApiException if fails to make API call
   */
  public PlatformEventsPage getEventsOfProject(UUID projectId, String from, String to, String cursor, Integer page, Integer pageSize) throws ApiException {
    return getEventsOfProject(projectId, from, to, cursor, page, pageSize, null);
  }

  /**
   * Returns the audit log events of a project
   * Returns the audit log events of the project and of all its modules, newest first, within the audit log retention of the project&#39;s plan. A key of a project reads its own project; a key of an agency reads every client project it reaches on which it holds the Auditor role. The audit log stays readable while the project is locked. Paging works as in getEventsV1. 
   * @param projectId Id of the project (required)
   * @param from Start of the time range (inclusive), ISO 8601 in UTC. Defaults to 24 hours before &#x60;to&#x60;. (optional)
   * @param to End of the time range (inclusive), ISO 8601 in UTC. Defaults to now. (optional)
   * @param cursor Position to continue after, taken from &#x60;nextCursor&#x60; of the previous response. When set, &#x60;page&#x60; is ignored. (optional)
   * @param page Zero-based page index, ignored when &#x60;cursor&#x60; is set (optional, default to 0)
   * @param pageSize Number of entries per page (optional, default to 100)
   * @param headers Optional headers to include in the request
   * @return PlatformEventsPage
   * @throws ApiException if fails to make API call
   */
  public PlatformEventsPage getEventsOfProject(UUID projectId, String from, String to, String cursor, Integer page, Integer pageSize, Map<String, String> headers) throws ApiException {
    ApiResponse<PlatformEventsPage> localVarResponse = getEventsOfProjectWithHttpInfo(projectId, from, to, cursor, page, pageSize, headers);
    return localVarResponse.getData();
  }

  /**
   * Returns the audit log events of a project
   * Returns the audit log events of the project and of all its modules, newest first, within the audit log retention of the project&#39;s plan. A key of a project reads its own project; a key of an agency reads every client project it reaches on which it holds the Auditor role. The audit log stays readable while the project is locked. Paging works as in getEventsV1. 
   * @param projectId Id of the project (required)
   * @param from Start of the time range (inclusive), ISO 8601 in UTC. Defaults to 24 hours before &#x60;to&#x60;. (optional)
   * @param to End of the time range (inclusive), ISO 8601 in UTC. Defaults to now. (optional)
   * @param cursor Position to continue after, taken from &#x60;nextCursor&#x60; of the previous response. When set, &#x60;page&#x60; is ignored. (optional)
   * @param page Zero-based page index, ignored when &#x60;cursor&#x60; is set (optional, default to 0)
   * @param pageSize Number of entries per page (optional, default to 100)
   * @return ApiResponse&lt;PlatformEventsPage&gt;
   * @throws ApiException if fails to make API call
   */
  public ApiResponse<PlatformEventsPage> getEventsOfProjectWithHttpInfo(UUID projectId, String from, String to, String cursor, Integer page, Integer pageSize) throws ApiException {
    return getEventsOfProjectWithHttpInfo(projectId, from, to, cursor, page, pageSize, null);
  }

  /**
   * Returns the audit log events of a project
   * Returns the audit log events of the project and of all its modules, newest first, within the audit log retention of the project&#39;s plan. A key of a project reads its own project; a key of an agency reads every client project it reaches on which it holds the Auditor role. The audit log stays readable while the project is locked. Paging works as in getEventsV1. 
   * @param projectId Id of the project (required)
   * @param from Start of the time range (inclusive), ISO 8601 in UTC. Defaults to 24 hours before &#x60;to&#x60;. (optional)
   * @param to End of the time range (inclusive), ISO 8601 in UTC. Defaults to now. (optional)
   * @param cursor Position to continue after, taken from &#x60;nextCursor&#x60; of the previous response. When set, &#x60;page&#x60; is ignored. (optional)
   * @param page Zero-based page index, ignored when &#x60;cursor&#x60; is set (optional, default to 0)
   * @param pageSize Number of entries per page (optional, default to 100)
   * @param headers Optional headers to include in the request
   * @return ApiResponse&lt;PlatformEventsPage&gt;
   * @throws ApiException if fails to make API call
   */
  public ApiResponse<PlatformEventsPage> getEventsOfProjectWithHttpInfo(UUID projectId, String from, String to, String cursor, Integer page, Integer pageSize, Map<String, String> headers) throws ApiException {
    HttpRequest.Builder localVarRequestBuilder = getEventsOfProjectRequestBuilder(projectId, from, to, cursor, page, pageSize, headers);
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
          throw getApiException("getEventsOfProject", localVarResponse);
        }
        localVarResponseBody = ApiClient.getResponseBody(localVarResponse);
        if (localVarResponseBody == null) {
          return new ApiResponse<PlatformEventsPage>(
              localVarResponse.statusCode(),
              localVarResponse.headers().map(),
              null
          );
        }

        
        
        String responseBody = new String(localVarResponseBody.readAllBytes());
        PlatformEventsPage responseValue = responseBody.isBlank()? null: memberVarObjectMapper.readValue(responseBody, new TypeReference<PlatformEventsPage>() {});
        

        return new ApiResponse<PlatformEventsPage>(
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

  private HttpRequest.Builder getEventsOfProjectRequestBuilder(UUID projectId, String from, String to, String cursor, Integer page, Integer pageSize, Map<String, String> headers) throws ApiException {
    // verify the required parameter 'projectId' is set
    if (projectId == null) {
      throw new IllegalArgumentException("Missing the required parameter 'projectId' when calling getEventsOfProject");
    }

    HttpRequest.Builder localVarRequestBuilder = HttpRequest.newBuilder();

    String localVarPath = "/platform/v1/projects/{projectId}/events"
        .replace("{projectId}", ApiClient.urlEncode(projectId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<>();
    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    localVarQueryParameterBaseName = "from";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("from", from));
    localVarQueryParameterBaseName = "to";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("to", to));
    localVarQueryParameterBaseName = "cursor";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("cursor", cursor));
    localVarQueryParameterBaseName = "page";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("page", page));
    localVarQueryParameterBaseName = "pageSize";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("pageSize", pageSize));

    if (!localVarQueryParams.isEmpty() || localVarQueryStringJoiner.length() != 0) {
      StringJoiner queryJoiner = new StringJoiner("&");
      localVarQueryParams.forEach(p -> queryJoiner.add(p.getName() + '=' + p.getValue()));
      if (localVarQueryStringJoiner.length() != 0) {
        queryJoiner.add(localVarQueryStringJoiner.toString());
      }
      localVarRequestBuilder.uri(URI.create(memberVarBaseUri + localVarPath + '?' + queryJoiner.toString()));
    } else {
      localVarRequestBuilder.uri(URI.create(memberVarBaseUri + localVarPath));
    }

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
