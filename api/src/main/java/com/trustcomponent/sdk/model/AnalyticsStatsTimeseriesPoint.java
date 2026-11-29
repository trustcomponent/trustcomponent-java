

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
import com.trustcomponent.sdk.model.AnalyticsStatsTotals;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * Key figures of one hour or one day
 */
@JsonPropertyOrder({
  AnalyticsStatsTimeseriesPoint.JSON_PROPERTY_BUCKET_AT,
  AnalyticsStatsTimeseriesPoint.JSON_PROPERTY_TOTALS
})

public class AnalyticsStatsTimeseriesPoint {
  public static final String JSON_PROPERTY_BUCKET_AT = "bucketAt";
  
  private String bucketAt;

  public static final String JSON_PROPERTY_TOTALS = "totals";
  
  private AnalyticsStatsTotals totals;

  public AnalyticsStatsTimeseriesPoint() { 
  }

  public AnalyticsStatsTimeseriesPoint bucketAt(String bucketAt) {
    this.bucketAt = bucketAt;
    return this;
  }

  /**
   * Start of the hour or day
   * @return bucketAt
   */
  
  @JsonProperty(value = JSON_PROPERTY_BUCKET_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getBucketAt() {
    return bucketAt;
  }


  @JsonProperty(value = JSON_PROPERTY_BUCKET_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setBucketAt(String bucketAt) {
    this.bucketAt = bucketAt;
  }


  public AnalyticsStatsTimeseriesPoint totals(AnalyticsStatsTotals totals) {
    this.totals = totals;
    return this;
  }

  /**
   * Get totals
   * @return totals
   */
  
  @JsonProperty(value = JSON_PROPERTY_TOTALS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public AnalyticsStatsTotals getTotals() {
    return totals;
  }


  @JsonProperty(value = JSON_PROPERTY_TOTALS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setTotals(AnalyticsStatsTotals totals) {
    this.totals = totals;
  }


  /**
   * Return true if this AnalyticsStatsTimeseriesPoint object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AnalyticsStatsTimeseriesPoint analyticsStatsTimeseriesPoint = (AnalyticsStatsTimeseriesPoint) o;
    return Objects.equals(this.bucketAt, analyticsStatsTimeseriesPoint.bucketAt) &&
        Objects.equals(this.totals, analyticsStatsTimeseriesPoint.totals);
  }

  @Override
  public int hashCode() {
    return Objects.hash(bucketAt, totals);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AnalyticsStatsTimeseriesPoint {\n");
    sb.append("    bucketAt: ").append(toIndentedString(bucketAt)).append("\n");
    sb.append("    totals: ").append(toIndentedString(totals)).append("\n");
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

    // add `bucketAt` to the URL query string
    if (getBucketAt() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sbucketAt%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getBucketAt()))));
    }

    // add `totals` to the URL query string
    if (getTotals() != null) {
      joiner.add(getTotals().toUrlQueryString(prefix + "totals" + suffix));
    }

    return joiner.toString();
  }
}

