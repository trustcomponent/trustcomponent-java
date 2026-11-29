

package com.trustcomponent.sdk.model;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.StringJoiner;
import java.util.Objects;
import java.util.Map;
import java.util.HashMap;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Kind of data an event carries; it decides which plan feature and which collection setting of the website the event needs (never, only with consent, always). BASIC is accepted for pageview and pageleave only.
 */
public enum AnalyticsEventCategoryEnum {
  
  BASIC("BASIC"),
  
  IDENTITY("IDENTITY"),
  
  CUSTOM_EVENTS("CUSTOM_EVENTS"),
  
  AUTOCAPTURE("AUTOCAPTURE"),
  
  FORMS("FORMS"),
  
  CONTENT_MEDIA("CONTENT_MEDIA"),
  
  COMMERCE("COMMERCE"),
  
  EXPERIMENTS("EXPERIMENTS"),
  
  WEB_VITALS("WEB_VITALS"),
  
  ERRORS("ERRORS"),
  
  NETWORK_DIAGNOSTICS("NETWORK_DIAGNOSTICS"),
  
  CONSOLE_DIAGNOSTICS("CONSOLE_DIAGNOSTICS"),
  
  HEATMAPS("HEATMAPS"),
  
  REPLAY("REPLAY");

  private String value;

  AnalyticsEventCategoryEnum(String value) {
    this.value = value;
  }

  @JsonValue
  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  @JsonCreator
  public static AnalyticsEventCategoryEnum fromValue(String value) {
    for (AnalyticsEventCategoryEnum b : AnalyticsEventCategoryEnum.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }

  /**
   * Convert the instance into URL query string.
   *
   * @param prefix prefix of the query string
   * @return URL query string
   */
  public String toUrlQueryString(String prefix) {
    if (prefix == null) {
      prefix = "";
    }

    return String.format(java.util.Locale.ROOT, "%s=%s", prefix, this.toString());
  }

}

