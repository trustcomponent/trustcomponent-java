

package com.trustcomponent.sdk.model;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.StringJoiner;
import java.util.Objects;
import java.util.Map;
import java.util.HashMap;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.JsonValue;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * Pageviews of one minute
 */
@JsonPropertyOrder({
  AnalyticsRealtimePoint.JSON_PROPERTY_MINUTE_AT,
  AnalyticsRealtimePoint.JSON_PROPERTY_PAGEVIEWS
})

public class AnalyticsRealtimePoint {
  public static final String JSON_PROPERTY_MINUTE_AT = "minuteAt";
  
  private String minuteAt;

  public static final String JSON_PROPERTY_PAGEVIEWS = "pageviews";
  
  private Long pageviews;

  public AnalyticsRealtimePoint() { 
  }

  public AnalyticsRealtimePoint minuteAt(String minuteAt) {
    this.minuteAt = minuteAt;
    return this;
  }

  /**
   * Start of the minute
   * @return minuteAt
   */
  
  @JsonProperty(value = JSON_PROPERTY_MINUTE_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getMinuteAt() {
    return minuteAt;
  }


  @JsonProperty(value = JSON_PROPERTY_MINUTE_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setMinuteAt(String minuteAt) {
    this.minuteAt = minuteAt;
  }


  public AnalyticsRealtimePoint pageviews(Long pageviews) {
    this.pageviews = pageviews;
    return this;
  }

  /**
   * Pageviews in the minute
   * @return pageviews
   */
  
  @JsonProperty(value = JSON_PROPERTY_PAGEVIEWS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getPageviews() {
    return pageviews;
  }


  @JsonProperty(value = JSON_PROPERTY_PAGEVIEWS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setPageviews(Long pageviews) {
    this.pageviews = pageviews;
  }


  /**
   * Return true if this AnalyticsRealtimePoint object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AnalyticsRealtimePoint analyticsRealtimePoint = (AnalyticsRealtimePoint) o;
    return Objects.equals(this.minuteAt, analyticsRealtimePoint.minuteAt) &&
        Objects.equals(this.pageviews, analyticsRealtimePoint.pageviews);
  }

  @Override
  public int hashCode() {
    return Objects.hash(minuteAt, pageviews);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AnalyticsRealtimePoint {\n");
    sb.append("    minuteAt: ").append(toIndentedString(minuteAt)).append("\n");
    sb.append("    pageviews: ").append(toIndentedString(pageviews)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }

  /**
   * Convert the instance into URL query string.
   *
   * @return URL query string
   */
  public String toUrlQueryString() {
    return toUrlQueryString(null);
  }

  /**
   * Convert the instance into URL query string.
   *
   * @param prefix prefix of the query string
   * @return URL query string
   */
  public String toUrlQueryString(String prefix) {
    String suffix = "";
    String containerSuffix = "";
    String containerPrefix = "";
    if (prefix == null) {
      // style=form, explode=true, e.g. /pet?name=cat&type=manx
      prefix = "";
    } else {
      // deepObject style e.g. /pet?id[name]=cat&id[type]=manx
      prefix = prefix + "[";
      suffix = "]";
      containerSuffix = "]";
      containerPrefix = "[";
    }

    StringJoiner joiner = new StringJoiner("&");

    // add `minuteAt` to the URL query string
    if (getMinuteAt() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sminuteAt%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getMinuteAt()))));
    }

    // add `pageviews` to the URL query string
    if (getPageviews() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%spageviews%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getPageviews()))));
    }

    return joiner.toString();
  }
}

