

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
 * VALID the registry confirmed the identifier, INVALID it rejected it (not registered, deregistered or inactive), UNKNOWN no verdict, SOURCE_UNAVAILABLE the registry could not be reached after every retry, NOT_SUPPORTED no registry checks this scheme automatically, PLAN_RESTRICTED the registry needs the all-registries option of the plan.
 */
public enum TaxValidationValidationOutcomeEnum {
  
  VALID("VALID"),
  
  INVALID("INVALID"),
  
  UNKNOWN("UNKNOWN"),
  
  SOURCE_UNAVAILABLE("SOURCE_UNAVAILABLE"),
  
  NOT_SUPPORTED("NOT_SUPPORTED"),
  
  PLAN_RESTRICTED("PLAN_RESTRICTED");

  private String value;

  TaxValidationValidationOutcomeEnum(String value) {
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
  public static TaxValidationValidationOutcomeEnum fromValue(String value) {
    for (TaxValidationValidationOutcomeEnum b : TaxValidationValidationOutcomeEnum.values()) {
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

