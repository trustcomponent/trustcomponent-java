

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
import com.trustcomponent.sdk.model.TaxValidationTaxAddress;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * TaxValidationValidationResponseData
 */
@JsonPropertyOrder({
  TaxValidationValidationResponseData.JSON_PROPERTY_COMPANY_NAME,
  TaxValidationValidationResponseData.JSON_PROPERTY_ADDRESS,
  TaxValidationValidationResponseData.JSON_PROPERTY_SOURCE_REFERENCE,
  TaxValidationValidationResponseData.JSON_PROPERTY_PROVIDER_MESSAGE
})

public class TaxValidationValidationResponseData {
  public static final String JSON_PROPERTY_COMPANY_NAME = "companyName";
  
  private String companyName;

  public static final String JSON_PROPERTY_ADDRESS = "address";
  
  private TaxValidationTaxAddress address;

  public static final String JSON_PROPERTY_SOURCE_REFERENCE = "sourceReference";
  
  private String sourceReference;

  public static final String JSON_PROPERTY_PROVIDER_MESSAGE = "providerMessage";
  
  private String providerMessage;

  public TaxValidationValidationResponseData() { 
  }

  public TaxValidationValidationResponseData companyName(String companyName) {
    this.companyName = companyName;
    return this;
  }

  /**
   * Company name as the registry has it.
   * @return companyName
   */
  
  @JsonProperty(value = JSON_PROPERTY_COMPANY_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getCompanyName() {
    return companyName;
  }


  @JsonProperty(value = JSON_PROPERTY_COMPANY_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setCompanyName(String companyName) {
    this.companyName = companyName;
  }


  public TaxValidationValidationResponseData address(TaxValidationTaxAddress address) {
    this.address = address;
    return this;
  }

  /**
   * Get address
   * @return address
   */
  
  @JsonProperty(value = JSON_PROPERTY_ADDRESS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public TaxValidationTaxAddress getAddress() {
    return address;
  }


  @JsonProperty(value = JSON_PROPERTY_ADDRESS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAddress(TaxValidationTaxAddress address) {
    this.address = address;
  }


  public TaxValidationValidationResponseData sourceReference(String sourceReference) {
    this.sourceReference = sourceReference;
    return this;
  }

  /**
   * Reference of the registry for this check, for VIES the consultation number.
   * @return sourceReference
   */
  
  @JsonProperty(value = JSON_PROPERTY_SOURCE_REFERENCE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getSourceReference() {
    return sourceReference;
  }


  @JsonProperty(value = JSON_PROPERTY_SOURCE_REFERENCE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSourceReference(String sourceReference) {
    this.sourceReference = sourceReference;
  }


  public TaxValidationValidationResponseData providerMessage(String providerMessage) {
    this.providerMessage = providerMessage;
    return this;
  }

  /**
   * Message of the registry, where it sent one.
   * @return providerMessage
   */
  
  @JsonProperty(value = JSON_PROPERTY_PROVIDER_MESSAGE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getProviderMessage() {
    return providerMessage;
  }


  @JsonProperty(value = JSON_PROPERTY_PROVIDER_MESSAGE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setProviderMessage(String providerMessage) {
    this.providerMessage = providerMessage;
  }


  /**
   * Return true if this TaxValidationValidationResponseData object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TaxValidationValidationResponseData taxValidationValidationResponseData = (TaxValidationValidationResponseData) o;
    return Objects.equals(this.companyName, taxValidationValidationResponseData.companyName) &&
        Objects.equals(this.address, taxValidationValidationResponseData.address) &&
        Objects.equals(this.sourceReference, taxValidationValidationResponseData.sourceReference) &&
        Objects.equals(this.providerMessage, taxValidationValidationResponseData.providerMessage);
  }

  @Override
  public int hashCode() {
    return Objects.hash(companyName, address, sourceReference, providerMessage);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TaxValidationValidationResponseData {\n");
    sb.append("    companyName: ").append(toIndentedString(companyName)).append("\n");
    sb.append("    address: ").append(toIndentedString(address)).append("\n");
    sb.append("    sourceReference: ").append(toIndentedString(sourceReference)).append("\n");
    sb.append("    providerMessage: ").append(toIndentedString(providerMessage)).append("\n");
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
      joiner.add(getAddress().toUrlQueryString(prefix + "address" + suffix));
    }

    // add `sourceReference` to the URL query string
    if (getSourceReference() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%ssourceReference%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getSourceReference()))));
    }

    // add `providerMessage` to the URL query string
    if (getProviderMessage() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sproviderMessage%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getProviderMessage()))));
    }

    return joiner.toString();
  }
}

