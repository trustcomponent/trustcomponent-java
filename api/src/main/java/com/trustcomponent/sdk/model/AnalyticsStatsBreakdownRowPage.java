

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
 * Figures of a page, only on rows of the PATH dimension
 */
@JsonPropertyOrder({
  AnalyticsStatsBreakdownRowPage.JSON_PROPERTY_ENTRANCES,
  AnalyticsStatsBreakdownRowPage.JSON_PROPERTY_EXITS,
  AnalyticsStatsBreakdownRowPage.JSON_PROPERTY_EXIT_RATE_PERCENT,
  AnalyticsStatsBreakdownRowPage.JSON_PROPERTY_AVERAGE_ENGAGED_SECONDS,
  AnalyticsStatsBreakdownRowPage.JSON_PROPERTY_AVERAGE_SCROLL_DEPTH_PERCENT
})

public class AnalyticsStatsBreakdownRowPage {
  public static final String JSON_PROPERTY_ENTRANCES = "entrances";
  
  private Long entrances;

  public static final String JSON_PROPERTY_EXITS = "exits";
  
  private Long exits;

  public static final String JSON_PROPERTY_EXIT_RATE_PERCENT = "exitRatePercent";
  
  private Double exitRatePercent;

  public static final String JSON_PROPERTY_AVERAGE_ENGAGED_SECONDS = "averageEngagedSeconds";
  
  private Double averageEngagedSeconds;

  public static final String JSON_PROPERTY_AVERAGE_SCROLL_DEPTH_PERCENT = "averageScrollDepthPercent";
  
  private Double averageScrollDepthPercent;

  public AnalyticsStatsBreakdownRowPage() { 
  }

  public AnalyticsStatsBreakdownRowPage entrances(Long entrances) {
    this.entrances = entrances;
    return this;
  }

  /**
   * Sessions that started on the page
   * @return entrances
   */
  
  @JsonProperty(value = JSON_PROPERTY_ENTRANCES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getEntrances() {
    return entrances;
  }


  @JsonProperty(value = JSON_PROPERTY_ENTRANCES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setEntrances(Long entrances) {
    this.entrances = entrances;
  }


  public AnalyticsStatsBreakdownRowPage exits(Long exits) {
    this.exits = exits;
    return this;
  }

  /**
   * Sessions that ended on the page
   * @return exits
   */
  
  @JsonProperty(value = JSON_PROPERTY_EXITS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getExits() {
    return exits;
  }


  @JsonProperty(value = JSON_PROPERTY_EXITS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setExits(Long exits) {
    this.exits = exits;
  }


  public AnalyticsStatsBreakdownRowPage exitRatePercent(Double exitRatePercent) {
    this.exitRatePercent = exitRatePercent;
    return this;
  }

  /**
   * Exits per pageview of the page in percent; null without pageviews
   * @return exitRatePercent
   */
  
  @JsonProperty(value = JSON_PROPERTY_EXIT_RATE_PERCENT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getExitRatePercent() {
    return exitRatePercent;
  }


  @JsonProperty(value = JSON_PROPERTY_EXIT_RATE_PERCENT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setExitRatePercent(Double exitRatePercent) {
    this.exitRatePercent = exitRatePercent;
  }


  public AnalyticsStatsBreakdownRowPage averageEngagedSeconds(Double averageEngagedSeconds) {
    this.averageEngagedSeconds = averageEngagedSeconds;
    return this;
  }

  /**
   * Average time the page was visible and in use; null when no visit reported it
   * @return averageEngagedSeconds
   */
  
  @JsonProperty(value = JSON_PROPERTY_AVERAGE_ENGAGED_SECONDS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getAverageEngagedSeconds() {
    return averageEngagedSeconds;
  }


  @JsonProperty(value = JSON_PROPERTY_AVERAGE_ENGAGED_SECONDS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAverageEngagedSeconds(Double averageEngagedSeconds) {
    this.averageEngagedSeconds = averageEngagedSeconds;
  }


  public AnalyticsStatsBreakdownRowPage averageScrollDepthPercent(Double averageScrollDepthPercent) {
    this.averageScrollDepthPercent = averageScrollDepthPercent;
    return this;
  }

  /**
   * Average share of the page scrolled; null when no visit reported it
   * @return averageScrollDepthPercent
   */
  
  @JsonProperty(value = JSON_PROPERTY_AVERAGE_SCROLL_DEPTH_PERCENT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getAverageScrollDepthPercent() {
    return averageScrollDepthPercent;
  }


  @JsonProperty(value = JSON_PROPERTY_AVERAGE_SCROLL_DEPTH_PERCENT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAverageScrollDepthPercent(Double averageScrollDepthPercent) {
    this.averageScrollDepthPercent = averageScrollDepthPercent;
  }


  /**
   * Return true if this AnalyticsStatsBreakdownRowPage object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AnalyticsStatsBreakdownRowPage analyticsStatsBreakdownRowPage = (AnalyticsStatsBreakdownRowPage) o;
    return Objects.equals(this.entrances, analyticsStatsBreakdownRowPage.entrances) &&
        Objects.equals(this.exits, analyticsStatsBreakdownRowPage.exits) &&
        Objects.equals(this.exitRatePercent, analyticsStatsBreakdownRowPage.exitRatePercent) &&
        Objects.equals(this.averageEngagedSeconds, analyticsStatsBreakdownRowPage.averageEngagedSeconds) &&
        Objects.equals(this.averageScrollDepthPercent, analyticsStatsBreakdownRowPage.averageScrollDepthPercent);
  }

  @Override
  public int hashCode() {
    return Objects.hash(entrances, exits, exitRatePercent, averageEngagedSeconds, averageScrollDepthPercent);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AnalyticsStatsBreakdownRowPage {\n");
    sb.append("    entrances: ").append(toIndentedString(entrances)).append("\n");
    sb.append("    exits: ").append(toIndentedString(exits)).append("\n");
    sb.append("    exitRatePercent: ").append(toIndentedString(exitRatePercent)).append("\n");
    sb.append("    averageEngagedSeconds: ").append(toIndentedString(averageEngagedSeconds)).append("\n");
    sb.append("    averageScrollDepthPercent: ").append(toIndentedString(averageScrollDepthPercent)).append("\n");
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

    // add `entrances` to the URL query string
    if (getEntrances() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sentrances%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getEntrances()))));
    }

    // add `exits` to the URL query string
    if (getExits() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sexits%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getExits()))));
    }

    // add `exitRatePercent` to the URL query string
    if (getExitRatePercent() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sexitRatePercent%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getExitRatePercent()))));
    }

    // add `averageEngagedSeconds` to the URL query string
    if (getAverageEngagedSeconds() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%saverageEngagedSeconds%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getAverageEngagedSeconds()))));
    }

    // add `averageScrollDepthPercent` to the URL query string
    if (getAverageScrollDepthPercent() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%saverageScrollDepthPercent%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getAverageScrollDepthPercent()))));
    }

    return joiner.toString();
  }
}

