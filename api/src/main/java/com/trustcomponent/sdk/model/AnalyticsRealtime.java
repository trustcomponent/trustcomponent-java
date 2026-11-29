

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
import com.trustcomponent.sdk.model.AnalyticsRealtimePage;
import com.trustcomponent.sdk.model.AnalyticsRealtimePoint;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * What happens on the website right now
 */
@JsonPropertyOrder({
  AnalyticsRealtime.JSON_PROPERTY_GENERATED_AT,
  AnalyticsRealtime.JSON_PROPERTY_ACTIVE_SESSIONS,
  AnalyticsRealtime.JSON_PROPERTY_PAGEVIEWS_PER_MINUTE,
  AnalyticsRealtime.JSON_PROPERTY_ACTIVE_PAGES
})

public class AnalyticsRealtime {
  public static final String JSON_PROPERTY_GENERATED_AT = "generatedAt";
  
  private String generatedAt;

  public static final String JSON_PROPERTY_ACTIVE_SESSIONS = "activeSessions";
  
  private Long activeSessions;

  public static final String JSON_PROPERTY_PAGEVIEWS_PER_MINUTE = "pageviewsPerMinute";
  
  private List<AnalyticsRealtimePoint> pageviewsPerMinute = new ArrayList<>();

  public static final String JSON_PROPERTY_ACTIVE_PAGES = "activePages";
  
  private List<AnalyticsRealtimePage> activePages = new ArrayList<>();

  public AnalyticsRealtime() { 
  }

  public AnalyticsRealtime generatedAt(String generatedAt) {
    this.generatedAt = generatedAt;
    return this;
  }

  /**
   * Time the snapshot was taken
   * @return generatedAt
   */
  
  @JsonProperty(value = JSON_PROPERTY_GENERATED_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getGeneratedAt() {
    return generatedAt;
  }


  @JsonProperty(value = JSON_PROPERTY_GENERATED_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setGeneratedAt(String generatedAt) {
    this.generatedAt = generatedAt;
  }


  public AnalyticsRealtime activeSessions(Long activeSessions) {
    this.activeSessions = activeSessions;
    return this;
  }

  /**
   * Sessions with an event in the last five minutes
   * @return activeSessions
   */
  
  @JsonProperty(value = JSON_PROPERTY_ACTIVE_SESSIONS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getActiveSessions() {
    return activeSessions;
  }


  @JsonProperty(value = JSON_PROPERTY_ACTIVE_SESSIONS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setActiveSessions(Long activeSessions) {
    this.activeSessions = activeSessions;
  }


  public AnalyticsRealtime pageviewsPerMinute(List<AnalyticsRealtimePoint> pageviewsPerMinute) {
    this.pageviewsPerMinute = pageviewsPerMinute;
    return this;
  }

  public AnalyticsRealtime addPageviewsPerMinuteItem(AnalyticsRealtimePoint pageviewsPerMinuteItem) {
    if (this.pageviewsPerMinute == null) {
      this.pageviewsPerMinute = new ArrayList<>();
    }
    this.pageviewsPerMinute.add(pageviewsPerMinuteItem);
    return this;
  }

  /**
   * Pageviews of each of the last thirty minutes, oldest first
   * @return pageviewsPerMinute
   */
  
  @JsonProperty(value = JSON_PROPERTY_PAGEVIEWS_PER_MINUTE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<AnalyticsRealtimePoint> getPageviewsPerMinute() {
    return pageviewsPerMinute;
  }


  @JsonProperty(value = JSON_PROPERTY_PAGEVIEWS_PER_MINUTE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setPageviewsPerMinute(List<AnalyticsRealtimePoint> pageviewsPerMinute) {
    this.pageviewsPerMinute = pageviewsPerMinute;
  }


  public AnalyticsRealtime activePages(List<AnalyticsRealtimePage> activePages) {
    this.activePages = activePages;
    return this;
  }

  public AnalyticsRealtime addActivePagesItem(AnalyticsRealtimePage activePagesItem) {
    if (this.activePages == null) {
      this.activePages = new ArrayList<>();
    }
    this.activePages.add(activePagesItem);
    return this;
  }

  /**
   * Pages the active sessions are on, most visited first
   * @return activePages
   */
  
  @JsonProperty(value = JSON_PROPERTY_ACTIVE_PAGES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<AnalyticsRealtimePage> getActivePages() {
    return activePages;
  }


  @JsonProperty(value = JSON_PROPERTY_ACTIVE_PAGES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setActivePages(List<AnalyticsRealtimePage> activePages) {
    this.activePages = activePages;
  }


  /**
   * Return true if this AnalyticsRealtime object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AnalyticsRealtime analyticsRealtime = (AnalyticsRealtime) o;
    return Objects.equals(this.generatedAt, analyticsRealtime.generatedAt) &&
        Objects.equals(this.activeSessions, analyticsRealtime.activeSessions) &&
        Objects.equals(this.pageviewsPerMinute, analyticsRealtime.pageviewsPerMinute) &&
        Objects.equals(this.activePages, analyticsRealtime.activePages);
  }

  @Override
  public int hashCode() {
    return Objects.hash(generatedAt, activeSessions, pageviewsPerMinute, activePages);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AnalyticsRealtime {\n");
    sb.append("    generatedAt: ").append(toIndentedString(generatedAt)).append("\n");
    sb.append("    activeSessions: ").append(toIndentedString(activeSessions)).append("\n");
    sb.append("    pageviewsPerMinute: ").append(toIndentedString(pageviewsPerMinute)).append("\n");
    sb.append("    activePages: ").append(toIndentedString(activePages)).append("\n");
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

    // add `generatedAt` to the URL query string
    if (getGeneratedAt() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sgeneratedAt%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getGeneratedAt()))));
    }

    // add `activeSessions` to the URL query string
    if (getActiveSessions() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sactiveSessions%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getActiveSessions()))));
    }

    // add `pageviewsPerMinute` to the URL query string
    if (getPageviewsPerMinute() != null) {
      for (int i = 0; i < getPageviewsPerMinute().size(); i++) {
        if (getPageviewsPerMinute().get(i) != null) {
          joiner.add(getPageviewsPerMinute().get(i).toUrlQueryString(String.format(java.util.Locale.ROOT, "%spageviewsPerMinute%s%s", prefix, suffix,
          "".equals(suffix) ? "" : String.format(java.util.Locale.ROOT, "%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    // add `activePages` to the URL query string
    if (getActivePages() != null) {
      for (int i = 0; i < getActivePages().size(); i++) {
        if (getActivePages().get(i) != null) {
          joiner.add(getActivePages().get(i).toUrlQueryString(String.format(java.util.Locale.ROOT, "%sactivePages%s%s", prefix, suffix,
          "".equals(suffix) ? "" : String.format(java.util.Locale.ROOT, "%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    return joiner.toString();
  }
}

