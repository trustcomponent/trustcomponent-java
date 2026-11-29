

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
import com.trustcomponent.sdk.model.TaxValidationProviderStatusEnum;
import com.trustcomponent.sdk.model.TaxValidationValidationInput;
import com.trustcomponent.sdk.model.TaxValidationValidationMatch;
import com.trustcomponent.sdk.model.TaxValidationValidationOutcomeEnum;
import com.trustcomponent.sdk.model.TaxValidationValidationRequestStatusEnum;
import com.trustcomponent.sdk.model.TaxValidationValidationResponseData;
import java.util.Arrays;
import java.util.UUID;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * TaxValidationValidation
 */
@JsonPropertyOrder({
  TaxValidationValidation.JSON_PROPERTY_VALIDATION_REQUEST_ID,
  TaxValidationValidation.JSON_PROPERTY_VALIDATION_RESULT_ID,
  TaxValidationValidation.JSON_PROPERTY_TAX_IDENTIFIER_ID,
  TaxValidationValidation.JSON_PROPERTY_STATUS,
  TaxValidationValidation.JSON_PROPERTY_INPUT,
  TaxValidationValidation.JSON_PROPERTY_OUTCOME,
  TaxValidationValidation.JSON_PROPERTY_PROVIDER,
  TaxValidationValidation.JSON_PROPERTY_PROVIDER_STATUS,
  TaxValidationValidation.JSON_PROPERTY_MATCH,
  TaxValidationValidation.JSON_PROPERTY_RESPONSE_DATA,
  TaxValidationValidation.JSON_PROPERTY_CHECKED_AT,
  TaxValidationValidation.JSON_PROPERTY_FAILURE_REASON,
  TaxValidationValidation.JSON_PROPERTY_NEXT_RETRY_AT,
  TaxValidationValidation.JSON_PROPERTY_IDEMPOTENCY_KEY,
  TaxValidationValidation.JSON_PROPERTY_CORRELATION_ID
})

public class TaxValidationValidation {
  public static final String JSON_PROPERTY_VALIDATION_REQUEST_ID = "validationRequestId";
  
  private UUID validationRequestId;

  public static final String JSON_PROPERTY_VALIDATION_RESULT_ID = "validationResultId";
  
  private UUID validationResultId;

  public static final String JSON_PROPERTY_TAX_IDENTIFIER_ID = "taxIdentifierId";
  
  private UUID taxIdentifierId;

  public static final String JSON_PROPERTY_STATUS = "status";
  
  private TaxValidationValidationRequestStatusEnum status;

  public static final String JSON_PROPERTY_INPUT = "input";
  
  private TaxValidationValidationInput input;

  public static final String JSON_PROPERTY_OUTCOME = "outcome";
  
  private TaxValidationValidationOutcomeEnum outcome;

  public static final String JSON_PROPERTY_PROVIDER = "provider";
  
  private TaxValidationProviderEnum provider;

  public static final String JSON_PROPERTY_PROVIDER_STATUS = "providerStatus";
  
  private TaxValidationProviderStatusEnum providerStatus;

  public static final String JSON_PROPERTY_MATCH = "match";
  
  private TaxValidationValidationMatch match;

  public static final String JSON_PROPERTY_RESPONSE_DATA = "responseData";
  
  private TaxValidationValidationResponseData responseData;

  public static final String JSON_PROPERTY_CHECKED_AT = "checkedAt";
  
  private String checkedAt;

  public static final String JSON_PROPERTY_FAILURE_REASON = "failureReason";
  
  private String failureReason;

  public static final String JSON_PROPERTY_NEXT_RETRY_AT = "nextRetryAt";
  
  private String nextRetryAt;

  public static final String JSON_PROPERTY_IDEMPOTENCY_KEY = "idempotencyKey";
  
  private String idempotencyKey;

  public static final String JSON_PROPERTY_CORRELATION_ID = "correlationId";
  
  private String correlationId;

  public TaxValidationValidation() { 
  }

  public TaxValidationValidation validationRequestId(UUID validationRequestId) {
    this.validationRequestId = validationRequestId;
    return this;
  }

  /**
   * Id of the validation request.
   * @return validationRequestId
   */
  
  @JsonProperty(value = JSON_PROPERTY_VALIDATION_REQUEST_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getValidationRequestId() {
    return validationRequestId;
  }


  @JsonProperty(value = JSON_PROPERTY_VALIDATION_REQUEST_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setValidationRequestId(UUID validationRequestId) {
    this.validationRequestId = validationRequestId;
  }


  public TaxValidationValidation validationResultId(UUID validationResultId) {
    this.validationResultId = validationResultId;
    return this;
  }

  /**
   * Id of the result, once the check is finished.
   * @return validationResultId
   */
  
  @JsonProperty(value = JSON_PROPERTY_VALIDATION_RESULT_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UUID getValidationResultId() {
    return validationResultId;
  }


  @JsonProperty(value = JSON_PROPERTY_VALIDATION_RESULT_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setValidationResultId(UUID validationResultId) {
    this.validationResultId = validationResultId;
  }


  public TaxValidationValidation taxIdentifierId(UUID taxIdentifierId) {
    this.taxIdentifierId = taxIdentifierId;
    return this;
  }

  /**
   * The stored TaxIdentifier this validation resolved to.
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


  public TaxValidationValidation status(TaxValidationValidationRequestStatusEnum status) {
    this.status = status;
    return this;
  }

  /**
   * Get status
   * @return status
   */
  
  @JsonProperty(value = JSON_PROPERTY_STATUS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public TaxValidationValidationRequestStatusEnum getStatus() {
    return status;
  }


  @JsonProperty(value = JSON_PROPERTY_STATUS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setStatus(TaxValidationValidationRequestStatusEnum status) {
    this.status = status;
  }


  public TaxValidationValidation input(TaxValidationValidationInput input) {
    this.input = input;
    return this;
  }

  /**
   * Get input
   * @return input
   */
  
  @JsonProperty(value = JSON_PROPERTY_INPUT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public TaxValidationValidationInput getInput() {
    return input;
  }


  @JsonProperty(value = JSON_PROPERTY_INPUT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setInput(TaxValidationValidationInput input) {
    this.input = input;
  }


  public TaxValidationValidation outcome(TaxValidationValidationOutcomeEnum outcome) {
    this.outcome = outcome;
    return this;
  }

  /**
   * Get outcome
   * @return outcome
   */
  
  @JsonProperty(value = JSON_PROPERTY_OUTCOME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public TaxValidationValidationOutcomeEnum getOutcome() {
    return outcome;
  }


  @JsonProperty(value = JSON_PROPERTY_OUTCOME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setOutcome(TaxValidationValidationOutcomeEnum outcome) {
    this.outcome = outcome;
  }


  public TaxValidationValidation provider(TaxValidationProviderEnum provider) {
    this.provider = provider;
    return this;
  }

  /**
   * Get provider
   * @return provider
   */
  
  @JsonProperty(value = JSON_PROPERTY_PROVIDER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public TaxValidationProviderEnum getProvider() {
    return provider;
  }


  @JsonProperty(value = JSON_PROPERTY_PROVIDER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setProvider(TaxValidationProviderEnum provider) {
    this.provider = provider;
  }


  public TaxValidationValidation providerStatus(TaxValidationProviderStatusEnum providerStatus) {
    this.providerStatus = providerStatus;
    return this;
  }

  /**
   * Get providerStatus
   * @return providerStatus
   */
  
  @JsonProperty(value = JSON_PROPERTY_PROVIDER_STATUS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public TaxValidationProviderStatusEnum getProviderStatus() {
    return providerStatus;
  }


  @JsonProperty(value = JSON_PROPERTY_PROVIDER_STATUS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setProviderStatus(TaxValidationProviderStatusEnum providerStatus) {
    this.providerStatus = providerStatus;
  }


  public TaxValidationValidation match(TaxValidationValidationMatch match) {
    this.match = match;
    return this;
  }

  /**
   * Get match
   * @return match
   */
  
  @JsonProperty(value = JSON_PROPERTY_MATCH, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public TaxValidationValidationMatch getMatch() {
    return match;
  }


  @JsonProperty(value = JSON_PROPERTY_MATCH, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setMatch(TaxValidationValidationMatch match) {
    this.match = match;
  }


  public TaxValidationValidation responseData(TaxValidationValidationResponseData responseData) {
    this.responseData = responseData;
    return this;
  }

  /**
   * Get responseData
   * @return responseData
   */
  
  @JsonProperty(value = JSON_PROPERTY_RESPONSE_DATA, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public TaxValidationValidationResponseData getResponseData() {
    return responseData;
  }


  @JsonProperty(value = JSON_PROPERTY_RESPONSE_DATA, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setResponseData(TaxValidationValidationResponseData responseData) {
    this.responseData = responseData;
  }


  public TaxValidationValidation checkedAt(String checkedAt) {
    this.checkedAt = checkedAt;
    return this;
  }

  /**
   * When the registry answered.
   * @return checkedAt
   */
  
  @JsonProperty(value = JSON_PROPERTY_CHECKED_AT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getCheckedAt() {
    return checkedAt;
  }


  @JsonProperty(value = JSON_PROPERTY_CHECKED_AT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setCheckedAt(String checkedAt) {
    this.checkedAt = checkedAt;
  }


  public TaxValidationValidation failureReason(String failureReason) {
    this.failureReason = failureReason;
    return this;
  }

  /**
   * Why the last automatic attempt failed (e.g. the source was unavailable). Present while the validation is retrying or awaiting manual review.
   * @return failureReason
   */
  
  @JsonProperty(value = JSON_PROPERTY_FAILURE_REASON, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getFailureReason() {
    return failureReason;
  }


  @JsonProperty(value = JSON_PROPERTY_FAILURE_REASON, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setFailureReason(String failureReason) {
    this.failureReason = failureReason;
  }


  public TaxValidationValidation nextRetryAt(String nextRetryAt) {
    this.nextRetryAt = nextRetryAt;
    return this;
  }

  /**
   * When the next automatic attempt is scheduled, while the validation is retrying.
   * @return nextRetryAt
   */
  
  @JsonProperty(value = JSON_PROPERTY_NEXT_RETRY_AT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getNextRetryAt() {
    return nextRetryAt;
  }


  @JsonProperty(value = JSON_PROPERTY_NEXT_RETRY_AT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setNextRetryAt(String nextRetryAt) {
    this.nextRetryAt = nextRetryAt;
  }


  public TaxValidationValidation idempotencyKey(String idempotencyKey) {
    this.idempotencyKey = idempotencyKey;
    return this;
  }

  /**
   * The idempotencyKey of the request; only createValidationV1 and createValidationBatchV1 take one, newer versions use the Idempotency-Key header.
   * @return idempotencyKey
   */
  
  @JsonProperty(value = JSON_PROPERTY_IDEMPOTENCY_KEY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getIdempotencyKey() {
    return idempotencyKey;
  }


  @JsonProperty(value = JSON_PROPERTY_IDEMPOTENCY_KEY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setIdempotencyKey(String idempotencyKey) {
    this.idempotencyKey = idempotencyKey;
  }


  public TaxValidationValidation correlationId(String correlationId) {
    this.correlationId = correlationId;
    return this;
  }

  /**
   * The correlationId of the request.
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


  /**
   * Return true if this TaxValidationValidation object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TaxValidationValidation taxValidationValidation = (TaxValidationValidation) o;
    return Objects.equals(this.validationRequestId, taxValidationValidation.validationRequestId) &&
        Objects.equals(this.validationResultId, taxValidationValidation.validationResultId) &&
        Objects.equals(this.taxIdentifierId, taxValidationValidation.taxIdentifierId) &&
        Objects.equals(this.status, taxValidationValidation.status) &&
        Objects.equals(this.input, taxValidationValidation.input) &&
        Objects.equals(this.outcome, taxValidationValidation.outcome) &&
        Objects.equals(this.provider, taxValidationValidation.provider) &&
        Objects.equals(this.providerStatus, taxValidationValidation.providerStatus) &&
        Objects.equals(this.match, taxValidationValidation.match) &&
        Objects.equals(this.responseData, taxValidationValidation.responseData) &&
        Objects.equals(this.checkedAt, taxValidationValidation.checkedAt) &&
        Objects.equals(this.failureReason, taxValidationValidation.failureReason) &&
        Objects.equals(this.nextRetryAt, taxValidationValidation.nextRetryAt) &&
        Objects.equals(this.idempotencyKey, taxValidationValidation.idempotencyKey) &&
        Objects.equals(this.correlationId, taxValidationValidation.correlationId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(validationRequestId, validationResultId, taxIdentifierId, status, input, outcome, provider, providerStatus, match, responseData, checkedAt, failureReason, nextRetryAt, idempotencyKey, correlationId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TaxValidationValidation {\n");
    sb.append("    validationRequestId: ").append(toIndentedString(validationRequestId)).append("\n");
    sb.append("    validationResultId: ").append(toIndentedString(validationResultId)).append("\n");
    sb.append("    taxIdentifierId: ").append(toIndentedString(taxIdentifierId)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    input: ").append(toIndentedString(input)).append("\n");
    sb.append("    outcome: ").append(toIndentedString(outcome)).append("\n");
    sb.append("    provider: ").append(toIndentedString(provider)).append("\n");
    sb.append("    providerStatus: ").append(toIndentedString(providerStatus)).append("\n");
    sb.append("    match: ").append(toIndentedString(match)).append("\n");
    sb.append("    responseData: ").append(toIndentedString(responseData)).append("\n");
    sb.append("    checkedAt: ").append(toIndentedString(checkedAt)).append("\n");
    sb.append("    failureReason: ").append(toIndentedString(failureReason)).append("\n");
    sb.append("    nextRetryAt: ").append(toIndentedString(nextRetryAt)).append("\n");
    sb.append("    idempotencyKey: ").append(toIndentedString(idempotencyKey)).append("\n");
    sb.append("    correlationId: ").append(toIndentedString(correlationId)).append("\n");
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

    // add `validationRequestId` to the URL query string
    if (getValidationRequestId() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%svalidationRequestId%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getValidationRequestId()))));
    }

    // add `validationResultId` to the URL query string
    if (getValidationResultId() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%svalidationResultId%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getValidationResultId()))));
    }

    // add `taxIdentifierId` to the URL query string
    if (getTaxIdentifierId() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%staxIdentifierId%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getTaxIdentifierId()))));
    }

    // add `status` to the URL query string
    if (getStatus() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sstatus%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getStatus()))));
    }

    // add `input` to the URL query string
    if (getInput() != null) {
      joiner.add(getInput().toUrlQueryString(prefix + "input" + suffix));
    }

    // add `outcome` to the URL query string
    if (getOutcome() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%soutcome%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getOutcome()))));
    }

    // add `provider` to the URL query string
    if (getProvider() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sprovider%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getProvider()))));
    }

    // add `providerStatus` to the URL query string
    if (getProviderStatus() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sproviderStatus%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getProviderStatus()))));
    }

    // add `match` to the URL query string
    if (getMatch() != null) {
      joiner.add(getMatch().toUrlQueryString(prefix + "match" + suffix));
    }

    // add `responseData` to the URL query string
    if (getResponseData() != null) {
      joiner.add(getResponseData().toUrlQueryString(prefix + "responseData" + suffix));
    }

    // add `checkedAt` to the URL query string
    if (getCheckedAt() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%scheckedAt%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getCheckedAt()))));
    }

    // add `failureReason` to the URL query string
    if (getFailureReason() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sfailureReason%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getFailureReason()))));
    }

    // add `nextRetryAt` to the URL query string
    if (getNextRetryAt() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%snextRetryAt%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getNextRetryAt()))));
    }

    // add `idempotencyKey` to the URL query string
    if (getIdempotencyKey() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sidempotencyKey%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getIdempotencyKey()))));
    }

    // add `correlationId` to the URL query string
    if (getCorrelationId() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%scorrelationId%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getCorrelationId()))));
    }

    return joiner.toString();
  }
}

