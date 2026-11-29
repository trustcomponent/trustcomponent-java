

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
 * PENDING accepted, PROCESSING at the registry, WAITING_FOR_RETRY the registry was unavailable and is asked again at nextRetryAt, WAITING_FOR_MANUAL_REVIEW in the manual review queue, COMPLETED the result is there, CANCELLED stopped without result.
 */
public enum TaxValidationValidationRequestStatusEnum {
  
  PENDING("PENDING"),
  
  PROCESSING("PROCESSING"),
  
  WAITING_FOR_RETRY("WAITING_FOR_RETRY"),
  
  WAITING_FOR_MANUAL_REVIEW("WAITING_FOR_MANUAL_REVIEW"),
  
  COMPLETED("COMPLETED"),
  
  CANCELLED("CANCELLED");

  private String value;

  TaxValidationValidationRequestStatusEnum(String value) {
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
  public static TaxValidationValidationRequestStatusEnum fromValue(String value) {
    for (TaxValidationValidationRequestStatusEnum b : TaxValidationValidationRequestStatusEnum.values()) {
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

