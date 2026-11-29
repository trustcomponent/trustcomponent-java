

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
 * Registry that answered or should answer: VIES (EU), BZST (Germany), HMRC (United Kingdom), SWISS_UID (Switzerland), BRREG (Norway), ABR (Australia), NZBN (New Zealand); MANUAL for a manual review.
 */
public enum TaxValidationProviderEnum {
  
  VIES("VIES"),
  
  BZST("BZST"),
  
  HMRC("HMRC"),
  
  SWISS_UID("SWISS_UID"),
  
  BRREG("BRREG"),
  
  ABR("ABR"),
  
  NZBN("NZBN"),
  
  MANUAL("MANUAL");

  private String value;

  TaxValidationProviderEnum(String value) {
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
  public static TaxValidationProviderEnum fromValue(String value) {
    for (TaxValidationProviderEnum b : TaxValidationProviderEnum.values()) {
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

