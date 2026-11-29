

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
import com.trustcomponent.sdk.model.TaxValidationTaxIdentifierSchemeEnum;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * Echo of the input the validation was run with — including the customerMetadata you supplied, so results can be correlated back to your request.
 */
@JsonPropertyOrder({
  TaxValidationValidationInput.JSON_PROPERTY_SCHEME,
  TaxValidationValidationInput.JSON_PROPERTY_COUNTRY_CODE,
  TaxValidationValidationInput.JSON_PROPERTY_RAW_VALUE,
  TaxValidationValidationInput.JSON_PROPERTY_NORMALIZED_VALUE,
  TaxValidationValidationInput.JSON_PROPERTY_COMPANY_NAME,
  TaxValidationValidationInput.JSON_PROPERTY_ADDRESS,
  TaxValidationValidationInput.JSON_PROPERTY_REQUESTER_VAT_ID,
  TaxValidationValidationInput.JSON_PROPERTY_CUSTOMER_METADATA
})

public class TaxValidationValidationInput {
  public static final String JSON_PROPERTY_SCHEME = "scheme";
  
  private TaxValidationTaxIdentifierSchemeEnum scheme;

  public static final String JSON_PROPERTY_COUNTRY_CODE = "countryCode";
  
  private String countryCode;

  public static final String JSON_PROPERTY_RAW_VALUE = "rawValue";
  
  private String rawValue;

  public static final String JSON_PROPERTY_NORMALIZED_VALUE = "normalizedValue";
  
  private String normalizedValue;

  public static final String JSON_PROPERTY_COMPANY_NAME = "companyName";
  
  private String companyName;

  public static final String JSON_PROPERTY_ADDRESS = "address";
  
  private TaxValidationTaxAddress address;

  public static final String JSON_PROPERTY_REQUESTER_VAT_ID = "requesterVatId";
  
  private String requesterVatId;

  public static final String JSON_PROPERTY_CUSTOMER_METADATA = "customerMetadata";
  
  private Map<String, String> customerMetadata = new HashMap<>();

  public TaxValidationValidationInput() { 
  }

  public TaxValidationValidationInput scheme(TaxValidationTaxIdentifierSchemeEnum scheme) {
    this.scheme = scheme;
    return this;
  }

  /**
   * Get scheme
   * @return scheme
   */
  
  @JsonProperty(value = JSON_PROPERTY_SCHEME, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public TaxValidationTaxIdentifierSchemeEnum getScheme() {
    return scheme;
  }


  @JsonProperty(value = JSON_PROPERTY_SCHEME, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setScheme(TaxValidationTaxIdentifierSchemeEnum scheme) {
    this.scheme = scheme;
  }


  public TaxValidationValidationInput countryCode(String countryCode) {
    this.countryCode = countryCode;
    return this;
  }

  /**
   * Country as sent, ISO 3166 alpha-2.
   * @return countryCode
   */
  
  @JsonProperty(value = JSON_PROPERTY_COUNTRY_CODE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getCountryCode() {
    return countryCode;
  }


  @JsonProperty(value = JSON_PROPERTY_COUNTRY_CODE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setCountryCode(String countryCode) {
    this.countryCode = countryCode;
  }


  public TaxValidationValidationInput rawValue(String rawValue) {
    this.rawValue = rawValue;
    return this;
  }

  /**
   * The tax identifier as sent.
   * @return rawValue
   */
  
  @JsonProperty(value = JSON_PROPERTY_RAW_VALUE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getRawValue() {
    return rawValue;
  }


  @JsonProperty(value = JSON_PROPERTY_RAW_VALUE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setRawValue(String rawValue) {
    this.rawValue = rawValue;
  }


  public TaxValidationValidationInput normalizedValue(String normalizedValue) {
    this.normalizedValue = normalizedValue;
    return this;
  }

  /**
   * The tax identifier after normalization, with country prefix where the scheme has one.
   * @return normalizedValue
   */
  
  @JsonProperty(value = JSON_PROPERTY_NORMALIZED_VALUE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getNormalizedValue() {
    return normalizedValue;
  }


  @JsonProperty(value = JSON_PROPERTY_NORMALIZED_VALUE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setNormalizedValue(String normalizedValue) {
    this.normalizedValue = normalizedValue;
  }


  public TaxValidationValidationInput companyName(String companyName) {
    this.companyName = companyName;
    return this;
  }

  /**
   * Company name as sent.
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


  public TaxValidationValidationInput address(TaxValidationTaxAddress address) {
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


  public TaxValidationValidationInput requesterVatId(String requesterVatId) {
    this.requesterVatId = requesterVatId;
    return this;
  }

  /**
   * Requester VAT ID as sent.
   * @return requesterVatId
   */
  
  @JsonProperty(value = JSON_PROPERTY_REQUESTER_VAT_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getRequesterVatId() {
    return requesterVatId;
  }


  @JsonProperty(value = JSON_PROPERTY_REQUESTER_VAT_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setRequesterVatId(String requesterVatId) {
    this.requesterVatId = requesterVatId;
  }


  public TaxValidationValidationInput customerMetadata(Map<String, String> customerMetadata) {
    this.customerMetadata = customerMetadata;
    return this;
  }

  public TaxValidationValidationInput putCustomerMetadataItem(String key, String customerMetadataItem) {
    if (this.customerMetadata == null) {
      this.customerMetadata = new HashMap<>();
    }
    this.customerMetadata.put(key, customerMetadataItem);
    return this;
  }

  /**
   * The customerMetadata of the request.
   * @return customerMetadata
   */
  
  @JsonProperty(value = JSON_PROPERTY_CUSTOMER_METADATA, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Map<String, String> getCustomerMetadata() {
    return customerMetadata;
  }


  @JsonProperty(value = JSON_PROPERTY_CUSTOMER_METADATA, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setCustomerMetadata(Map<String, String> customerMetadata) {
    this.customerMetadata = customerMetadata;
  }


  /**
   * Return true if this TaxValidationValidationInput object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TaxValidationValidationInput taxValidationValidationInput = (TaxValidationValidationInput) o;
    return Objects.equals(this.scheme, taxValidationValidationInput.scheme) &&
        Objects.equals(this.countryCode, taxValidationValidationInput.countryCode) &&
        Objects.equals(this.rawValue, taxValidationValidationInput.rawValue) &&
        Objects.equals(this.normalizedValue, taxValidationValidationInput.normalizedValue) &&
        Objects.equals(this.companyName, taxValidationValidationInput.companyName) &&
        Objects.equals(this.address, taxValidationValidationInput.address) &&
        Objects.equals(this.requesterVatId, taxValidationValidationInput.requesterVatId) &&
        Objects.equals(this.customerMetadata, taxValidationValidationInput.customerMetadata);
  }

  @Override
  public int hashCode() {
    return Objects.hash(scheme, countryCode, rawValue, normalizedValue, companyName, address, requesterVatId, customerMetadata);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TaxValidationValidationInput {\n");
    sb.append("    scheme: ").append(toIndentedString(scheme)).append("\n");
    sb.append("    countryCode: ").append(toIndentedString(countryCode)).append("\n");
    sb.append("    rawValue: ").append(toIndentedString(rawValue)).append("\n");
    sb.append("    normalizedValue: ").append(toIndentedString(normalizedValue)).append("\n");
    sb.append("    companyName: ").append(toIndentedString(companyName)).append("\n");
    sb.append("    address: ").append(toIndentedString(address)).append("\n");
    sb.append("    requesterVatId: ").append(toIndentedString(requesterVatId)).append("\n");
    sb.append("    customerMetadata: ").append(toIndentedString(customerMetadata)).append("\n");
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

    // add `scheme` to the URL query string
    if (getScheme() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sscheme%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getScheme()))));
    }

    // add `countryCode` to the URL query string
    if (getCountryCode() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%scountryCode%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getCountryCode()))));
    }

    // add `rawValue` to the URL query string
    if (getRawValue() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%srawValue%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getRawValue()))));
    }

    // add `normalizedValue` to the URL query string
    if (getNormalizedValue() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%snormalizedValue%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getNormalizedValue()))));
    }

    // add `companyName` to the URL query string
    if (getCompanyName() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%scompanyName%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getCompanyName()))));
    }

    // add `address` to the URL query string
    if (getAddress() != null) {
      joiner.add(getAddress().toUrlQueryString(prefix + "address" + suffix));
    }

    // add `requesterVatId` to the URL query string
    if (getRequesterVatId() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%srequesterVatId%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getRequesterVatId()))));
    }

    // add `customerMetadata` to the URL query string
    if (getCustomerMetadata() != null) {
      for (String _key : getCustomerMetadata().keySet()) {
        joiner.add(String.format(java.util.Locale.ROOT, "%scustomerMetadata%s%s=%s", prefix, suffix,
            "".equals(suffix) ? "" : String.format(java.util.Locale.ROOT, "%s%d%s", containerPrefix, _key, containerSuffix),
            getCustomerMetadata().get(_key), ApiClient.urlEncode(ApiClient.valueToString(getCustomerMetadata().get(_key)))));
      }
    }

    return joiner.toString();
  }
}

