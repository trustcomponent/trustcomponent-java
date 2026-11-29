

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
 * Key figures of a range, a bucket or a row
 */
@JsonPropertyOrder({
  AnalyticsStatsTotals.JSON_PROPERTY_PAGEVIEWS,
  AnalyticsStatsTotals.JSON_PROPERTY_SESSIONS,
  AnalyticsStatsTotals.JSON_PROPERTY_VISITORS,
  AnalyticsStatsTotals.JSON_PROPERTY_EVENTS,
  AnalyticsStatsTotals.JSON_PROPERTY_BOUNCES,
  AnalyticsStatsTotals.JSON_PROPERTY_BOUNCE_RATE_PERCENT,
  AnalyticsStatsTotals.JSON_PROPERTY_ENGAGED_SECONDS,
  AnalyticsStatsTotals.JSON_PROPERTY_AVERAGE_ENGAGED_SECONDS
})

public class AnalyticsStatsTotals {
  public static final String JSON_PROPERTY_PAGEVIEWS = "pageviews";
  
  private Long pageviews;

  public static final String JSON_PROPERTY_SESSIONS = "sessions";
  
  private Long sessions;

  public static final String JSON_PROPERTY_VISITORS = "visitors";
  
  private Long visitors;

  public static final String JSON_PROPERTY_EVENTS = "events";
  
  private Long events;

  public static final String JSON_PROPERTY_BOUNCES = "bounces";
  
  private Long bounces;

  public static final String JSON_PROPERTY_BOUNCE_RATE_PERCENT = "bounceRatePercent";
  
  private Double bounceRatePercent;

  public static final String JSON_PROPERTY_ENGAGED_SECONDS = "engagedSeconds";
  
  private Double engagedSeconds;

  public static final String JSON_PROPERTY_AVERAGE_ENGAGED_SECONDS = "averageEngagedSeconds";
  
  private Double averageEngagedSeconds;

  public AnalyticsStatsTotals() { 
  }

  public AnalyticsStatsTotals pageviews(Long pageviews) {
    this.pageviews = pageviews;
    return this;
  }

  /**
   * Pageviews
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


  public AnalyticsStatsTotals sessions(Long sessions) {
    this.sessions = sessions;
    return this;
  }

  /**
   * Sessions with at least one browser event; a session ends after 30 minutes without activity. Rows of the page and event dimensions (HOSTNAME, PATH, PATH_PATTERN, PAGE_TITLE, EVENT_NAME) count events, not sessions, and carry 0 here, as do bounces and engaged time; on PATH rows the entrances are the sessions that started on the page
   * @return sessions
   */
  
  @JsonProperty(value = JSON_PROPERTY_SESSIONS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getSessions() {
    return sessions;
  }


  @JsonProperty(value = JSON_PROPERTY_SESSIONS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setSessions(Long sessions) {
    this.sessions = sessions;
  }


  public AnalyticsStatsTotals visitors(Long visitors) {
    this.visitors = visitors;
    return this;
  }

  /**
   * Distinct visitors, recognised by visitor id where the visitor agreed and by session otherwise; estimated from the hourly aggregates (within about 1 %) when the range reaches beyond the time stored sessions are kept
   * @return visitors
   */
  
  @JsonProperty(value = JSON_PROPERTY_VISITORS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getVisitors() {
    return visitors;
  }


  @JsonProperty(value = JSON_PROPERTY_VISITORS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setVisitors(Long visitors) {
    this.visitors = visitors;
  }


  public AnalyticsStatsTotals events(Long events) {
    this.events = events;
    return this;
  }

  /**
   * All events, pageviews included
   * @return events
   */
  
  @JsonProperty(value = JSON_PROPERTY_EVENTS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getEvents() {
    return events;
  }


  @JsonProperty(value = JSON_PROPERTY_EVENTS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setEvents(Long events) {
    this.events = events;
  }


  public AnalyticsStatsTotals bounces(Long bounces) {
    this.bounces = bounces;
    return this;
  }

  /**
   * Sessions with a single pageview and no interaction
   * @return bounces
   */
  
  @JsonProperty(value = JSON_PROPERTY_BOUNCES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getBounces() {
    return bounces;
  }


  @JsonProperty(value = JSON_PROPERTY_BOUNCES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setBounces(Long bounces) {
    this.bounces = bounces;
  }


  public AnalyticsStatsTotals bounceRatePercent(Double bounceRatePercent) {
    this.bounceRatePercent = bounceRatePercent;
    return this;
  }

  /**
   * Bounces per session in percent; null without sessions
   * @return bounceRatePercent
   */
  
  @JsonProperty(value = JSON_PROPERTY_BOUNCE_RATE_PERCENT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getBounceRatePercent() {
    return bounceRatePercent;
  }


  @JsonProperty(value = JSON_PROPERTY_BOUNCE_RATE_PERCENT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setBounceRatePercent(Double bounceRatePercent) {
    this.bounceRatePercent = bounceRatePercent;
  }


  public AnalyticsStatsTotals engagedSeconds(Double engagedSeconds) {
    this.engagedSeconds = engagedSeconds;
    return this;
  }

  /**
   * Time the pages were visible and in use, summed over all sessions
   * @return engagedSeconds
   */
  
  @JsonProperty(value = JSON_PROPERTY_ENGAGED_SECONDS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getEngagedSeconds() {
    return engagedSeconds;
  }


  @JsonProperty(value = JSON_PROPERTY_ENGAGED_SECONDS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setEngagedSeconds(Double engagedSeconds) {
    this.engagedSeconds = engagedSeconds;
  }


  public AnalyticsStatsTotals averageEngagedSeconds(Double averageEngagedSeconds) {
    this.averageEngagedSeconds = averageEngagedSeconds;
    return this;
  }

  /**
   * Engaged time per session; null without sessions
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


  /**
   * Return true if this AnalyticsStatsTotals object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AnalyticsStatsTotals analyticsStatsTotals = (AnalyticsStatsTotals) o;
    return Objects.equals(this.pageviews, analyticsStatsTotals.pageviews) &&
        Objects.equals(this.sessions, analyticsStatsTotals.sessions) &&
        Objects.equals(this.visitors, analyticsStatsTotals.visitors) &&
        Objects.equals(this.events, analyticsStatsTotals.events) &&
        Objects.equals(this.bounces, analyticsStatsTotals.bounces) &&
        Objects.equals(this.bounceRatePercent, analyticsStatsTotals.bounceRatePercent) &&
        Objects.equals(this.engagedSeconds, analyticsStatsTotals.engagedSeconds) &&
        Objects.equals(this.averageEngagedSeconds, analyticsStatsTotals.averageEngagedSeconds);
  }

  @Override
  public int hashCode() {
    return Objects.hash(pageviews, sessions, visitors, events, bounces, bounceRatePercent, engagedSeconds, averageEngagedSeconds);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AnalyticsStatsTotals {\n");
    sb.append("    pageviews: ").append(toIndentedString(pageviews)).append("\n");
    sb.append("    sessions: ").append(toIndentedString(sessions)).append("\n");
    sb.append("    visitors: ").append(toIndentedString(visitors)).append("\n");
    sb.append("    events: ").append(toIndentedString(events)).append("\n");
    sb.append("    bounces: ").append(toIndentedString(bounces)).append("\n");
    sb.append("    bounceRatePercent: ").append(toIndentedString(bounceRatePercent)).append("\n");
    sb.append("    engagedSeconds: ").append(toIndentedString(engagedSeconds)).append("\n");
    sb.append("    averageEngagedSeconds: ").append(toIndentedString(averageEngagedSeconds)).append("\n");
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

    // add `pageviews` to the URL query string
    if (getPageviews() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%spageviews%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getPageviews()))));
    }

    // add `sessions` to the URL query string
    if (getSessions() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%ssessions%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getSessions()))));
    }

    // add `visitors` to the URL query string
    if (getVisitors() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%svisitors%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getVisitors()))));
    }

    // add `events` to the URL query string
    if (getEvents() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sevents%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getEvents()))));
    }

    // add `bounces` to the URL query string
    if (getBounces() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sbounces%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getBounces()))));
    }

    // add `bounceRatePercent` to the URL query string
    if (getBounceRatePercent() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sbounceRatePercent%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getBounceRatePercent()))));
    }

    // add `engagedSeconds` to the URL query string
    if (getEngagedSeconds() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sengagedSeconds%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getEngagedSeconds()))));
    }

    // add `averageEngagedSeconds` to the URL query string
    if (getAverageEngagedSeconds() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%saverageEngagedSeconds%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getAverageEngagedSeconds()))));
    }

    return joiner.toString();
  }
}

