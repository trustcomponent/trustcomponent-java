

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
import com.trustcomponent.sdk.model.TaxValidationValidationScheduleAttachParams;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * TaxValidationValidationCreateParams
 */
@JsonPropertyOrder({
  TaxValidationValidationCreateParams.JSON_PROPERTY_COUNTRY_CODE,
  TaxValidationValidationCreateParams.JSON_PROPERTY_RAW_VALUE,
  TaxValidationValidationCreateParams.JSON_PROPERTY_COMPANY_NAME,
  TaxValidationValidationCreateParams.JSON_PROPERTY_ADDRESS,
  TaxValidationValidationCreateParams.JSON_PROPERTY_REQUESTER_VAT_ID,
  TaxValidationValidationCreateParams.JSON_PROPERTY_CUSTOMER_METADATA,
  TaxValidationValidationCreateParams.JSON_PROPERTY_PREFERRED_PROVIDER,
  TaxValidationValidationCreateParams.JSON_PROPERTY_CORRELATION_ID,
  TaxValidationValidationCreateParams.JSON_PROPERTY_ATTACH_SCHEDULE
})

public class TaxValidationValidationCreateParams {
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

  public static final String JSON_PROPERTY_PREFERRED_PROVIDER = "preferredProvider";
  
  private TaxValidationProviderEnum preferredProvider;

  public static final String JSON_PROPERTY_CORRELATION_ID = "correlationId";
  
  private String correlationId;

  public static final String JSON_PROPERTY_ATTACH_SCHEDULE = "attachSchedule";
  
  private TaxValidationValidationScheduleAttachParams attachSchedule;

  public TaxValidationValidationCreateParams() { 
  }

  public TaxValidationValidationCreateParams countryCode(String countryCode) {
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


  public TaxValidationValidationCreateParams rawValue(String rawValue) {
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


  public TaxValidationValidationCreateParams companyName(String companyName) {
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


  public TaxValidationValidationCreateParams address(TaxValidationTaxAddressParams address) {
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


  public TaxValidationValidationCreateParams requesterVatId(String requesterVatId) {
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


  public TaxValidationValidationCreateParams customerMetadata(Map<String, String> customerMetadata) {
    this.customerMetadata = customerMetadata;
    return this;
  }

  public TaxValidationValidationCreateParams putCustomerMetadataItem(String key, String customerMetadataItem) {
    if (this.customerMetadata == null) {
      this.customerMetadata = new HashMap<>();
    }
    this.customerMetadata.put(key, customerMetadataItem);
    return this;
  }

  /**
   * Free-form key/value metadata. Max 20 entries; key must match [a-z0-9_-]+ (1..64 chars); value max 512 chars, no control characters. Carried through from request to result snapshot for downstream lookups.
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


  public TaxValidationValidationCreateParams preferredProvider(TaxValidationProviderEnum preferredProvider) {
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


  public TaxValidationValidationCreateParams correlationId(String correlationId) {
    this.correlationId = correlationId;
    return this;
  }

  /**
   * Your own id for this request, returned unchanged with the validation and its result.
   * @return correlationId
   */
  
  @JsonProperty(value = JSON_PROPERTY_CORRELATION_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getCorrelationId() {
    return correlationId;
  }


  @JsonProperty(value = JSON_PROPERTY_CORRELATION_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setCorrelationId(String correlationId) {
    this.correlationId = correlationId;
  }


  public TaxValidationValidationCreateParams attachSchedule(TaxValidationValidationScheduleAttachParams attachSchedule) {
    this.attachSchedule = attachSchedule;
    return this;
  }

  /**
   * Get attachSchedule
   * @return attachSchedule
   */
  
  @JsonProperty(value = JSON_PROPERTY_ATTACH_SCHEDULE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public TaxValidationValidationScheduleAttachParams getAttachSchedule() {
    return attachSchedule;
  }


  @JsonProperty(value = JSON_PROPERTY_ATTACH_SCHEDULE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAttachSchedule(TaxValidationValidationScheduleAttachParams attachSchedule) {
    this.attachSchedule = attachSchedule;
  }


  /**
   * Return true if this TaxValidationValidationCreateParams object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TaxValidationValidationCreateParams taxValidationValidationCreateParams = (TaxValidationValidationCreateParams) o;
    return Objects.equals(this.countryCode, taxValidationValidationCreateParams.countryCode) &&
        Objects.equals(this.rawValue, taxValidationValidationCreateParams.rawValue) &&
        Objects.equals(this.companyName, taxValidationValidationCreateParams.companyName) &&
        Objects.equals(this.address, taxValidationValidationCreateParams.address) &&
        Objects.equals(this.requesterVatId, taxValidationValidationCreateParams.requesterVatId) &&
        Objects.equals(this.customerMetadata, taxValidationValidationCreateParams.customerMetadata) &&
        Objects.equals(this.preferredProvider, taxValidationValidationCreateParams.preferredProvider) &&
        Objects.equals(this.correlationId, taxValidationValidationCreateParams.correlationId) &&
        Objects.equals(this.attachSchedule, taxValidationValidationCreateParams.attachSchedule);
  }

  @Override
  public int hashCode() {
    return Objects.hash(countryCode, rawValue, companyName, address, requesterVatId, customerMetadata, preferredProvider, correlationId, attachSchedule);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TaxValidationValidationCreateParams {\n");
    sb.append("    countryCode: ").append(toIndentedString(countryCode)).append("\n");
    sb.append("    rawValue: ").append(toIndentedString(rawValue)).append("\n");
    sb.append("    companyName: ").append(toIndentedString(companyName)).append("\n");
    sb.append("    address: ").append(toIndentedString(address)).append("\n");
    sb.append("    requesterVatId: ").append(toIndentedString(requesterVatId)).append("\n");
    sb.append("    customerMetadata: ").append(toIndentedString(customerMetadata)).append("\n");
    sb.append("    preferredProvider: ").append(toIndentedString(preferredProvider)).append("\n");
    sb.append("    correlationId: ").append(toIndentedString(correlationId)).append("\n");
    sb.append("    attachSchedule: ").append(toIndentedString(attachSchedule)).append("\n");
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

    // add `preferredProvider` to the URL query string
    if (getPreferredProvider() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%spreferredProvider%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getPreferredProvider()))));
    }

    // add `correlationId` to the URL query string
    if (getCorrelationId() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%scorrelationId%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getCorrelationId()))));
    }

    // add `attachSchedule` to the URL query string
    if (getAttachSchedule() != null) {
      joiner.add(getAttachSchedule().toUrlQueryString(prefix + "attachSchedule" + suffix));
    }

    return joiner.toString();
  }
}

