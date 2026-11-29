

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
import com.trustcomponent.sdk.model.TaxValidationValidationAddressMatch;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * TaxValidationValidationMatch
 */
@JsonPropertyOrder({
  TaxValidationValidationMatch.JSON_PROPERTY_COMPANY_NAME,
  TaxValidationValidationMatch.JSON_PROPERTY_ADDRESS,
  TaxValidationValidationMatch.JSON_PROPERTY_ADDRESS_DETAILS
})

public class TaxValidationValidationMatch {
  public static final String JSON_PROPERTY_COMPANY_NAME = "companyName";
  
  private TaxValidationMatchStatusEnum companyName;

  public static final String JSON_PROPERTY_ADDRESS = "address";
  
  private TaxValidationMatchStatusEnum address;

  public static final String JSON_PROPERTY_ADDRESS_DETAILS = "addressDetails";
  
  private TaxValidationValidationAddressMatch addressDetails;

  public TaxValidationValidationMatch() { 
  }

  public TaxValidationValidationMatch companyName(TaxValidationMatchStatusEnum companyName) {
    this.companyName = companyName;
    return this;
  }

  /**
   * Get companyName
   * @return companyName
   */
  
  @JsonProperty(value = JSON_PROPERTY_COMPANY_NAME, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public TaxValidationMatchStatusEnum getCompanyName() {
    return companyName;
  }


  @JsonProperty(value = JSON_PROPERTY_COMPANY_NAME, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setCompanyName(TaxValidationMatchStatusEnum companyName) {
    this.companyName = companyName;
  }


  public TaxValidationValidationMatch address(TaxValidationMatchStatusEnum address) {
    this.address = address;
    return this;
  }

  /**
   * Get address
   * @return address
   */
  
  @JsonProperty(value = JSON_PROPERTY_ADDRESS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public TaxValidationMatchStatusEnum getAddress() {
    return address;
  }


  @JsonProperty(value = JSON_PROPERTY_ADDRESS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setAddress(TaxValidationMatchStatusEnum address) {
    this.address = address;
  }


  public TaxValidationValidationMatch addressDetails(TaxValidationValidationAddressMatch addressDetails) {
    this.addressDetails = addressDetails;
    return this;
  }

  /**
   * Get addressDetails
   * @return addressDetails
   */
  
  @JsonProperty(value = JSON_PROPERTY_ADDRESS_DETAILS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public TaxValidationValidationAddressMatch getAddressDetails() {
    return addressDetails;
  }


  @JsonProperty(value = JSON_PROPERTY_ADDRESS_DETAILS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setAddressDetails(TaxValidationValidationAddressMatch addressDetails) {
    this.addressDetails = addressDetails;
  }


  /**
   * Return true if this TaxValidationValidationMatch object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TaxValidationValidationMatch taxValidationValidationMatch = (TaxValidationValidationMatch) o;
    return Objects.equals(this.companyName, taxValidationValidationMatch.companyName) &&
        Objects.equals(this.address, taxValidationValidationMatch.address) &&
        Objects.equals(this.addressDetails, taxValidationValidationMatch.addressDetails);
  }

  @Override
  public int hashCode() {
    return Objects.hash(companyName, address, addressDetails);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TaxValidationValidationMatch {\n");
    sb.append("    companyName: ").append(toIndentedString(companyName)).append("\n");
    sb.append("    address: ").append(toIndentedString(address)).append("\n");
    sb.append("    addressDetails: ").append(toIndentedString(addressDetails)).append("\n");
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

    // add `companyName` to the URL query string
    if (getCompanyName() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%scompanyName%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getCompanyName()))));
    }

    // add `address` to the URL query string
    if (getAddress() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%saddress%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getAddress()))));
    }

    // add `addressDetails` to the URL query string
    if (getAddressDetails() != null) {
      joiner.add(getAddressDetails().toUrlQueryString(prefix + "addressDetails" + suffix));
    }

    return joiner.toString();
  }
}

