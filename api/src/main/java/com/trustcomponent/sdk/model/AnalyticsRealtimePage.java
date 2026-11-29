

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
 * A page active sessions are on
 */
@JsonPropertyOrder({
  AnalyticsRealtimePage.JSON_PROPERTY_PATH,
  AnalyticsRealtimePage.JSON_PROPERTY_ACTIVE_SESSIONS
})

public class AnalyticsRealtimePage {
  public static final String JSON_PROPERTY_PATH = "path";
  
  private String path;

  public static final String JSON_PROPERTY_ACTIVE_SESSIONS = "activeSessions";
  
  private Long activeSessions;

  public AnalyticsRealtimePage() { 
  }

  public AnalyticsRealtimePage path(String path) {
    this.path = path;
    return this;
  }

  /**
   * Path of the page
   * @return path
   */
  
  @JsonProperty(value = JSON_PROPERTY_PATH, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getPath() {
    return path;
  }


  @JsonProperty(value = JSON_PROPERTY_PATH, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setPath(String path) {
    this.path = path;
  }


  public AnalyticsRealtimePage activeSessions(Long activeSessions) {
    this.activeSessions = activeSessions;
    return this;
  }

  /**
   * Active sessions whose latest pageview is this page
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


  /**
   * Return true if this AnalyticsRealtimePage object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AnalyticsRealtimePage analyticsRealtimePage = (AnalyticsRealtimePage) o;
    return Objects.equals(this.path, analyticsRealtimePage.path) &&
        Objects.equals(this.activeSessions, analyticsRealtimePage.activeSessions);
  }

  @Override
  public int hashCode() {
    return Objects.hash(path, activeSessions);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AnalyticsRealtimePage {\n");
    sb.append("    path: ").append(toIndentedString(path)).append("\n");
    sb.append("    activeSessions: ").append(toIndentedString(activeSessions)).append("\n");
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

    // add `path` to the URL query string
    if (getPath() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%spath%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getPath()))));
    }

    // add `activeSessions` to the URL query string
    if (getActiveSessions() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sactiveSessions%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getActiveSessions()))));
    }

    return joiner.toString();
  }
}

