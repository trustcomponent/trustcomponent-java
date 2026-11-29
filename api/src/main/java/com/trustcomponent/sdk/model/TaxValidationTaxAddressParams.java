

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
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * TaxValidationTaxAddressParams
 */
@JsonPropertyOrder({
  TaxValidationTaxAddressParams.JSON_PROPERTY_STREET,
  TaxValidationTaxAddressParams.JSON_PROPERTY_POSTAL_CODE,
  TaxValidationTaxAddressParams.JSON_PROPERTY_CITY,
  TaxValidationTaxAddressParams.JSON_PROPERTY_REGION,
  TaxValidationTaxAddressParams.JSON_PROPERTY_COUNTRY_CODE
})

public class TaxValidationTaxAddressParams {
  public static final String JSON_PROPERTY_STREET = "street";
  
  private String street;

  public static final String JSON_PROPERTY_POSTAL_CODE = "postalCode";
  
  private String postalCode;

  public static final String JSON_PROPERTY_CITY = "city";
  
  private String city;

  public static final String JSON_PROPERTY_REGION = "region";
  
  private String region;

  public static final String JSON_PROPERTY_COUNTRY_CODE = "countryCode";
  
  private String countryCode;

  public TaxValidationTaxAddressParams() { 
  }

  public TaxValidationTaxAddressParams street(String street) {
    this.street = street;
    return this;
  }

  /**
   * Street and house number.
   * @return street
   */
  
  @JsonProperty(value = JSON_PROPERTY_STREET, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getStreet() {
    return street;
  }


  @JsonProperty(value = JSON_PROPERTY_STREET, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setStreet(String street) {
    this.street = street;
  }


  public TaxValidationTaxAddressParams postalCode(String postalCode) {
    this.postalCode = postalCode;
    return this;
  }

  /**
   * Postal code.
   * @return postalCode
   */
  
  @JsonProperty(value = JSON_PROPERTY_POSTAL_CODE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getPostalCode() {
    return postalCode;
  }


  @JsonProperty(value = JSON_PROPERTY_POSTAL_CODE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPostalCode(String postalCode) {
    this.postalCode = postalCode;
  }


  public TaxValidationTaxAddressParams city(String city) {
    this.city = city;
    return this;
  }

  /**
   * City.
   * @return city
   */
  
  @JsonProperty(value = JSON_PROPERTY_CITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getCity() {
    return city;
  }


  @JsonProperty(value = JSON_PROPERTY_CITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setCity(String city) {
    this.city = city;
  }


  public TaxValidationTaxAddressParams region(String region) {
    this.region = region;
    return this;
  }

  /**
   * Region or state, where the country has them.
   * @return region
   */
  
  @JsonProperty(value = JSON_PROPERTY_REGION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getRegion() {
    return region;
  }


  @JsonProperty(value = JSON_PROPERTY_REGION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setRegion(String region) {
    this.region = region;
  }


  public TaxValidationTaxAddressParams countryCode(String countryCode) {
    this.countryCode = countryCode;
    return this;
  }

  /**
   * Country, ISO 3166 alpha-2.
   * @return countryCode
   */
  
  @JsonProperty(value = JSON_PROPERTY_COUNTRY_CODE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getCountryCode() {
    return countryCode;
  }


  @JsonProperty(value = JSON_PROPERTY_COUNTRY_CODE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setCountryCode(String countryCode) {
    this.countryCode = countryCode;
  }


  /**
   * Return true if this TaxValidationTaxAddressParams object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TaxValidationTaxAddressParams taxValidationTaxAddressParams = (TaxValidationTaxAddressParams) o;
    return Objects.equals(this.street, taxValidationTaxAddressParams.street) &&
        Objects.equals(this.postalCode, taxValidationTaxAddressParams.postalCode) &&
        Objects.equals(this.city, taxValidationTaxAddressParams.city) &&
        Objects.equals(this.region, taxValidationTaxAddressParams.region) &&
        Objects.equals(this.countryCode, taxValidationTaxAddressParams.countryCode);
  }

  @Override
  public int hashCode() {
    return Objects.hash(street, postalCode, city, region, countryCode);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TaxValidationTaxAddressParams {\n");
    sb.append("    street: ").append(toIndentedString(street)).append("\n");
    sb.append("    postalCode: ").append(toIndentedString(postalCode)).append("\n");
    sb.append("    city: ").append(toIndentedString(city)).append("\n");
    sb.append("    region: ").append(toIndentedString(region)).append("\n");
    sb.append("    countryCode: ").append(toIndentedString(countryCode)).append("\n");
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

    // add `street` to the URL query string
    if (getStreet() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sstreet%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getStreet()))));
    }

    // add `postalCode` to the URL query string
    if (getPostalCode() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%spostalCode%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getPostalCode()))));
    }

    // add `city` to the URL query string
    if (getCity() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%scity%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getCity()))));
    }

    // add `region` to the URL query string
    if (getRegion() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sregion%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getRegion()))));
    }

    // add `countryCode` to the URL query string
    if (getCountryCode() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%scountryCode%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getCountryCode()))));
    }

    return joiner.toString();
  }
}

