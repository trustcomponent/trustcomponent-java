
package com.trustcomponent.sdk.api;

import com.trustcomponent.sdk.client.ApiClient;
import com.trustcomponent.sdk.client.ApiException;
import com.trustcomponent.sdk.client.ApiResponse;
import com.trustcomponent.sdk.client.Configuration;
import com.trustcomponent.sdk.client.Pair;

import com.trustcomponent.sdk.model.AnalyticsRealtime;
import com.trustcomponent.sdk.model.AnalyticsStatsBreakdown;
import com.trustcomponent.sdk.model.AnalyticsStatsConversions;
import com.trustcomponent.sdk.model.AnalyticsStatsDimensionEnum;
import com.trustcomponent.sdk.model.AnalyticsStatsFilterMatchModeEnum;
import com.trustcomponent.sdk.model.AnalyticsStatsGranularityEnum;
import com.trustcomponent.sdk.model.AnalyticsStatsOverview;
import com.trustcomponent.sdk.model.AnalyticsStatsTimeseries;
import com.trustcomponent.sdk.model.AnalyticsWebsitesPage;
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


public class AnalyticsWebsitesApi {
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

  public AnalyticsWebsitesApi() {
    this(Configuration.getDefaultApiClient());
  }

  public AnalyticsWebsitesApi(ApiClient apiClient) {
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
   * Returns the visitors active right now
   * Sessions active in the last five minutes, the pages they are on, and the pageviews of each of the last thirty minutes. 
   * @param websiteId Id of the website, shown in the website settings next to the site key and listed by getWebsitesV2 (required)
   * @return AnalyticsRealtime
   * @throws ApiException if fails to make API call
   */
  public AnalyticsRealtime getWebsiteRealtime(UUID websiteId) throws ApiException {
    return getWebsiteRealtime(websiteId, null);
  }

  /**
   * Returns the visitors active right now
   * Sessions active in the last five minutes, the pages they are on, and the pageviews of each of the last thirty minutes. 
   * @param websiteId Id of the website, shown in the website settings next to the site key and listed by getWebsitesV2 (required)
   * @param headers Optional headers to include in the request
   * @return AnalyticsRealtime
   * @throws ApiException if fails to make API call
   */
  public AnalyticsRealtime getWebsiteRealtime(UUID websiteId, Map<String, String> headers) throws ApiException {
    ApiResponse<AnalyticsRealtime> localVarResponse = getWebsiteRealtimeWithHttpInfo(websiteId, headers);
    return localVarResponse.getData();
  }

  /**
   * Returns the visitors active right now
   * Sessions active in the last five minutes, the pages they are on, and the pageviews of each of the last thirty minutes. 
   * @param websiteId Id of the website, shown in the website settings next to the site key and listed by getWebsitesV2 (required)
   * @return ApiResponse&lt;AnalyticsRealtime&gt;
   * @throws ApiException if fails to make API call
   */
  public ApiResponse<AnalyticsRealtime> getWebsiteRealtimeWithHttpInfo(UUID websiteId) throws ApiException {
    return getWebsiteRealtimeWithHttpInfo(websiteId, null);
  }

  /**
   * Returns the visitors active right now
   * Sessions active in the last five minutes, the pages they are on, and the pageviews of each of the last thirty minutes. 
   * @param websiteId Id of the website, shown in the website settings next to the site key and listed by getWebsitesV2 (required)
   * @param headers Optional headers to include in the request
   * @return ApiResponse&lt;AnalyticsRealtime&gt;
   * @throws ApiException if fails to make API call
   */
  public ApiResponse<AnalyticsRealtime> getWebsiteRealtimeWithHttpInfo(UUID websiteId, Map<String, String> headers) throws ApiException {
    HttpRequest.Builder localVarRequestBuilder = getWebsiteRealtimeRequestBuilder(websiteId, headers);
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
          throw getApiException("getWebsiteRealtime", localVarResponse);
        }
        localVarResponseBody = ApiClient.getResponseBody(localVarResponse);
        if (localVarResponseBody == null) {
          return new ApiResponse<AnalyticsRealtime>(
              localVarResponse.statusCode(),
              localVarResponse.headers().map(),
              null
          );
        }

        
        
        String responseBody = new String(localVarResponseBody.readAllBytes());
        AnalyticsRealtime responseValue = responseBody.isBlank()? null: memberVarObjectMapper.readValue(responseBody, new TypeReference<AnalyticsRealtime>() {});
        

        return new ApiResponse<AnalyticsRealtime>(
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

  private HttpRequest.Builder getWebsiteRealtimeRequestBuilder(UUID websiteId, Map<String, String> headers) throws ApiException {
    // verify the required parameter 'websiteId' is set
    if (websiteId == null) {
      throw new IllegalArgumentException("Missing the required parameter 'websiteId' when calling getWebsiteRealtime");
    }

    HttpRequest.Builder localVarRequestBuilder = HttpRequest.newBuilder();

    String localVarPath = "/analytics/v1/websites/{websiteId}/realtime"
        .replace("{websiteId}", ApiClient.urlEncode(websiteId.toString()));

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

  /**
   * Returns the key figures of a website split by one dimension
   * The values of one dimension — pages, sources, campaigns, countries, browsers, … — largest first, each with its key figures. Rows of the PATH dimension also carry entrances, exits and time on the page. 
   * @param websiteId Id of the website, shown in the website settings next to the site key and listed by getWebsitesV2 (required)
   * @param dimension Dimension the figures are split by (required)
   * @param from Start of the range, inclusive, as an ISO 8601 timestamp in UTC. A start inside an hour, or for ranges longer than 72 hours inside a day of the website&#39;s time zone, moves forward to the next full hour or midnight; the response names the range that was used (required)
   * @param to End of the range, exclusive, as an ISO 8601 timestamp in UTC (required)
   * @param filter Filter written as &#x60;dimension:operator:value&#x60;, for example &#x60;PATH:STARTS_WITH:/blog&#x60; or &#x60;COUNTRY:IS:DE&#x60;; the parameter may be repeated. Filters on different dimensions must all match, filters on the same dimension are alternatives. Dimensions are those of StatsDimensionEnumV1, operators those of StatsFilterOperatorEnumV1.  (optional)
   * @param page Zero-based page index (optional, default to 0)
   * @param pageSize Number of entries per page (optional, default to 100)
   * @return AnalyticsStatsBreakdown
   * @throws ApiException if fails to make API call
   */
  public AnalyticsStatsBreakdown getWebsiteStatsBreakdowns(UUID websiteId, AnalyticsStatsDimensionEnum dimension, String from, String to, List<String> filter, Integer page, Integer pageSize) throws ApiException {
    return getWebsiteStatsBreakdowns(websiteId, dimension, from, to, filter, page, pageSize, null);
  }

  /**
   * Returns the key figures of a website split by one dimension
   * The values of one dimension — pages, sources, campaigns, countries, browsers, … — largest first, each with its key figures. Rows of the PATH dimension also carry entrances, exits and time on the page. 
   * @param websiteId Id of the website, shown in the website settings next to the site key and listed by getWebsitesV2 (required)
   * @param dimension Dimension the figures are split by (required)
   * @param from Start of the range, inclusive, as an ISO 8601 timestamp in UTC. A start inside an hour, or for ranges longer than 72 hours inside a day of the website&#39;s time zone, moves forward to the next full hour or midnight; the response names the range that was used (required)
   * @param to End of the range, exclusive, as an ISO 8601 timestamp in UTC (required)
   * @param filter Filter written as &#x60;dimension:operator:value&#x60;, for example &#x60;PATH:STARTS_WITH:/blog&#x60; or &#x60;COUNTRY:IS:DE&#x60;; the parameter may be repeated. Filters on different dimensions must all match, filters on the same dimension are alternatives. Dimensions are those of StatsDimensionEnumV1, operators those of StatsFilterOperatorEnumV1.  (optional)
   * @param page Zero-based page index (optional, default to 0)
   * @param pageSize Number of entries per page (optional, default to 100)
   * @param headers Optional headers to include in the request
   * @return AnalyticsStatsBreakdown
   * @throws ApiException if fails to make API call
   */
  public AnalyticsStatsBreakdown getWebsiteStatsBreakdowns(UUID websiteId, AnalyticsStatsDimensionEnum dimension, String from, String to, List<String> filter, Integer page, Integer pageSize, Map<String, String> headers) throws ApiException {
    ApiResponse<AnalyticsStatsBreakdown> localVarResponse = getWebsiteStatsBreakdownsWithHttpInfo(websiteId, dimension, from, to, filter, page, pageSize, headers);
    return localVarResponse.getData();
  }

  /**
   * Returns the key figures of a website split by one dimension
   * The values of one dimension — pages, sources, campaigns, countries, browsers, … — largest first, each with its key figures. Rows of the PATH dimension also carry entrances, exits and time on the page. 
   * @param websiteId Id of the website, shown in the website settings next to the site key and listed by getWebsitesV2 (required)
   * @param dimension Dimension the figures are split by (required)
   * @param from Start of the range, inclusive, as an ISO 8601 timestamp in UTC. A start inside an hour, or for ranges longer than 72 hours inside a day of the website&#39;s time zone, moves forward to the next full hour or midnight; the response names the range that was used (required)
   * @param to End of the range, exclusive, as an ISO 8601 timestamp in UTC (required)
   * @param filter Filter written as &#x60;dimension:operator:value&#x60;, for example &#x60;PATH:STARTS_WITH:/blog&#x60; or &#x60;COUNTRY:IS:DE&#x60;; the parameter may be repeated. Filters on different dimensions must all match, filters on the same dimension are alternatives. Dimensions are those of StatsDimensionEnumV1, operators those of StatsFilterOperatorEnumV1.  (optional)
   * @param page Zero-based page index (optional, default to 0)
   * @param pageSize Number of entries per page (optional, default to 100)
   * @return ApiResponse&lt;AnalyticsStatsBreakdown&gt;
   * @throws ApiException if fails to make API call
   */
  public ApiResponse<AnalyticsStatsBreakdown> getWebsiteStatsBreakdownsWithHttpInfo(UUID websiteId, AnalyticsStatsDimensionEnum dimension, String from, String to, List<String> filter, Integer page, Integer pageSize) throws ApiException {
    return getWebsiteStatsBreakdownsWithHttpInfo(websiteId, dimension, from, to, filter, page, pageSize, null);
  }

  /**
   * Returns the key figures of a website split by one dimension
   * The values of one dimension — pages, sources, campaigns, countries, browsers, … — largest first, each with its key figures. Rows of the PATH dimension also carry entrances, exits and time on the page. 
   * @param websiteId Id of the website, shown in the website settings next to the site key and listed by getWebsitesV2 (required)
   * @param dimension Dimension the figures are split by (required)
   * @param from Start of the range, inclusive, as an ISO 8601 timestamp in UTC. A start inside an hour, or for ranges longer than 72 hours inside a day of the website&#39;s time zone, moves forward to the next full hour or midnight; the response names the range that was used (required)
   * @param to End of the range, exclusive, as an ISO 8601 timestamp in UTC (required)
   * @param filter Filter written as &#x60;dimension:operator:value&#x60;, for example &#x60;PATH:STARTS_WITH:/blog&#x60; or &#x60;COUNTRY:IS:DE&#x60;; the parameter may be repeated. Filters on different dimensions must all match, filters on the same dimension are alternatives. Dimensions are those of StatsDimensionEnumV1, operators those of StatsFilterOperatorEnumV1.  (optional)
   * @param page Zero-based page index (optional, default to 0)
   * @param pageSize Number of entries per page (optional, default to 100)
   * @param headers Optional headers to include in the request
   * @return ApiResponse&lt;AnalyticsStatsBreakdown&gt;
   * @throws ApiException if fails to make API call
   */
  public ApiResponse<AnalyticsStatsBreakdown> getWebsiteStatsBreakdownsWithHttpInfo(UUID websiteId, AnalyticsStatsDimensionEnum dimension, String from, String to, List<String> filter, Integer page, Integer pageSize, Map<String, String> headers) throws ApiException {
    HttpRequest.Builder localVarRequestBuilder = getWebsiteStatsBreakdownsRequestBuilder(websiteId, dimension, from, to, filter, page, pageSize, headers);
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
          throw getApiException("getWebsiteStatsBreakdowns", localVarResponse);
        }
        localVarResponseBody = ApiClient.getResponseBody(localVarResponse);
        if (localVarResponseBody == null) {
          return new ApiResponse<AnalyticsStatsBreakdown>(
              localVarResponse.statusCode(),
              localVarResponse.headers().map(),
              null
          );
        }

        
        
        String responseBody = new String(localVarResponseBody.readAllBytes());
        AnalyticsStatsBreakdown responseValue = responseBody.isBlank()? null: memberVarObjectMapper.readValue(responseBody, new TypeReference<AnalyticsStatsBreakdown>() {});
        

        return new ApiResponse<AnalyticsStatsBreakdown>(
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

  private HttpRequest.Builder getWebsiteStatsBreakdownsRequestBuilder(UUID websiteId, AnalyticsStatsDimensionEnum dimension, String from, String to, List<String> filter, Integer page, Integer pageSize, Map<String, String> headers) throws ApiException {
    // verify the required parameter 'websiteId' is set
    if (websiteId == null) {
      throw new IllegalArgumentException("Missing the required parameter 'websiteId' when calling getWebsiteStatsBreakdowns");
    }
    // verify the required parameter 'dimension' is set
    if (dimension == null) {
      throw new IllegalArgumentException("Missing the required parameter 'dimension' when calling getWebsiteStatsBreakdowns");
    }
    // verify the required parameter 'from' is set
    if (from == null) {
      throw new IllegalArgumentException("Missing the required parameter 'from' when calling getWebsiteStatsBreakdowns");
    }
    // verify the required parameter 'to' is set
    if (to == null) {
      throw new IllegalArgumentException("Missing the required parameter 'to' when calling getWebsiteStatsBreakdowns");
    }

    HttpRequest.Builder localVarRequestBuilder = HttpRequest.newBuilder();

    String localVarPath = "/analytics/v1/websites/{websiteId}/stats/breakdowns"
        .replace("{websiteId}", ApiClient.urlEncode(websiteId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<>();
    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    localVarQueryParameterBaseName = "dimension";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("dimension", dimension));
    localVarQueryParameterBaseName = "from";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("from", from));
    localVarQueryParameterBaseName = "to";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("to", to));
    localVarQueryParameterBaseName = "filter";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("multi", "filter", filter));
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
   * Returns the conversions of every goal of a website
   * For each goal of the website the sessions that reached it, the conversion rate and the revenue of those sessions per currency. Revenue is left out when a filter is set. 
   * @param websiteId Id of the website, shown in the website settings next to the site key and listed by getWebsitesV2 (required)
   * @param from Start of the range, inclusive, as an ISO 8601 timestamp in UTC. A start inside an hour, or for ranges longer than 72 hours inside a day of the website&#39;s time zone, moves forward to the next full hour or midnight; the response names the range that was used (required)
   * @param to End of the range, exclusive, as an ISO 8601 timestamp in UTC (required)
   * @param filter Filter written as &#x60;dimension:operator:value&#x60;, for example &#x60;PATH:STARTS_WITH:/blog&#x60; or &#x60;COUNTRY:IS:DE&#x60;; the parameter may be repeated. Filters on different dimensions must all match, filters on the same dimension are alternatives. Dimensions are those of StatsDimensionEnumV1, operators those of StatsFilterOperatorEnumV1.  (optional)
   * @param filterMatchMode Whether a session has to match all filters or any of them (optional)
   * @return AnalyticsStatsConversions
   * @throws ApiException if fails to make API call
   */
  public AnalyticsStatsConversions getWebsiteStatsConversions(UUID websiteId, String from, String to, List<String> filter, AnalyticsStatsFilterMatchModeEnum filterMatchMode) throws ApiException {
    return getWebsiteStatsConversions(websiteId, from, to, filter, filterMatchMode, null);
  }

  /**
   * Returns the conversions of every goal of a website
   * For each goal of the website the sessions that reached it, the conversion rate and the revenue of those sessions per currency. Revenue is left out when a filter is set. 
   * @param websiteId Id of the website, shown in the website settings next to the site key and listed by getWebsitesV2 (required)
   * @param from Start of the range, inclusive, as an ISO 8601 timestamp in UTC. A start inside an hour, or for ranges longer than 72 hours inside a day of the website&#39;s time zone, moves forward to the next full hour or midnight; the response names the range that was used (required)
   * @param to End of the range, exclusive, as an ISO 8601 timestamp in UTC (required)
   * @param filter Filter written as &#x60;dimension:operator:value&#x60;, for example &#x60;PATH:STARTS_WITH:/blog&#x60; or &#x60;COUNTRY:IS:DE&#x60;; the parameter may be repeated. Filters on different dimensions must all match, filters on the same dimension are alternatives. Dimensions are those of StatsDimensionEnumV1, operators those of StatsFilterOperatorEnumV1.  (optional)
   * @param filterMatchMode Whether a session has to match all filters or any of them (optional)
   * @param headers Optional headers to include in the request
   * @return AnalyticsStatsConversions
   * @throws ApiException if fails to make API call
   */
  public AnalyticsStatsConversions getWebsiteStatsConversions(UUID websiteId, String from, String to, List<String> filter, AnalyticsStatsFilterMatchModeEnum filterMatchMode, Map<String, String> headers) throws ApiException {
    ApiResponse<AnalyticsStatsConversions> localVarResponse = getWebsiteStatsConversionsWithHttpInfo(websiteId, from, to, filter, filterMatchMode, headers);
    return localVarResponse.getData();
  }

  /**
   * Returns the conversions of every goal of a website
   * For each goal of the website the sessions that reached it, the conversion rate and the revenue of those sessions per currency. Revenue is left out when a filter is set. 
   * @param websiteId Id of the website, shown in the website settings next to the site key and listed by getWebsitesV2 (required)
   * @param from Start of the range, inclusive, as an ISO 8601 timestamp in UTC. A start inside an hour, or for ranges longer than 72 hours inside a day of the website&#39;s time zone, moves forward to the next full hour or midnight; the response names the range that was used (required)
   * @param to End of the range, exclusive, as an ISO 8601 timestamp in UTC (required)
   * @param filter Filter written as &#x60;dimension:operator:value&#x60;, for example &#x60;PATH:STARTS_WITH:/blog&#x60; or &#x60;COUNTRY:IS:DE&#x60;; the parameter may be repeated. Filters on different dimensions must all match, filters on the same dimension are alternatives. Dimensions are those of StatsDimensionEnumV1, operators those of StatsFilterOperatorEnumV1.  (optional)
   * @param filterMatchMode Whether a session has to match all filters or any of them (optional)
   * @return ApiResponse&lt;AnalyticsStatsConversions&gt;
   * @throws ApiException if fails to make API call
   */
  public ApiResponse<AnalyticsStatsConversions> getWebsiteStatsConversionsWithHttpInfo(UUID websiteId, String from, String to, List<String> filter, AnalyticsStatsFilterMatchModeEnum filterMatchMode) throws ApiException {
    return getWebsiteStatsConversionsWithHttpInfo(websiteId, from, to, filter, filterMatchMode, null);
  }

  /**
   * Returns the conversions of every goal of a website
   * For each goal of the website the sessions that reached it, the conversion rate and the revenue of those sessions per currency. Revenue is left out when a filter is set. 
   * @param websiteId Id of the website, shown in the website settings next to the site key and listed by getWebsitesV2 (required)
   * @param from Start of the range, inclusive, as an ISO 8601 timestamp in UTC. A start inside an hour, or for ranges longer than 72 hours inside a day of the website&#39;s time zone, moves forward to the next full hour or midnight; the response names the range that was used (required)
   * @param to End of the range, exclusive, as an ISO 8601 timestamp in UTC (required)
   * @param filter Filter written as &#x60;dimension:operator:value&#x60;, for example &#x60;PATH:STARTS_WITH:/blog&#x60; or &#x60;COUNTRY:IS:DE&#x60;; the parameter may be repeated. Filters on different dimensions must all match, filters on the same dimension are alternatives. Dimensions are those of StatsDimensionEnumV1, operators those of StatsFilterOperatorEnumV1.  (optional)
   * @param filterMatchMode Whether a session has to match all filters or any of them (optional)
   * @param headers Optional headers to include in the request
   * @return ApiResponse&lt;AnalyticsStatsConversions&gt;
   * @throws ApiException if fails to make API call
   */
  public ApiResponse<AnalyticsStatsConversions> getWebsiteStatsConversionsWithHttpInfo(UUID websiteId, String from, String to, List<String> filter, AnalyticsStatsFilterMatchModeEnum filterMatchMode, Map<String, String> headers) throws ApiException {
    HttpRequest.Builder localVarRequestBuilder = getWebsiteStatsConversionsRequestBuilder(websiteId, from, to, filter, filterMatchMode, headers);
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
          throw getApiException("getWebsiteStatsConversions", localVarResponse);
        }
        localVarResponseBody = ApiClient.getResponseBody(localVarResponse);
        if (localVarResponseBody == null) {
          return new ApiResponse<AnalyticsStatsConversions>(
              localVarResponse.statusCode(),
              localVarResponse.headers().map(),
              null
          );
        }

        
        
        String responseBody = new String(localVarResponseBody.readAllBytes());
        AnalyticsStatsConversions responseValue = responseBody.isBlank()? null: memberVarObjectMapper.readValue(responseBody, new TypeReference<AnalyticsStatsConversions>() {});
        

        return new ApiResponse<AnalyticsStatsConversions>(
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

  private HttpRequest.Builder getWebsiteStatsConversionsRequestBuilder(UUID websiteId, String from, String to, List<String> filter, AnalyticsStatsFilterMatchModeEnum filterMatchMode, Map<String, String> headers) throws ApiException {
    // verify the required parameter 'websiteId' is set
    if (websiteId == null) {
      throw new IllegalArgumentException("Missing the required parameter 'websiteId' when calling getWebsiteStatsConversions");
    }
    // verify the required parameter 'from' is set
    if (from == null) {
      throw new IllegalArgumentException("Missing the required parameter 'from' when calling getWebsiteStatsConversions");
    }
    // verify the required parameter 'to' is set
    if (to == null) {
      throw new IllegalArgumentException("Missing the required parameter 'to' when calling getWebsiteStatsConversions");
    }

    HttpRequest.Builder localVarRequestBuilder = HttpRequest.newBuilder();

    String localVarPath = "/analytics/v1/websites/{websiteId}/stats/conversions"
        .replace("{websiteId}", ApiClient.urlEncode(websiteId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<>();
    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    localVarQueryParameterBaseName = "from";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("from", from));
    localVarQueryParameterBaseName = "to";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("to", to));
    localVarQueryParameterBaseName = "filter";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("multi", "filter", filter));
    localVarQueryParameterBaseName = "filterMatchMode";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("filterMatchMode", filterMatchMode));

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
   * Returns the key figures of a website for a time range and the period before it
   * Pageviews, sessions, visitors, events, bounces and engaged time of the range, and the same figures for the comparison period: a range that starts at midnight in the website&#39;s time zone moves back by as many calendar days as it covers and keeps its local times (today until now is compared with yesterday until the same time), any other range moves back by its own length. Without a filter the figures come from the aggregates and reach back as far as aggregates are kept; with a filter they are counted from the stored sessions and events and reach back as far as those are kept. 
   * @param websiteId Id of the website, shown in the website settings next to the site key and listed by getWebsitesV2 (required)
   * @param from Start of the range, inclusive, as an ISO 8601 timestamp in UTC. A start inside an hour, or for ranges longer than 72 hours inside a day of the website&#39;s time zone, moves forward to the next full hour or midnight; the response names the range that was used (required)
   * @param to End of the range, exclusive, as an ISO 8601 timestamp in UTC (required)
   * @param filter Filter written as &#x60;dimension:operator:value&#x60;, for example &#x60;PATH:STARTS_WITH:/blog&#x60; or &#x60;COUNTRY:IS:DE&#x60;; the parameter may be repeated. Filters on different dimensions must all match, filters on the same dimension are alternatives. Dimensions are those of StatsDimensionEnumV1, operators those of StatsFilterOperatorEnumV1.  (optional)
   * @return AnalyticsStatsOverview
   * @throws ApiException if fails to make API call
   */
  public AnalyticsStatsOverview getWebsiteStatsOverview(UUID websiteId, String from, String to, List<String> filter) throws ApiException {
    return getWebsiteStatsOverview(websiteId, from, to, filter, null);
  }

  /**
   * Returns the key figures of a website for a time range and the period before it
   * Pageviews, sessions, visitors, events, bounces and engaged time of the range, and the same figures for the comparison period: a range that starts at midnight in the website&#39;s time zone moves back by as many calendar days as it covers and keeps its local times (today until now is compared with yesterday until the same time), any other range moves back by its own length. Without a filter the figures come from the aggregates and reach back as far as aggregates are kept; with a filter they are counted from the stored sessions and events and reach back as far as those are kept. 
   * @param websiteId Id of the website, shown in the website settings next to the site key and listed by getWebsitesV2 (required)
   * @param from Start of the range, inclusive, as an ISO 8601 timestamp in UTC. A start inside an hour, or for ranges longer than 72 hours inside a day of the website&#39;s time zone, moves forward to the next full hour or midnight; the response names the range that was used (required)
   * @param to End of the range, exclusive, as an ISO 8601 timestamp in UTC (required)
   * @param filter Filter written as &#x60;dimension:operator:value&#x60;, for example &#x60;PATH:STARTS_WITH:/blog&#x60; or &#x60;COUNTRY:IS:DE&#x60;; the parameter may be repeated. Filters on different dimensions must all match, filters on the same dimension are alternatives. Dimensions are those of StatsDimensionEnumV1, operators those of StatsFilterOperatorEnumV1.  (optional)
   * @param headers Optional headers to include in the request
   * @return AnalyticsStatsOverview
   * @throws ApiException if fails to make API call
   */
  public AnalyticsStatsOverview getWebsiteStatsOverview(UUID websiteId, String from, String to, List<String> filter, Map<String, String> headers) throws ApiException {
    ApiResponse<AnalyticsStatsOverview> localVarResponse = getWebsiteStatsOverviewWithHttpInfo(websiteId, from, to, filter, headers);
    return localVarResponse.getData();
  }

  /**
   * Returns the key figures of a website for a time range and the period before it
   * Pageviews, sessions, visitors, events, bounces and engaged time of the range, and the same figures for the comparison period: a range that starts at midnight in the website&#39;s time zone moves back by as many calendar days as it covers and keeps its local times (today until now is compared with yesterday until the same time), any other range moves back by its own length. Without a filter the figures come from the aggregates and reach back as far as aggregates are kept; with a filter they are counted from the stored sessions and events and reach back as far as those are kept. 
   * @param websiteId Id of the website, shown in the website settings next to the site key and listed by getWebsitesV2 (required)
   * @param from Start of the range, inclusive, as an ISO 8601 timestamp in UTC. A start inside an hour, or for ranges longer than 72 hours inside a day of the website&#39;s time zone, moves forward to the next full hour or midnight; the response names the range that was used (required)
   * @param to End of the range, exclusive, as an ISO 8601 timestamp in UTC (required)
   * @param filter Filter written as &#x60;dimension:operator:value&#x60;, for example &#x60;PATH:STARTS_WITH:/blog&#x60; or &#x60;COUNTRY:IS:DE&#x60;; the parameter may be repeated. Filters on different dimensions must all match, filters on the same dimension are alternatives. Dimensions are those of StatsDimensionEnumV1, operators those of StatsFilterOperatorEnumV1.  (optional)
   * @return ApiResponse&lt;AnalyticsStatsOverview&gt;
   * @throws ApiException if fails to make API call
   */
  public ApiResponse<AnalyticsStatsOverview> getWebsiteStatsOverviewWithHttpInfo(UUID websiteId, String from, String to, List<String> filter) throws ApiException {
    return getWebsiteStatsOverviewWithHttpInfo(websiteId, from, to, filter, null);
  }

  /**
   * Returns the key figures of a website for a time range and the period before it
   * Pageviews, sessions, visitors, events, bounces and engaged time of the range, and the same figures for the comparison period: a range that starts at midnight in the website&#39;s time zone moves back by as many calendar days as it covers and keeps its local times (today until now is compared with yesterday until the same time), any other range moves back by its own length. Without a filter the figures come from the aggregates and reach back as far as aggregates are kept; with a filter they are counted from the stored sessions and events and reach back as far as those are kept. 
   * @param websiteId Id of the website, shown in the website settings next to the site key and listed by getWebsitesV2 (required)
   * @param from Start of the range, inclusive, as an ISO 8601 timestamp in UTC. A start inside an hour, or for ranges longer than 72 hours inside a day of the website&#39;s time zone, moves forward to the next full hour or midnight; the response names the range that was used (required)
   * @param to End of the range, exclusive, as an ISO 8601 timestamp in UTC (required)
   * @param filter Filter written as &#x60;dimension:operator:value&#x60;, for example &#x60;PATH:STARTS_WITH:/blog&#x60; or &#x60;COUNTRY:IS:DE&#x60;; the parameter may be repeated. Filters on different dimensions must all match, filters on the same dimension are alternatives. Dimensions are those of StatsDimensionEnumV1, operators those of StatsFilterOperatorEnumV1.  (optional)
   * @param headers Optional headers to include in the request
   * @return ApiResponse&lt;AnalyticsStatsOverview&gt;
   * @throws ApiException if fails to make API call
   */
  public ApiResponse<AnalyticsStatsOverview> getWebsiteStatsOverviewWithHttpInfo(UUID websiteId, String from, String to, List<String> filter, Map<String, String> headers) throws ApiException {
    HttpRequest.Builder localVarRequestBuilder = getWebsiteStatsOverviewRequestBuilder(websiteId, from, to, filter, headers);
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
          throw getApiException("getWebsiteStatsOverview", localVarResponse);
        }
        localVarResponseBody = ApiClient.getResponseBody(localVarResponse);
        if (localVarResponseBody == null) {
          return new ApiResponse<AnalyticsStatsOverview>(
              localVarResponse.statusCode(),
              localVarResponse.headers().map(),
              null
          );
        }

        
        
        String responseBody = new String(localVarResponseBody.readAllBytes());
        AnalyticsStatsOverview responseValue = responseBody.isBlank()? null: memberVarObjectMapper.readValue(responseBody, new TypeReference<AnalyticsStatsOverview>() {});
        

        return new ApiResponse<AnalyticsStatsOverview>(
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

  private HttpRequest.Builder getWebsiteStatsOverviewRequestBuilder(UUID websiteId, String from, String to, List<String> filter, Map<String, String> headers) throws ApiException {
    // verify the required parameter 'websiteId' is set
    if (websiteId == null) {
      throw new IllegalArgumentException("Missing the required parameter 'websiteId' when calling getWebsiteStatsOverview");
    }
    // verify the required parameter 'from' is set
    if (from == null) {
      throw new IllegalArgumentException("Missing the required parameter 'from' when calling getWebsiteStatsOverview");
    }
    // verify the required parameter 'to' is set
    if (to == null) {
      throw new IllegalArgumentException("Missing the required parameter 'to' when calling getWebsiteStatsOverview");
    }

    HttpRequest.Builder localVarRequestBuilder = HttpRequest.newBuilder();

    String localVarPath = "/analytics/v1/websites/{websiteId}/stats/overview"
        .replace("{websiteId}", ApiClient.urlEncode(websiteId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<>();
    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    localVarQueryParameterBaseName = "from";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("from", from));
    localVarQueryParameterBaseName = "to";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("to", to));
    localVarQueryParameterBaseName = "filter";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("multi", "filter", filter));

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
   * Returns the key figures of a website per hour or per day
   * One point per hour or per day of the range, empty buckets included as zero. Days start at midnight in the time zone of the website. Without a granularity, ranges up to three days come per hour and longer ones per day; a series has at most 1,000 points. 
   * @param websiteId Id of the website, shown in the website settings next to the site key and listed by getWebsitesV2 (required)
   * @param from Start of the range, inclusive, as an ISO 8601 timestamp in UTC. A start inside an hour, or for ranges longer than 72 hours inside a day of the website&#39;s time zone, moves forward to the next full hour or midnight; the response names the range that was used (required)
   * @param to End of the range, exclusive, as an ISO 8601 timestamp in UTC (required)
   * @param granularity Size of one point of the series; without it, ranges up to three days come per hour and longer ones per day (optional)
   * @param filter Filter written as &#x60;dimension:operator:value&#x60;, for example &#x60;PATH:STARTS_WITH:/blog&#x60; or &#x60;COUNTRY:IS:DE&#x60;; the parameter may be repeated. Filters on different dimensions must all match, filters on the same dimension are alternatives. Dimensions are those of StatsDimensionEnumV1, operators those of StatsFilterOperatorEnumV1.  (optional)
   * @return AnalyticsStatsTimeseries
   * @throws ApiException if fails to make API call
   */
  public AnalyticsStatsTimeseries getWebsiteStatsTimeseries(UUID websiteId, String from, String to, AnalyticsStatsGranularityEnum granularity, List<String> filter) throws ApiException {
    return getWebsiteStatsTimeseries(websiteId, from, to, granularity, filter, null);
  }

  /**
   * Returns the key figures of a website per hour or per day
   * One point per hour or per day of the range, empty buckets included as zero. Days start at midnight in the time zone of the website. Without a granularity, ranges up to three days come per hour and longer ones per day; a series has at most 1,000 points. 
   * @param websiteId Id of the website, shown in the website settings next to the site key and listed by getWebsitesV2 (required)
   * @param from Start of the range, inclusive, as an ISO 8601 timestamp in UTC. A start inside an hour, or for ranges longer than 72 hours inside a day of the website&#39;s time zone, moves forward to the next full hour or midnight; the response names the range that was used (required)
   * @param to End of the range, exclusive, as an ISO 8601 timestamp in UTC (required)
   * @param granularity Size of one point of the series; without it, ranges up to three days come per hour and longer ones per day (optional)
   * @param filter Filter written as &#x60;dimension:operator:value&#x60;, for example &#x60;PATH:STARTS_WITH:/blog&#x60; or &#x60;COUNTRY:IS:DE&#x60;; the parameter may be repeated. Filters on different dimensions must all match, filters on the same dimension are alternatives. Dimensions are those of StatsDimensionEnumV1, operators those of StatsFilterOperatorEnumV1.  (optional)
   * @param headers Optional headers to include in the request
   * @return AnalyticsStatsTimeseries
   * @throws ApiException if fails to make API call
   */
  public AnalyticsStatsTimeseries getWebsiteStatsTimeseries(UUID websiteId, String from, String to, AnalyticsStatsGranularityEnum granularity, List<String> filter, Map<String, String> headers) throws ApiException {
    ApiResponse<AnalyticsStatsTimeseries> localVarResponse = getWebsiteStatsTimeseriesWithHttpInfo(websiteId, from, to, granularity, filter, headers);
    return localVarResponse.getData();
  }

  /**
   * Returns the key figures of a website per hour or per day
   * One point per hour or per day of the range, empty buckets included as zero. Days start at midnight in the time zone of the website. Without a granularity, ranges up to three days come per hour and longer ones per day; a series has at most 1,000 points. 
   * @param websiteId Id of the website, shown in the website settings next to the site key and listed by getWebsitesV2 (required)
   * @param from Start of the range, inclusive, as an ISO 8601 timestamp in UTC. A start inside an hour, or for ranges longer than 72 hours inside a day of the website&#39;s time zone, moves forward to the next full hour or midnight; the response names the range that was used (required)
   * @param to End of the range, exclusive, as an ISO 8601 timestamp in UTC (required)
   * @param granularity Size of one point of the series; without it, ranges up to three days come per hour and longer ones per day (optional)
   * @param filter Filter written as &#x60;dimension:operator:value&#x60;, for example &#x60;PATH:STARTS_WITH:/blog&#x60; or &#x60;COUNTRY:IS:DE&#x60;; the parameter may be repeated. Filters on different dimensions must all match, filters on the same dimension are alternatives. Dimensions are those of StatsDimensionEnumV1, operators those of StatsFilterOperatorEnumV1.  (optional)
   * @return ApiResponse&lt;AnalyticsStatsTimeseries&gt;
   * @throws ApiException if fails to make API call
   */
  public ApiResponse<AnalyticsStatsTimeseries> getWebsiteStatsTimeseriesWithHttpInfo(UUID websiteId, String from, String to, AnalyticsStatsGranularityEnum granularity, List<String> filter) throws ApiException {
    return getWebsiteStatsTimeseriesWithHttpInfo(websiteId, from, to, granularity, filter, null);
  }

  /**
   * Returns the key figures of a website per hour or per day
   * One point per hour or per day of the range, empty buckets included as zero. Days start at midnight in the time zone of the website. Without a granularity, ranges up to three days come per hour and longer ones per day; a series has at most 1,000 points. 
   * @param websiteId Id of the website, shown in the website settings next to the site key and listed by getWebsitesV2 (required)
   * @param from Start of the range, inclusive, as an ISO 8601 timestamp in UTC. A start inside an hour, or for ranges longer than 72 hours inside a day of the website&#39;s time zone, moves forward to the next full hour or midnight; the response names the range that was used (required)
   * @param to End of the range, exclusive, as an ISO 8601 timestamp in UTC (required)
   * @param granularity Size of one point of the series; without it, ranges up to three days come per hour and longer ones per day (optional)
   * @param filter Filter written as &#x60;dimension:operator:value&#x60;, for example &#x60;PATH:STARTS_WITH:/blog&#x60; or &#x60;COUNTRY:IS:DE&#x60;; the parameter may be repeated. Filters on different dimensions must all match, filters on the same dimension are alternatives. Dimensions are those of StatsDimensionEnumV1, operators those of StatsFilterOperatorEnumV1.  (optional)
   * @param headers Optional headers to include in the request
   * @return ApiResponse&lt;AnalyticsStatsTimeseries&gt;
   * @throws ApiException if fails to make API call
   */
  public ApiResponse<AnalyticsStatsTimeseries> getWebsiteStatsTimeseriesWithHttpInfo(UUID websiteId, String from, String to, AnalyticsStatsGranularityEnum granularity, List<String> filter, Map<String, String> headers) throws ApiException {
    HttpRequest.Builder localVarRequestBuilder = getWebsiteStatsTimeseriesRequestBuilder(websiteId, from, to, granularity, filter, headers);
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
          throw getApiException("getWebsiteStatsTimeseries", localVarResponse);
        }
        localVarResponseBody = ApiClient.getResponseBody(localVarResponse);
        if (localVarResponseBody == null) {
          return new ApiResponse<AnalyticsStatsTimeseries>(
              localVarResponse.statusCode(),
              localVarResponse.headers().map(),
              null
          );
        }

        
        
        String responseBody = new String(localVarResponseBody.readAllBytes());
        AnalyticsStatsTimeseries responseValue = responseBody.isBlank()? null: memberVarObjectMapper.readValue(responseBody, new TypeReference<AnalyticsStatsTimeseries>() {});
        

        return new ApiResponse<AnalyticsStatsTimeseries>(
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

  private HttpRequest.Builder getWebsiteStatsTimeseriesRequestBuilder(UUID websiteId, String from, String to, AnalyticsStatsGranularityEnum granularity, List<String> filter, Map<String, String> headers) throws ApiException {
    // verify the required parameter 'websiteId' is set
    if (websiteId == null) {
      throw new IllegalArgumentException("Missing the required parameter 'websiteId' when calling getWebsiteStatsTimeseries");
    }
    // verify the required parameter 'from' is set
    if (from == null) {
      throw new IllegalArgumentException("Missing the required parameter 'from' when calling getWebsiteStatsTimeseries");
    }
    // verify the required parameter 'to' is set
    if (to == null) {
      throw new IllegalArgumentException("Missing the required parameter 'to' when calling getWebsiteStatsTimeseries");
    }

    HttpRequest.Builder localVarRequestBuilder = HttpRequest.newBuilder();

    String localVarPath = "/analytics/v1/websites/{websiteId}/stats/timeseries"
        .replace("{websiteId}", ApiClient.urlEncode(websiteId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<>();
    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    localVarQueryParameterBaseName = "from";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("from", from));
    localVarQueryParameterBaseName = "to";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("to", to));
    localVarQueryParameterBaseName = "granularity";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("granularity", granularity));
    localVarQueryParameterBaseName = "filter";
    localVarQueryParams.addAll(ApiClient.parameterToPairs("multi", "filter", filter));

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
   * Lists the websites of a project
   * Every website of the project, oldest first, with the id the statistics endpoints take. A key of an agency can list the websites of each client project it reaches; a key of a project uses its own project id. 
   * @param projectId Id of the project (required)
   * @param page Zero-based page index (optional, default to 0)
   * @param pageSize Number of entries per page (optional, default to 100)
   * @return AnalyticsWebsitesPage
   * @throws ApiException if fails to make API call
   */
  public AnalyticsWebsitesPage getWebsites(UUID projectId, Integer page, Integer pageSize) throws ApiException {
    return getWebsites(projectId, page, pageSize, null);
  }

  /**
   * Lists the websites of a project
   * Every website of the project, oldest first, with the id the statistics endpoints take. A key of an agency can list the websites of each client project it reaches; a key of a project uses its own project id. 
   * @param projectId Id of the project (required)
   * @param page Zero-based page index (optional, default to 0)
   * @param pageSize Number of entries per page (optional, default to 100)
   * @param headers Optional headers to include in the request
   * @return AnalyticsWebsitesPage
   * @throws ApiException if fails to make API call
   */
  public AnalyticsWebsitesPage getWebsites(UUID projectId, Integer page, Integer pageSize, Map<String, String> headers) throws ApiException {
    ApiResponse<AnalyticsWebsitesPage> localVarResponse = getWebsitesWithHttpInfo(projectId, page, pageSize, headers);
    return localVarResponse.getData();
  }

  /**
   * Lists the websites of a project
   * Every website of the project, oldest first, with the id the statistics endpoints take. A key of an agency can list the websites of each client project it reaches; a key of a project uses its own project id. 
   * @param projectId Id of the project (required)
   * @param page Zero-based page index (optional, default to 0)
   * @param pageSize Number of entries per page (optional, default to 100)
   * @return ApiResponse&lt;AnalyticsWebsitesPage&gt;
   * @throws ApiException if fails to make API call
   */
  public ApiResponse<AnalyticsWebsitesPage> getWebsitesWithHttpInfo(UUID projectId, Integer page, Integer pageSize) throws ApiException {
    return getWebsitesWithHttpInfo(projectId, page, pageSize, null);
  }

  /**
   * Lists the websites of a project
   * Every website of the project, oldest first, with the id the statistics endpoints take. A key of an agency can list the websites of each client project it reaches; a key of a project uses its own project id. 
   * @param projectId Id of the project (required)
   * @param page Zero-based page index (optional, default to 0)
   * @param pageSize Number of entries per page (optional, default to 100)
   * @param headers Optional headers to include in the request
   * @return ApiResponse&lt;AnalyticsWebsitesPage&gt;
   * @throws ApiException if fails to make API call
   */
  public ApiResponse<AnalyticsWebsitesPage> getWebsitesWithHttpInfo(UUID projectId, Integer page, Integer pageSize, Map<String, String> headers) throws ApiException {
    HttpRequest.Builder localVarRequestBuilder = getWebsitesRequestBuilder(projectId, page, pageSize, headers);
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
          throw getApiException("getWebsites", localVarResponse);
        }
        localVarResponseBody = ApiClient.getResponseBody(localVarResponse);
        if (localVarResponseBody == null) {
          return new ApiResponse<AnalyticsWebsitesPage>(
              localVarResponse.statusCode(),
              localVarResponse.headers().map(),
              null
          );
        }

        
        
        String responseBody = new String(localVarResponseBody.readAllBytes());
        AnalyticsWebsitesPage responseValue = responseBody.isBlank()? null: memberVarObjectMapper.readValue(responseBody, new TypeReference<AnalyticsWebsitesPage>() {});
        

        return new ApiResponse<AnalyticsWebsitesPage>(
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

  private HttpRequest.Builder getWebsitesRequestBuilder(UUID projectId, Integer page, Integer pageSize, Map<String, String> headers) throws ApiException {
    // verify the required parameter 'projectId' is set
    if (projectId == null) {
      throw new IllegalArgumentException("Missing the required parameter 'projectId' when calling getWebsites");
    }

    HttpRequest.Builder localVarRequestBuilder = HttpRequest.newBuilder();

    String localVarPath = "/analytics/v2/projects/{projectId}/websites"
        .replace("{projectId}", ApiClient.urlEncode(projectId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<>();
    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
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
