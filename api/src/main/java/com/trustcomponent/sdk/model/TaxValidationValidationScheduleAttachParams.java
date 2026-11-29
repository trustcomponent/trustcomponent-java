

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
import com.trustcomponent.sdk.model.TaxValidationValidationFrequencyEnum;
import com.trustcomponent.sdk.model.TaxValidationValidationModeEnum;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * Also re-validate this identifier on a schedule, like createScheduleV2 does.
 */
@JsonPropertyOrder({
  TaxValidationValidationScheduleAttachParams.JSON_PROPERTY_FREQUENCY,
  TaxValidationValidationScheduleAttachParams.JSON_PROPERTY_MODE,
  TaxValidationValidationScheduleAttachParams.JSON_PROPERTY_PREFERRED_PROVIDER,
  TaxValidationValidationScheduleAttachParams.JSON_PROPERTY_IS_MANUAL_REVIEW_ON_AUTOMATIC_FAILURE,
  TaxValidationValidationScheduleAttachParams.JSON_PROPERTY_IS_ENABLED
})

public class TaxValidationValidationScheduleAttachParams {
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

  public TaxValidationValidationScheduleAttachParams() { 
  }

  public TaxValidationValidationScheduleAttachParams frequency(TaxValidationValidationFrequencyEnum frequency) {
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


  public TaxValidationValidationScheduleAttachParams mode(TaxValidationValidationModeEnum mode) {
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


  public TaxValidationValidationScheduleAttachParams preferredProvider(TaxValidationProviderEnum preferredProvider) {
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


  public TaxValidationValidationScheduleAttachParams isManualReviewOnAutomaticFailure(Boolean isManualReviewOnAutomaticFailure) {
    this.isManualReviewOnAutomaticFailure = isManualReviewOnAutomaticFailure;
    return this;
  }

  /**
   * Whether validations of the schedule go to manual review when they cannot be completed automatically. Defaults to true.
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


  public TaxValidationValidationScheduleAttachParams isEnabled(Boolean isEnabled) {
    this.isEnabled = isEnabled;
    return this;
  }

  /**
   * Whether the schedule runs. Defaults to true.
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
   * Return true if this TaxValidationValidationScheduleAttachParams object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TaxValidationValidationScheduleAttachParams taxValidationValidationScheduleAttachParams = (TaxValidationValidationScheduleAttachParams) o;
    return Objects.equals(this.frequency, taxValidationValidationScheduleAttachParams.frequency) &&
        Objects.equals(this.mode, taxValidationValidationScheduleAttachParams.mode) &&
        Objects.equals(this.preferredProvider, taxValidationValidationScheduleAttachParams.preferredProvider) &&
        Objects.equals(this.isManualReviewOnAutomaticFailure, taxValidationValidationScheduleAttachParams.isManualReviewOnAutomaticFailure) &&
        Objects.equals(this.isEnabled, taxValidationValidationScheduleAttachParams.isEnabled);
  }

  @Override
  public int hashCode() {
    return Objects.hash(frequency, mode, preferredProvider, isManualReviewOnAutomaticFailure, isEnabled);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TaxValidationValidationScheduleAttachParams {\n");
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

