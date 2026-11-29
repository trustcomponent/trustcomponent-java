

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
import java.util.UUID;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * TaxValidationSchedule
 */
@JsonPropertyOrder({
  TaxValidationSchedule.JSON_PROPERTY_SCHEDULE_ID,
  TaxValidationSchedule.JSON_PROPERTY_TAX_IDENTIFIER_ID,
  TaxValidationSchedule.JSON_PROPERTY_COUNTRY_CODE,
  TaxValidationSchedule.JSON_PROPERTY_NORMALIZED_VALUE,
  TaxValidationSchedule.JSON_PROPERTY_FREQUENCY,
  TaxValidationSchedule.JSON_PROPERTY_MODE,
  TaxValidationSchedule.JSON_PROPERTY_PREFERRED_PROVIDER,
  TaxValidationSchedule.JSON_PROPERTY_IS_MANUAL_REVIEW_ON_AUTOMATIC_FAILURE,
  TaxValidationSchedule.JSON_PROPERTY_IS_ENABLED,
  TaxValidationSchedule.JSON_PROPERTY_NEXT_RUN_AT,
  TaxValidationSchedule.JSON_PROPERTY_LAST_RUN_AT,
  TaxValidationSchedule.JSON_PROPERTY_LATEST_VALIDATION_RESULT_ID
})

public class TaxValidationSchedule {
  public static final String JSON_PROPERTY_SCHEDULE_ID = "scheduleId";
  
  private UUID scheduleId;

  public static final String JSON_PROPERTY_TAX_IDENTIFIER_ID = "taxIdentifierId";
  
  private UUID taxIdentifierId;

  public static final String JSON_PROPERTY_COUNTRY_CODE = "countryCode";
  
  private String countryCode;

  public static final String JSON_PROPERTY_NORMALIZED_VALUE = "normalizedValue";
  
  private String normalizedValue;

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

  public static final String JSON_PROPERTY_NEXT_RUN_AT = "nextRunAt";
  
  private String nextRunAt;

  public static final String JSON_PROPERTY_LAST_RUN_AT = "lastRunAt";
  
  private String lastRunAt;

  public static final String JSON_PROPERTY_LATEST_VALIDATION_RESULT_ID = "latestValidationResultId";
  
  private UUID latestValidationResultId;

  public TaxValidationSchedule() { 
  }

  public TaxValidationSchedule scheduleId(UUID scheduleId) {
    this.scheduleId = scheduleId;
    return this;
  }

  /**
   * Id of the schedule.
   * @return scheduleId
   */
  
  @JsonProperty(value = JSON_PROPERTY_SCHEDULE_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getScheduleId() {
    return scheduleId;
  }


  @JsonProperty(value = JSON_PROPERTY_SCHEDULE_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setScheduleId(UUID scheduleId) {
    this.scheduleId = scheduleId;
  }


  public TaxValidationSchedule taxIdentifierId(UUID taxIdentifierId) {
    this.taxIdentifierId = taxIdentifierId;
    return this;
  }

  /**
   * Id of the stored tax identifier the schedule re-validates.
   * @return taxIdentifierId
   */
  
  @JsonProperty(value = JSON_PROPERTY_TAX_IDENTIFIER_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getTaxIdentifierId() {
    return taxIdentifierId;
  }


  @JsonProperty(value = JSON_PROPERTY_TAX_IDENTIFIER_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setTaxIdentifierId(UUID taxIdentifierId) {
    this.taxIdentifierId = taxIdentifierId;
  }


  public TaxValidationSchedule countryCode(String countryCode) {
    this.countryCode = countryCode;
    return this;
  }

  /**
   * Country of the tax identifier, ISO 3166 alpha-2.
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


  public TaxValidationSchedule normalizedValue(String normalizedValue) {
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


  public TaxValidationSchedule frequency(TaxValidationValidationFrequencyEnum frequency) {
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


  public TaxValidationSchedule mode(TaxValidationValidationModeEnum mode) {
    this.mode = mode;
    return this;
  }

  /**
   * Get mode
   * @return mode
   */
  
  @JsonProperty(value = JSON_PROPERTY_MODE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public TaxValidationValidationModeEnum getMode() {
    return mode;
  }


  @JsonProperty(value = JSON_PROPERTY_MODE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setMode(TaxValidationValidationModeEnum mode) {
    this.mode = mode;
  }


  public TaxValidationSchedule preferredProvider(TaxValidationProviderEnum preferredProvider) {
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


  public TaxValidationSchedule isManualReviewOnAutomaticFailure(Boolean isManualReviewOnAutomaticFailure) {
    this.isManualReviewOnAutomaticFailure = isManualReviewOnAutomaticFailure;
    return this;
  }

  /**
   * Whether validations of the schedule go to manual review when they cannot be completed automatically.
   * @return isManualReviewOnAutomaticFailure
   */
  
  @JsonProperty(value = JSON_PROPERTY_IS_MANUAL_REVIEW_ON_AUTOMATIC_FAILURE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getIsManualReviewOnAutomaticFailure() {
    return isManualReviewOnAutomaticFailure;
  }


  @JsonProperty(value = JSON_PROPERTY_IS_MANUAL_REVIEW_ON_AUTOMATIC_FAILURE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setIsManualReviewOnAutomaticFailure(Boolean isManualReviewOnAutomaticFailure) {
    this.isManualReviewOnAutomaticFailure = isManualReviewOnAutomaticFailure;
  }


  public TaxValidationSchedule isEnabled(Boolean isEnabled) {
    this.isEnabled = isEnabled;
    return this;
  }

  /**
   * Whether the schedule runs.
   * @return isEnabled
   */
  
  @JsonProperty(value = JSON_PROPERTY_IS_ENABLED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getIsEnabled() {
    return isEnabled;
  }


  @JsonProperty(value = JSON_PROPERTY_IS_ENABLED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setIsEnabled(Boolean isEnabled) {
    this.isEnabled = isEnabled;
  }


  public TaxValidationSchedule nextRunAt(String nextRunAt) {
    this.nextRunAt = nextRunAt;
    return this;
  }

  /**
   * When the schedule runs next.
   * @return nextRunAt
   */
  
  @JsonProperty(value = JSON_PROPERTY_NEXT_RUN_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getNextRunAt() {
    return nextRunAt;
  }


  @JsonProperty(value = JSON_PROPERTY_NEXT_RUN_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setNextRunAt(String nextRunAt) {
    this.nextRunAt = nextRunAt;
  }


  public TaxValidationSchedule lastRunAt(String lastRunAt) {
    this.lastRunAt = lastRunAt;
    return this;
  }

  /**
   * When the schedule ran last.
   * @return lastRunAt
   */
  
  @JsonProperty(value = JSON_PROPERTY_LAST_RUN_AT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getLastRunAt() {
    return lastRunAt;
  }


  @JsonProperty(value = JSON_PROPERTY_LAST_RUN_AT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLastRunAt(String lastRunAt) {
    this.lastRunAt = lastRunAt;
  }


  public TaxValidationSchedule latestValidationResultId(UUID latestValidationResultId) {
    this.latestValidationResultId = latestValidationResultId;
    return this;
  }

  /**
   * Id of the result of the last run.
   * @return latestValidationResultId
   */
  
  @JsonProperty(value = JSON_PROPERTY_LATEST_VALIDATION_RESULT_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UUID getLatestValidationResultId() {
    return latestValidationResultId;
  }


  @JsonProperty(value = JSON_PROPERTY_LATEST_VALIDATION_RESULT_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLatestValidationResultId(UUID latestValidationResultId) {
    this.latestValidationResultId = latestValidationResultId;
  }


  /**
   * Return true if this TaxValidationSchedule object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TaxValidationSchedule taxValidationSchedule = (TaxValidationSchedule) o;
    return Objects.equals(this.scheduleId, taxValidationSchedule.scheduleId) &&
        Objects.equals(this.taxIdentifierId, taxValidationSchedule.taxIdentifierId) &&
        Objects.equals(this.countryCode, taxValidationSchedule.countryCode) &&
        Objects.equals(this.normalizedValue, taxValidationSchedule.normalizedValue) &&
        Objects.equals(this.frequency, taxValidationSchedule.frequency) &&
        Objects.equals(this.mode, taxValidationSchedule.mode) &&
        Objects.equals(this.preferredProvider, taxValidationSchedule.preferredProvider) &&
        Objects.equals(this.isManualReviewOnAutomaticFailure, taxValidationSchedule.isManualReviewOnAutomaticFailure) &&
        Objects.equals(this.isEnabled, taxValidationSchedule.isEnabled) &&
        Objects.equals(this.nextRunAt, taxValidationSchedule.nextRunAt) &&
        Objects.equals(this.lastRunAt, taxValidationSchedule.lastRunAt) &&
        Objects.equals(this.latestValidationResultId, taxValidationSchedule.latestValidationResultId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(scheduleId, taxIdentifierId, countryCode, normalizedValue, frequency, mode, preferredProvider, isManualReviewOnAutomaticFailure, isEnabled, nextRunAt, lastRunAt, latestValidationResultId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TaxValidationSchedule {\n");
    sb.append("    scheduleId: ").append(toIndentedString(scheduleId)).append("\n");
    sb.append("    taxIdentifierId: ").append(toIndentedString(taxIdentifierId)).append("\n");
    sb.append("    countryCode: ").append(toIndentedString(countryCode)).append("\n");
    sb.append("    normalizedValue: ").append(toIndentedString(normalizedValue)).append("\n");
    sb.append("    frequency: ").append(toIndentedString(frequency)).append("\n");
    sb.append("    mode: ").append(toIndentedString(mode)).append("\n");
    sb.append("    preferredProvider: ").append(toIndentedString(preferredProvider)).append("\n");
    sb.append("    isManualReviewOnAutomaticFailure: ").append(toIndentedString(isManualReviewOnAutomaticFailure)).append("\n");
    sb.append("    isEnabled: ").append(toIndentedString(isEnabled)).append("\n");
    sb.append("    nextRunAt: ").append(toIndentedString(nextRunAt)).append("\n");
    sb.append("    lastRunAt: ").append(toIndentedString(lastRunAt)).append("\n");
    sb.append("    latestValidationResultId: ").append(toIndentedString(latestValidationResultId)).append("\n");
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

    // add `scheduleId` to the URL query string
    if (getScheduleId() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sscheduleId%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getScheduleId()))));
    }

    // add `taxIdentifierId` to the URL query string
    if (getTaxIdentifierId() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%staxIdentifierId%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getTaxIdentifierId()))));
    }

    // add `countryCode` to the URL query string
    if (getCountryCode() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%scountryCode%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getCountryCode()))));
    }

    // add `normalizedValue` to the URL query string
    if (getNormalizedValue() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%snormalizedValue%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getNormalizedValue()))));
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

    // add `nextRunAt` to the URL query string
    if (getNextRunAt() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%snextRunAt%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getNextRunAt()))));
    }

    // add `lastRunAt` to the URL query string
    if (getLastRunAt() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%slastRunAt%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getLastRunAt()))));
    }

    // add `latestValidationResultId` to the URL query string
    if (getLatestValidationResultId() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%slatestValidationResultId%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getLatestValidationResultId()))));
    }

    return joiner.toString();
  }
}

