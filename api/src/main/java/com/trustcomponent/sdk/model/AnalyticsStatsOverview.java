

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
 * Key figures of a range and of its comparison period, the range moved back by whole calendar days (or by its own length when it does not start at midnight)
 */
@JsonPropertyOrder({
  AnalyticsStatsOverview.JSON_PROPERTY_FROM,
  AnalyticsStatsOverview.JSON_PROPERTY_TO,
  AnalyticsStatsOverview.JSON_PROPERTY_PREVIOUS_FROM,
  AnalyticsStatsOverview.JSON_PROPERTY_PREVIOUS_TO,
  AnalyticsStatsOverview.JSON_PROPERTY_CURRENT,
  AnalyticsStatsOverview.JSON_PROPERTY_PREVIOUS
})

public class AnalyticsStatsOverview {
  public static final String JSON_PROPERTY_FROM = "from";
  
  private String from;

  public static final String JSON_PROPERTY_TO = "to";
  
  private String to;

  public static final String JSON_PROPERTY_PREVIOUS_FROM = "previousFrom";
  
  private String previousFrom;

  public static final String JSON_PROPERTY_PREVIOUS_TO = "previousTo";
  
  private String previousTo;

  public static final String JSON_PROPERTY_CURRENT = "current";
  
  private AnalyticsStatsTotals current;

  public static final String JSON_PROPERTY_PREVIOUS = "previous";
  
  private AnalyticsStatsTotals previous;

  public AnalyticsStatsOverview() { 
  }

  public AnalyticsStatsOverview from(String from) {
    this.from = from;
    return this;
  }

  /**
   * Start of the range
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


  public AnalyticsStatsOverview to(String to) {
    this.to = to;
    return this;
  }

  /**
   * End of the range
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


  public AnalyticsStatsOverview previousFrom(String previousFrom) {
    this.previousFrom = previousFrom;
    return this;
  }

  /**
   * Start of the period before the range
   * @return previousFrom
   */
  
  @JsonProperty(value = JSON_PROPERTY_PREVIOUS_FROM, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getPreviousFrom() {
    return previousFrom;
  }


  @JsonProperty(value = JSON_PROPERTY_PREVIOUS_FROM, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setPreviousFrom(String previousFrom) {
    this.previousFrom = previousFrom;
  }


  public AnalyticsStatsOverview previousTo(String previousTo) {
    this.previousTo = previousTo;
    return this;
  }

  /**
   * End of the period before the range
   * @return previousTo
   */
  
  @JsonProperty(value = JSON_PROPERTY_PREVIOUS_TO, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getPreviousTo() {
    return previousTo;
  }


  @JsonProperty(value = JSON_PROPERTY_PREVIOUS_TO, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setPreviousTo(String previousTo) {
    this.previousTo = previousTo;
  }


  public AnalyticsStatsOverview current(AnalyticsStatsTotals current) {
    this.current = current;
    return this;
  }

  /**
   * Get current
   * @return current
   */
  
  @JsonProperty(value = JSON_PROPERTY_CURRENT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public AnalyticsStatsTotals getCurrent() {
    return current;
  }


  @JsonProperty(value = JSON_PROPERTY_CURRENT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setCurrent(AnalyticsStatsTotals current) {
    this.current = current;
  }


  public AnalyticsStatsOverview previous(AnalyticsStatsTotals previous) {
    this.previous = previous;
    return this;
  }

  /**
   * Get previous
   * @return previous
   */
  
  @JsonProperty(value = JSON_PROPERTY_PREVIOUS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public AnalyticsStatsTotals getPrevious() {
    return previous;
  }


  @JsonProperty(value = JSON_PROPERTY_PREVIOUS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrevious(AnalyticsStatsTotals previous) {
    this.previous = previous;
  }


  /**
   * Return true if this AnalyticsStatsOverview object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AnalyticsStatsOverview analyticsStatsOverview = (AnalyticsStatsOverview) o;
    return Objects.equals(this.from, analyticsStatsOverview.from) &&
        Objects.equals(this.to, analyticsStatsOverview.to) &&
        Objects.equals(this.previousFrom, analyticsStatsOverview.previousFrom) &&
        Objects.equals(this.previousTo, analyticsStatsOverview.previousTo) &&
        Objects.equals(this.current, analyticsStatsOverview.current) &&
        Objects.equals(this.previous, analyticsStatsOverview.previous);
  }

  @Override
  public int hashCode() {
    return Objects.hash(from, to, previousFrom, previousTo, current, previous);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AnalyticsStatsOverview {\n");
    sb.append("    from: ").append(toIndentedString(from)).append("\n");
    sb.append("    to: ").append(toIndentedString(to)).append("\n");
    sb.append("    previousFrom: ").append(toIndentedString(previousFrom)).append("\n");
    sb.append("    previousTo: ").append(toIndentedString(previousTo)).append("\n");
    sb.append("    current: ").append(toIndentedString(current)).append("\n");
    sb.append("    previous: ").append(toIndentedString(previous)).append("\n");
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

    // add `previousFrom` to the URL query string
    if (getPreviousFrom() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%spreviousFrom%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getPreviousFrom()))));
    }

    // add `previousTo` to the URL query string
    if (getPreviousTo() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%spreviousTo%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getPreviousTo()))));
    }

    // add `current` to the URL query string
    if (getCurrent() != null) {
      joiner.add(getCurrent().toUrlQueryString(prefix + "current" + suffix));
    }

    // add `previous` to the URL query string
    if (getPrevious() != null) {
      joiner.add(getPrevious().toUrlQueryString(prefix + "previous" + suffix));
    }

    return joiner.toString();
  }
}

