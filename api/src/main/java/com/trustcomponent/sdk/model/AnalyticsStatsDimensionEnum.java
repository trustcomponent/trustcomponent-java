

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
 * A dimension of the statistics. PATH, PATH_PATTERN, PAGE_TITLE, HOSTNAME, EVENT_NAME and SOURCE are fields of an event; the others are fields of the session — ENTRY_PATH and EXIT_PATH are its first and last page, BOUNCE is &#x60;true&#x60; or &#x60;false&#x60;, SOURCE is BROWSER or SERVER, NETWORK is the name of the network operator the visit came through. AUTOMATED is &#x60;true&#x60; or &#x60;false&#x60;: a session that came through a data centre and showed no sign of a person is left out of every figure unless a filter on AUTOMATED asks for it. 
 */
public enum AnalyticsStatsDimensionEnum {
  
  HOSTNAME("HOSTNAME"),
  
  PATH("PATH"),
  
  PATH_PATTERN("PATH_PATTERN"),
  
  PAGE_TITLE("PAGE_TITLE"),
  
  ENTRY_PATH("ENTRY_PATH"),
  
  EXIT_PATH("EXIT_PATH"),
  
  REFERRER_SOURCE("REFERRER_SOURCE"),
  
  REFERRER_HOST("REFERRER_HOST"),
  
  UTM_SOURCE("UTM_SOURCE"),
  
  UTM_MEDIUM("UTM_MEDIUM"),
  
  UTM_CAMPAIGN("UTM_CAMPAIGN"),
  
  UTM_TERM("UTM_TERM"),
  
  UTM_CONTENT("UTM_CONTENT"),
  
  COUNTRY("COUNTRY"),
  
  REGION("REGION"),
  
  CITY("CITY"),
  
  DEVICE_CLASS("DEVICE_CLASS"),
  
  BROWSER("BROWSER"),
  
  BROWSER_VERSION("BROWSER_VERSION"),
  
  OS("OS"),
  
  OS_VERSION("OS_VERSION"),
  
  DEVICE_MODEL("DEVICE_MODEL"),
  
  LANGUAGE("LANGUAGE"),
  
  TIME_ZONE("TIME_ZONE"),
  
  VIEWPORT_SIZE("VIEWPORT_SIZE"),
  
  SCREEN_SIZE("SCREEN_SIZE"),
  
  EVENT_NAME("EVENT_NAME"),
  
  SOURCE("SOURCE"),
  
  NETWORK("NETWORK"),
  
  BOUNCE("BOUNCE"),
  
  AUTOMATED("AUTOMATED");

  private String value;

  AnalyticsStatsDimensionEnum(String value) {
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
  public static AnalyticsStatsDimensionEnum fromValue(String value) {
    for (AnalyticsStatsDimensionEnum b : AnalyticsStatsDimensionEnum.values()) {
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

