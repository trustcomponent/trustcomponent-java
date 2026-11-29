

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
 * Operator of a filter; MATCHES takes a regular expression
 */
public enum AnalyticsStatsFilterOperatorEnum {
  
  IS("IS"),
  
  IS_NOT("IS_NOT"),
  
  CONTAINS("CONTAINS"),
  
  NOT_CONTAINS("NOT_CONTAINS"),
  
  STARTS_WITH("STARTS_WITH"),
  
  ENDS_WITH("ENDS_WITH"),
  
  MATCHES("MATCHES");

  private String value;

  AnalyticsStatsFilterOperatorEnum(String value) {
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
  public static AnalyticsStatsFilterOperatorEnum fromValue(String value) {
    for (AnalyticsStatsFilterOperatorEnum b : AnalyticsStatsFilterOperatorEnum.values()) {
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

