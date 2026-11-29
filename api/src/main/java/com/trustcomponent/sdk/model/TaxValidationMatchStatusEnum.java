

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
 * MATCH the registry confirms your value, NO_MATCH it contradicts it, PARTIAL_MATCH some address fields match and others do not, NOT_REQUESTED you did not send the field, NOT_PROVIDED the registry returned nothing for it, UNKNOWN not evaluated (the outcome was not VALID).
 */
public enum TaxValidationMatchStatusEnum {
  
  MATCH("MATCH"),
  
  NO_MATCH("NO_MATCH"),
  
  PARTIAL_MATCH("PARTIAL_MATCH"),
  
  NOT_REQUESTED("NOT_REQUESTED"),
  
  NOT_PROVIDED("NOT_PROVIDED"),
  
  UNKNOWN("UNKNOWN");

  private String value;

  TaxValidationMatchStatusEnum(String value) {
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
  public static TaxValidationMatchStatusEnum fromValue(String value) {
    for (TaxValidationMatchStatusEnum b : TaxValidationMatchStatusEnum.values()) {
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

