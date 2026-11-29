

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
 * The kind of tax identifier, derived from the country code.
 */
public enum TaxValidationTaxIdentifierSchemeEnum {
  
  EU_VAT("EU_VAT"),
  
  UK_VAT("UK_VAT"),
  
  CH_UID("CH_UID"),
  
  NO_ORGANIZATION_NUMBER("NO_ORGANIZATION_NUMBER"),
  
  AU_ABN("AU_ABN"),
  
  NZ_NZBN("NZ_NZBN"),
  
  SG_UEN("SG_UEN"),
  
  MY_TIN("MY_TIN"),
  
  IN_GSTIN("IN_GSTIN"),
  
  CA_BN("CA_BN"),
  
  OTHER("OTHER");

  private String value;

  TaxValidationTaxIdentifierSchemeEnum(String value) {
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
  public static TaxValidationTaxIdentifierSchemeEnum fromValue(String value) {
    for (TaxValidationTaxIdentifierSchemeEnum b : TaxValidationTaxIdentifierSchemeEnum.values()) {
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

