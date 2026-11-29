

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
import com.trustcomponent.sdk.model.AnalyticsStatsGranularityEnum;
import com.trustcomponent.sdk.model.AnalyticsStatsTimeseriesPoint;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * Key figures per hour or per day
 */
@JsonPropertyOrder({
  AnalyticsStatsTimeseries.JSON_PROPERTY_FROM,
  AnalyticsStatsTimeseries.JSON_PROPERTY_TO,
  AnalyticsStatsTimeseries.JSON_PROPERTY_GRANULARITY,
  AnalyticsStatsTimeseries.JSON_PROPERTY_POINTS
})

public class AnalyticsStatsTimeseries {
  public static final String JSON_PROPERTY_FROM = "from";
  
  private String from;

  public static final String JSON_PROPERTY_TO = "to";
  
  private String to;

  public static final String JSON_PROPERTY_GRANULARITY = "granularity";
  
  private AnalyticsStatsGranularityEnum granularity;

  public static final String JSON_PROPERTY_POINTS = "points";
  
  private List<AnalyticsStatsTimeseriesPoint> points = new ArrayList<>();

  public AnalyticsStatsTimeseries() { 
  }

  public AnalyticsStatsTimeseries from(String from) {
    this.from = from;
    return this;
  }

  /**
   * Start of the range that was used
   * @return from
   */
  
  @JsonProperty(value = JSON_PROPERTY_FROM, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getFrom() {
    return from;
  }


  @JsonProperty(value = JSON_PROPERTY_FROM, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setFrom(String from) {
    this.from = from;
  }


  public AnalyticsStatsTimeseries to(String to) {
    this.to = to;
    return this;
  }

  /**
   * End of the range that was used
   * @return to
   */
  
  @JsonProperty(value = JSON_PROPERTY_TO, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getTo() {
    return to;
  }


  @JsonProperty(value = JSON_PROPERTY_TO, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setTo(String to) {
    this.to = to;
  }


  public AnalyticsStatsTimeseries granularity(AnalyticsStatsGranularityEnum granularity) {
    this.granularity = granularity;
    return this;
  }

  /**
   * Get granularity
   * @return granularity
   */
  
  @JsonProperty(value = JSON_PROPERTY_GRANULARITY, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public AnalyticsStatsGranularityEnum getGranularity() {
    return granularity;
  }


  @JsonProperty(value = JSON_PROPERTY_GRANULARITY, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setGranularity(AnalyticsStatsGranularityEnum granularity) {
    this.granularity = granularity;
  }


  public AnalyticsStatsTimeseries points(List<AnalyticsStatsTimeseriesPoint> points) {
    this.points = points;
    return this;
  }

  public AnalyticsStatsTimeseries addPointsItem(AnalyticsStatsTimeseriesPoint pointsItem) {
    if (this.points == null) {
      this.points = new ArrayList<>();
    }
    this.points.add(pointsItem);
    return this;
  }

  /**
   * One point per bucket of the range, oldest first
   * @return points
   */
  
  @JsonProperty(value = JSON_PROPERTY_POINTS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<AnalyticsStatsTimeseriesPoint> getPoints() {
    return points;
  }


  @JsonProperty(value = JSON_PROPERTY_POINTS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setPoints(List<AnalyticsStatsTimeseriesPoint> points) {
    this.points = points;
  }


  /**
   * Return true if this AnalyticsStatsTimeseries object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AnalyticsStatsTimeseries analyticsStatsTimeseries = (AnalyticsStatsTimeseries) o;
    return Objects.equals(this.from, analyticsStatsTimeseries.from) &&
        Objects.equals(this.to, analyticsStatsTimeseries.to) &&
        Objects.equals(this.granularity, analyticsStatsTimeseries.granularity) &&
        Objects.equals(this.points, analyticsStatsTimeseries.points);
  }

  @Override
  public int hashCode() {
    return Objects.hash(from, to, granularity, points);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AnalyticsStatsTimeseries {\n");
    sb.append("    from: ").append(toIndentedString(from)).append("\n");
    sb.append("    to: ").append(toIndentedString(to)).append("\n");
    sb.append("    granularity: ").append(toIndentedString(granularity)).append("\n");
    sb.append("    points: ").append(toIndentedString(points)).append("\n");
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

    // add `from` to the URL query string
    if (getFrom() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sfrom%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getFrom()))));
    }

    // add `to` to the URL query string
    if (getTo() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sto%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getTo()))));
    }

    // add `granularity` to the URL query string
    if (getGranularity() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sgranularity%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getGranularity()))));
    }

    // add `points` to the URL query string
    if (getPoints() != null) {
      for (int i = 0; i < getPoints().size(); i++) {
        if (getPoints().get(i) != null) {
          joiner.add(getPoints().get(i).toUrlQueryString(String.format(java.util.Locale.ROOT, "%spoints%s%s", prefix, suffix,
          "".equals(suffix) ? "" : String.format(java.util.Locale.ROOT, "%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    return joiner.toString();
  }
}

