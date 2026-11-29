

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
import com.trustcomponent.sdk.model.TaxValidationProviderEnum;
import com.trustcomponent.sdk.model.TaxValidationTaxAddressParams;
import com.trustcomponent.sdk.model.TaxValidationValidationFrequencyEnum;
import com.trustcomponent.sdk.model.TaxValidationValidationModeEnum;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * Creates a recurring validation schedule. Like a normal validation, only countryCode + rawValue are required; scheme, normalizedValue and the underlying TaxIdentifier are derived/resolved server-side. 
 */
@JsonPropertyOrder({
  TaxValidationScheduleCreateParams.JSON_PROPERTY_COUNTRY_CODE,
  TaxValidationScheduleCreateParams.JSON_PROPERTY_RAW_VALUE,
  TaxValidationScheduleCreateParams.JSON_PROPERTY_COMPANY_NAME,
  TaxValidationScheduleCreateParams.JSON_PROPERTY_ADDRESS,
  TaxValidationScheduleCreateParams.JSON_PROPERTY_REQUESTER_VAT_ID,
  TaxValidationScheduleCreateParams.JSON_PROPERTY_CUSTOMER_METADATA,
  TaxValidationScheduleCreateParams.JSON_PROPERTY_FREQUENCY,
  TaxValidationScheduleCreateParams.JSON_PROPERTY_MODE,
  TaxValidationScheduleCreateParams.JSON_PROPERTY_PREFERRED_PROVIDER,
  TaxValidationScheduleCreateParams.JSON_PROPERTY_IS_MANUAL_REVIEW_ON_AUTOMATIC_FAILURE,
  TaxValidationScheduleCreateParams.JSON_PROPERTY_IS_ENABLED
})

public class TaxValidationScheduleCreateParams {
  public static final String JSON_PROPERTY_COUNTRY_CODE = "countryCode";
  
  private String countryCode;

  public static final String JSON_PROPERTY_RAW_VALUE = "rawValue";
  
  private String rawValue;

  public static final String JSON_PROPERTY_COMPANY_NAME = "companyName";
  
  private String companyName;

  public static final String JSON_PROPERTY_ADDRESS = "address";
  
  private TaxValidationTaxAddressParams address;

  public static final String JSON_PROPERTY_REQUESTER_VAT_ID = "requesterVatId";
  
  private String requesterVatId;

  public static final String JSON_PROPERTY_CUSTOMER_METADATA = "customerMetadata";
  
  private Map<String, String> customerMetadata = new HashMap<>();

  public static final String JSON_PROPERTY_FREQUENCY = "frequency";
  
  private TaxValidationValidationFrequencyEnum frequency;

  public static final String JSON_PROPERTY_MODE = "mode";
  
  private TaxValidationValidationModeEnum mode;

  public static final String JSON_PROPERTY_PREFERRED_PROVIDER = "preferredProvider";
  
  private TaxValidationProviderEnum preferredProvider;

  public static final String JSON_PROPERTY_IS_MANUAL_REVIEW_ON_AUTOMATIC_FAILURE = "isManualReviewOnAutomaticFailure";
  
  private Boolean isManualReviewOnAutomaticFailure;

  public static final String JSON_PROPERTY_IS_ENABLED = "isEnabled";
  
  private Boolean isEnabled;

  public TaxValidationScheduleCreateParams() { 
  }

  public TaxValidationScheduleCreateParams countryCode(String countryCode) {
    this.countryCode = countryCode;
    return this;
  }

  /**
   * ISO 3166 alpha-2 country code. The TaxIdentifierScheme is derived automatically.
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


  public TaxValidationScheduleCreateParams rawValue(String rawValue) {
    this.rawValue = rawValue;
    return this;
  }

  /**
   * The tax identifier as you have it; spaces, dots, dashes and underscores are removed, at most 20 characters remain.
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


  public TaxValidationScheduleCreateParams companyName(String companyName) {
    this.companyName = companyName;
    return this;
  }

  /**
   * Company name to compare with the registry, at most 256 characters.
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


  public TaxValidationScheduleCreateParams address(TaxValidationTaxAddressParams address) {
    this.address = address;
    return this;
  }

  /**
   * Get address
   * @return address
   */
  
  @JsonProperty(value = JSON_PROPERTY_ADDRESS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public TaxValidationTaxAddressParams getAddress() {
    return address;
  }


  @JsonProperty(value = JSON_PROPERTY_ADDRESS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAddress(TaxValidationTaxAddressParams address) {
    this.address = address;
  }


  public TaxValidationScheduleCreateParams requesterVatId(String requesterVatId) {
    this.requesterVatId = requesterVatId;
    return this;
  }

  /**
   * Your own VAT ID. A German one makes the BZSt confirm a non-German EU VAT ID (qualified confirmation); VIES receives it for its qualified check.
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


  public TaxValidationScheduleCreateParams customerMetadata(Map<String, String> customerMetadata) {
    this.customerMetadata = customerMetadata;
    return this;
  }

  public TaxValidationScheduleCreateParams putCustomerMetadataItem(String key, String customerMetadataItem) {
    if (this.customerMetadata == null) {
      this.customerMetadata = new HashMap<>();
    }
    this.customerMetadata.put(key, customerMetadataItem);
    return this;
  }

  /**
   * Free-form key/value metadata supplied by the customer. Max 20 entries; key must match [a-z0-9_-]+ (1..64 chars); value max 512 chars, no control characters.
   * @return customerMetadata
   */
  
  @JsonProperty(value = JSON_PROPERTY_CUSTOMER_METADATA, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Map<String, String> getCustomerMetadata() {
    return customerMetadata;
  }


  @JsonProperty(value = JSON_PROPERTY_CUSTOMER_METADATA, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setCustomerMetadata(Map<String, String> customerMetadata) {
    this.customerMetadata = customerMetadata;
  }


  public TaxValidationScheduleCreateParams frequency(TaxValidationValidationFrequencyEnum frequency) {
    this.frequency = frequency;
    return this;
  }

  /**
   * Get frequency
   * @return frequency
   */
  
  @JsonProperty(value = JSON_PROPERTY_FREQUENCY, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public TaxValidationValidationFrequencyEnum getFrequency() {
    return frequency;
  }


  @JsonProperty(value = JSON_PROPERTY_FREQUENCY, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setFrequency(TaxValidationValidationFrequencyEnum frequency) {
    this.frequency = frequency;
  }


  public TaxValidationScheduleCreateParams mode(TaxValidationValidationModeEnum mode) {
    this.mode = mode;
    return this;
  }

  /**
   * Get mode
   * @return mode
   */
  
  @JsonProperty(value = JSON_PROPERTY_MODE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public TaxValidationValidationModeEnum getMode() {
    return mode;
  }


  @JsonProperty(value = JSON_PROPERTY_MODE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setMode(TaxValidationValidationModeEnum mode) {
    this.mode = mode;
  }


  public TaxValidationScheduleCreateParams preferredProvider(TaxValidationProviderEnum preferredProvider) {
    this.preferredProvider = preferredProvider;
    return this;
  }

  /**
   * Get preferredProvider
   * @return preferredProvider
   */
  
  @JsonProperty(value = JSON_PROPERTY_PREFERRED_PROVIDER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public TaxValidationProviderEnum getPreferredProvider() {
    return preferredProvider;
  }


  @JsonProperty(value = JSON_PROPERTY_PREFERRED_PROVIDER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPreferredProvider(TaxValidationProviderEnum preferredProvider) {
    this.preferredProvider = preferredProvider;
  }


  public TaxValidationScheduleCreateParams isManualReviewOnAutomaticFailure(Boolean isManualReviewOnAutomaticFailure) {
    this.isManualReviewOnAutomaticFailure = isManualReviewOnAutomaticFailure;
    return this;
  }

  /**
   * Whether validations started by this schedule are routed to the manual review queue when they cannot be completed automatically. Overrides the tax validator setting. Defaults to true.
   * @return isManualReviewOnAutomaticFailure
   */
  
  @JsonProperty(value = JSON_PROPERTY_IS_MANUAL_REVIEW_ON_AUTOMATIC_FAILURE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getIsManualReviewOnAutomaticFailure() {
    return isManualReviewOnAutomaticFailure;
  }


  @JsonProperty(value = JSON_PROPERTY_IS_MANUAL_REVIEW_ON_AUTOMATIC_FAILURE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setIsManualReviewOnAutomaticFailure(Boolean isManualReviewOnAutomaticFailure) {
    this.isManualReviewOnAutomaticFailure = isManualReviewOnAutomaticFailure;
  }


  public TaxValidationScheduleCreateParams isEnabled(Boolean isEnabled) {
    this.isEnabled = isEnabled;
    return this;
  }

  /**
   * Defaults to true.
   * @return isEnabled
   */
  
  @JsonProperty(value = JSON_PROPERTY_IS_ENABLED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getIsEnabled() {
    return isEnabled;
  }


  @JsonProperty(value = JSON_PROPERTY_IS_ENABLED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setIsEnabled(Boolean isEnabled) {
    this.isEnabled = isEnabled;
  }


  /**
   * Return true if this TaxValidationScheduleCreateParams object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TaxValidationScheduleCreateParams taxValidationScheduleCreateParams = (TaxValidationScheduleCreateParams) o;
    return Objects.equals(this.countryCode, taxValidationScheduleCreateParams.countryCode) &&
        Objects.equals(this.rawValue, taxValidationScheduleCreateParams.rawValue) &&
        Objects.equals(this.companyName, taxValidationScheduleCreateParams.companyName) &&
        Objects.equals(this.address, taxValidationScheduleCreateParams.address) &&
        Objects.equals(this.requesterVatId, taxValidationScheduleCreateParams.requesterVatId) &&
        Objects.equals(this.customerMetadata, taxValidationScheduleCreateParams.customerMetadata) &&
        Objects.equals(this.frequency, taxValidationScheduleCreateParams.frequency) &&
        Objects.equals(this.mode, taxValidationScheduleCreateParams.mode) &&
        Objects.equals(this.preferredProvider, taxValidationScheduleCreateParams.preferredProvider) &&
        Objects.equals(this.isManualReviewOnAutomaticFailure, taxValidationScheduleCreateParams.isManualReviewOnAutomaticFailure) &&
        Objects.equals(this.isEnabled, taxValidationScheduleCreateParams.isEnabled);
  }

  @Override
  public int hashCode() {
    return Objects.hash(countryCode, rawValue, companyName, address, requesterVatId, customerMetadata, frequency, mode, preferredProvider, isManualReviewOnAutomaticFailure, isEnabled);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TaxValidationScheduleCreateParams {\n");
    sb.append("    countryCode: ").append(toIndentedString(countryCode)).append("\n");
    sb.append("    rawValue: ").append(toIndentedString(rawValue)).append("\n");
    sb.append("    companyName: ").append(toIndentedString(companyName)).append("\n");
    sb.append("    address: ").append(toIndentedString(address)).append("\n");
    sb.append("    requesterVatId: ").append(toIndentedString(requesterVatId)).append("\n");
    sb.append("    customerMetadata: ").append(toIndentedString(customerMetadata)).append("\n");
    sb.append("    frequency: ").append(toIndentedString(frequency)).append("\n");
    sb.append("    mode: ").append(toIndentedString(mode)).append("\n");
    sb.append("    preferredProvider: ").append(toIndentedString(preferredProvider)).append("\n");
    sb.append("    isManualReviewOnAutomaticFailure: ").append(toIndentedString(isManualReviewOnAutomaticFailure)).append("\n");
    sb.append("    isEnabled: ").append(toIndentedString(isEnabled)).append("\n");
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

    // add `countryCode` to the URL query string
    if (getCountryCode() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%scountryCode%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getCountryCode()))));
    }

    // add `rawValue` to the URL query string
    if (getRawValue() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%srawValue%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getRawValue()))));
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

    // add `frequency` to the URL query string
    if (getFrequency() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sfrequency%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getFrequency()))));
    }

    // add `mode` to the URL query string
    if (getMode() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%smode%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getMode()))));
    }

    // add `preferredProvider` to the URL query string
    if (getPreferredProvider() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%spreferredProvider%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getPreferredProvider()))));
    }

    // add `isManualReviewOnAutomaticFailure` to the URL query string
    if (getIsManualReviewOnAutomaticFailure() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sisManualReviewOnAutomaticFailure%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getIsManualReviewOnAutomaticFailure()))));
    }

    // add `isEnabled` to the URL query string
    if (getIsEnabled() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sisEnabled%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getIsEnabled()))));
    }

    return joiner.toString();
  }
}

