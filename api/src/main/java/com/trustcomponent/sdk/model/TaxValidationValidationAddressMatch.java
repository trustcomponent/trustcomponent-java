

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
import com.trustcomponent.sdk.model.TaxValidationMatchStatusEnum;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * TaxValidationValidationAddressMatch
 */
@JsonPropertyOrder({
  TaxValidationValidationAddressMatch.JSON_PROPERTY_STREET,
  TaxValidationValidationAddressMatch.JSON_PROPERTY_POSTAL_CODE,
  TaxValidationValidationAddressMatch.JSON_PROPERTY_CITY,
  TaxValidationValidationAddressMatch.JSON_PROPERTY_REGION,
  TaxValidationValidationAddressMatch.JSON_PROPERTY_COUNTRY_CODE
})

public class TaxValidationValidationAddressMatch {
  public static final String JSON_PROPERTY_STREET = "street";
  
  private TaxValidationMatchStatusEnum street;

  public static final String JSON_PROPERTY_POSTAL_CODE = "postalCode";
  
  private TaxValidationMatchStatusEnum postalCode;

  public static final String JSON_PROPERTY_CITY = "city";
  
  private TaxValidationMatchStatusEnum city;

  public static final String JSON_PROPERTY_REGION = "region";
  
  private TaxValidationMatchStatusEnum region;

  public static final String JSON_PROPERTY_COUNTRY_CODE = "countryCode";
  
  private TaxValidationMatchStatusEnum countryCode;

  public TaxValidationValidationAddressMatch() { 
  }

  public TaxValidationValidationAddressMatch street(TaxValidationMatchStatusEnum street) {
    this.street = street;
    return this;
  }

  /**
   * Get street
   * @return street
   */
  
  @JsonProperty(value = JSON_PROPERTY_STREET, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public TaxValidationMatchStatusEnum getStreet() {
    return street;
  }


  @JsonProperty(value = JSON_PROPERTY_STREET, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setStreet(TaxValidationMatchStatusEnum street) {
    this.street = street;
  }


  public TaxValidationValidationAddressMatch postalCode(TaxValidationMatchStatusEnum postalCode) {
    this.postalCode = postalCode;
    return this;
  }

  /**
   * Get postalCode
   * @return postalCode
   */
  
  @JsonProperty(value = JSON_PROPERTY_POSTAL_CODE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public TaxValidationMatchStatusEnum getPostalCode() {
    return postalCode;
  }


  @JsonProperty(value = JSON_PROPERTY_POSTAL_CODE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setPostalCode(TaxValidationMatchStatusEnum postalCode) {
    this.postalCode = postalCode;
  }


  public TaxValidationValidationAddressMatch city(TaxValidationMatchStatusEnum city) {
    this.city = city;
    return this;
  }

  /**
   * Get city
   * @return city
   */
  
  @JsonProperty(value = JSON_PROPERTY_CITY, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public TaxValidationMatchStatusEnum getCity() {
    return city;
  }


  @JsonProperty(value = JSON_PROPERTY_CITY, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setCity(TaxValidationMatchStatusEnum city) {
    this.city = city;
  }


  public TaxValidationValidationAddressMatch region(TaxValidationMatchStatusEnum region) {
    this.region = region;
    return this;
  }

  /**
   * Get region
   * @return region
   */
  
  @JsonProperty(value = JSON_PROPERTY_REGION, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public TaxValidationMatchStatusEnum getRegion() {
    return region;
  }


  @JsonProperty(value = JSON_PROPERTY_REGION, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setRegion(TaxValidationMatchStatusEnum region) {
    this.region = region;
  }


  public TaxValidationValidationAddressMatch countryCode(TaxValidationMatchStatusEnum countryCode) {
    this.countryCode = countryCode;
    return this;
  }

  /**
   * Get countryCode
   * @return countryCode
   */
  
  @JsonProperty(value = JSON_PROPERTY_COUNTRY_CODE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public TaxValidationMatchStatusEnum getCountryCode() {
    return countryCode;
  }


  @JsonProperty(value = JSON_PROPERTY_COUNTRY_CODE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setCountryCode(TaxValidationMatchStatusEnum countryCode) {
    this.countryCode = countryCode;
  }


  /**
   * Return true if this TaxValidationValidationAddressMatch object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TaxValidationValidationAddressMatch taxValidationValidationAddressMatch = (TaxValidationValidationAddressMatch) o;
    return Objects.equals(this.street, taxValidationValidationAddressMatch.street) &&
        Objects.equals(this.postalCode, taxValidationValidationAddressMatch.postalCode) &&
        Objects.equals(this.city, taxValidationValidationAddressMatch.city) &&
        Objects.equals(this.region, taxValidationValidationAddressMatch.region) &&
        Objects.equals(this.countryCode, taxValidationValidationAddressMatch.countryCode);
  }

  @Override
  public int hashCode() {
    return Objects.hash(street, postalCode, city, region, countryCode);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TaxValidationValidationAddressMatch {\n");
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

