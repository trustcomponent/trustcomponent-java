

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
 * What technically happened at the registry. SOURCE_TIMEOUT, SOURCE_UNAVAILABLE, RATE_LIMITED and TECHNICAL_ERROR are retried automatically; NOT_USED for a manual result.
 */
public enum TaxValidationProviderStatusEnum {
  
  SUCCESS("SUCCESS"),
  
  INVALID_INPUT("INVALID_INPUT"),
  
  REQUESTER_REJECTED("REQUESTER_REJECTED"),
  
  REQUEST_REJECTED("REQUEST_REJECTED"),
  
  ACCESS_BLOCKED("ACCESS_BLOCKED"),
  
  SOURCE_TIMEOUT("SOURCE_TIMEOUT"),
  
  SOURCE_UNAVAILABLE("SOURCE_UNAVAILABLE"),
  
  RATE_LIMITED("RATE_LIMITED"),
  
  AUTHENTICATION_FAILED("AUTHENTICATION_FAILED"),
  
  TECHNICAL_ERROR("TECHNICAL_ERROR"),
  
  NOT_SUPPORTED("NOT_SUPPORTED"),
  
  PLAN_RESTRICTED("PLAN_RESTRICTED"),
  
  NOT_USED("NOT_USED");

  private String value;

  TaxValidationProviderStatusEnum(String value) {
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
  public static TaxValidationProviderStatusEnum fromValue(String value) {
    for (TaxValidationProviderStatusEnum b : TaxValidationProviderStatusEnum.values()) {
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

