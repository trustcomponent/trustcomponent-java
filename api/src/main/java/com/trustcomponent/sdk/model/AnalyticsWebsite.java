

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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * A website of the project the API key belongs to
 */
@JsonPropertyOrder({
  AnalyticsWebsite.JSON_PROPERTY_ID,
  AnalyticsWebsite.JSON_PROPERTY_NAME,
  AnalyticsWebsite.JSON_PROPERTY_HOSTNAMES,
  AnalyticsWebsite.JSON_PROPERTY_TIME_ZONE
})

public class AnalyticsWebsite {
  public static final String JSON_PROPERTY_ID = "id";
  
  private UUID id;

  public static final String JSON_PROPERTY_NAME = "name";
  
  private String name;

  public static final String JSON_PROPERTY_HOSTNAMES = "hostnames";
  
  private List<String> hostnames = new ArrayList<>();

  public static final String JSON_PROPERTY_TIME_ZONE = "timeZone";
  
  private String timeZone;

  public AnalyticsWebsite() { 
  }

  public AnalyticsWebsite id(UUID id) {
    this.id = id;
    return this;
  }

  /**
   * Id of the website
   * @return id
   */
  
  @JsonProperty(value = JSON_PROPERTY_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getId() {
    return id;
  }


  @JsonProperty(value = JSON_PROPERTY_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setId(UUID id) {
    this.id = id;
  }


  public AnalyticsWebsite name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Name of the website
   * @return name
   */
  
  @JsonProperty(value = JSON_PROPERTY_NAME, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getName() {
    return name;
  }


  @JsonProperty(value = JSON_PROPERTY_NAME, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setName(String name) {
    this.name = name;
  }


  public AnalyticsWebsite hostnames(List<String> hostnames) {
    this.hostnames = hostnames;
    return this;
  }

  public AnalyticsWebsite addHostnamesItem(String hostnamesItem) {
    if (this.hostnames == null) {
      this.hostnames = new ArrayList<>();
    }
    this.hostnames.add(hostnamesItem);
    return this;
  }

  /**
   * Hostnames whose pageviews the website accepts
   * @return hostnames
   */
  
  @JsonProperty(value = JSON_PROPERTY_HOSTNAMES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<String> getHostnames() {
    return hostnames;
  }


  @JsonProperty(value = JSON_PROPERTY_HOSTNAMES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setHostnames(List<String> hostnames) {
    this.hostnames = hostnames;
  }


  public AnalyticsWebsite timeZone(String timeZone) {
    this.timeZone = timeZone;
    return this;
  }

  /**
   * Time zone the days of the statistics start in, as an IANA zone id
   * @return timeZone
   */
  
  @JsonProperty(value = JSON_PROPERTY_TIME_ZONE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getTimeZone() {
    return timeZone;
  }


  @JsonProperty(value = JSON_PROPERTY_TIME_ZONE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setTimeZone(String timeZone) {
    this.timeZone = timeZone;
  }


  /**
   * Return true if this AnalyticsWebsite object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AnalyticsWebsite analyticsWebsite = (AnalyticsWebsite) o;
    return Objects.equals(this.id, analyticsWebsite.id) &&
        Objects.equals(this.name, analyticsWebsite.name) &&
        Objects.equals(this.hostnames, analyticsWebsite.hostnames) &&
        Objects.equals(this.timeZone, analyticsWebsite.timeZone);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, name, hostnames, timeZone);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AnalyticsWebsite {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    hostnames: ").append(toIndentedString(hostnames)).append("\n");
    sb.append("    timeZone: ").append(toIndentedString(timeZone)).append("\n");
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

    // add `id` to the URL query string
    if (getId() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sid%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getId()))));
    }

    // add `name` to the URL query string
    if (getName() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sname%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getName()))));
    }

    // add `hostnames` to the URL query string
    if (getHostnames() != null) {
      for (int i = 0; i < getHostnames().size(); i++) {
        joiner.add(String.format(java.util.Locale.ROOT, "%shostnames%s%s=%s", prefix, suffix,
            "".equals(suffix) ? "" : String.format(java.util.Locale.ROOT, "%s%d%s", containerPrefix, i, containerSuffix),
            ApiClient.urlEncode(ApiClient.valueToString(getHostnames().get(i)))));
      }
    }

    // add `timeZone` to the URL query string
    if (getTimeZone() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%stimeZone%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getTimeZone()))));
    }

    return joiner.toString();
  }
}

