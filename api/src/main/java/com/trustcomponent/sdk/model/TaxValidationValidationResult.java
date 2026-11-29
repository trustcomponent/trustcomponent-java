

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
import com.trustcomponent.sdk.model.TaxValidationValidationResponseData;
import com.trustcomponent.sdk.model.TaxValidationVerificationMethodEnum;
import java.util.Arrays;
import java.util.UUID;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * TaxValidationValidationResult
 */
@JsonPropertyOrder({
  TaxValidationValidationResult.JSON_PROPERTY_VALIDATION_RESULT_ID,
  TaxValidationValidationResult.JSON_PROPERTY_TAX_IDENTIFIER_ID,
  TaxValidationValidationResult.JSON_PROPERTY_CREATED_AT,
  TaxValidationValidationResult.JSON_PROPERTY_CHECKED_AT,
  TaxValidationValidationResult.JSON_PROPERTY_INPUT,
  TaxValidationValidationResult.JSON_PROPERTY_OUTCOME,
  TaxValidationValidationResult.JSON_PROPERTY_PROVIDER,
  TaxValidationValidationResult.JSON_PROPERTY_PROVIDER_STATUS,
  TaxValidationValidationResult.JSON_PROPERTY_VERIFICATION_METHOD,
  TaxValidationValidationResult.JSON_PROPERTY_MATCH,
  TaxValidationValidationResult.JSON_PROPERTY_RESPONSE_DATA,
  TaxValidationValidationResult.JSON_PROPERTY_COMMENT,
  TaxValidationValidationResult.JSON_PROPERTY_IDEMPOTENCY_KEY,
  TaxValidationValidationResult.JSON_PROPERTY_CORRELATION_ID
})

public class TaxValidationValidationResult {
  public static final String JSON_PROPERTY_VALIDATION_RESULT_ID = "validationResultId";
  
  private UUID validationResultId;

  public static final String JSON_PROPERTY_TAX_IDENTIFIER_ID = "taxIdentifierId";
  
  private UUID taxIdentifierId;

  public static final String JSON_PROPERTY_CREATED_AT = "createdAt";
  
  private String createdAt;

  public static final String JSON_PROPERTY_CHECKED_AT = "checkedAt";
  
  private String checkedAt;

  public static final String JSON_PROPERTY_INPUT = "input";
  
  private TaxValidationValidationInput input;

  public static final String JSON_PROPERTY_OUTCOME = "outcome";
  
  private TaxValidationValidationOutcomeEnum outcome;

  public static final String JSON_PROPERTY_PROVIDER = "provider";
  
  private TaxValidationProviderEnum provider;

  public static final String JSON_PROPERTY_PROVIDER_STATUS = "providerStatus";
  
  private TaxValidationProviderStatusEnum providerStatus;

  public static final String JSON_PROPERTY_VERIFICATION_METHOD = "verificationMethod";
  
  private TaxValidationVerificationMethodEnum verificationMethod;

  public static final String JSON_PROPERTY_MATCH = "match";
  
  private TaxValidationValidationMatch match;

  public static final String JSON_PROPERTY_RESPONSE_DATA = "responseData";
  
  private TaxValidationValidationResponseData responseData;

  public static final String JSON_PROPERTY_COMMENT = "comment";
  
  private String comment;

  public static final String JSON_PROPERTY_IDEMPOTENCY_KEY = "idempotencyKey";
  
  private String idempotencyKey;

  public static final String JSON_PROPERTY_CORRELATION_ID = "correlationId";
  
  private String correlationId;

  public TaxValidationValidationResult() { 
  }

  public TaxValidationValidationResult validationResultId(UUID validationResultId) {
    this.validationResultId = validationResultId;
    return this;
  }

  /**
   * Id of the result.
   * @return validationResultId
   */
  
  @JsonProperty(value = JSON_PROPERTY_VALIDATION_RESULT_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getValidationResultId() {
    return validationResultId;
  }


  @JsonProperty(value = JSON_PROPERTY_VALIDATION_RESULT_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setValidationResultId(UUID validationResultId) {
    this.validationResultId = validationResultId;
  }


  public TaxValidationValidationResult taxIdentifierId(UUID taxIdentifierId) {
    this.taxIdentifierId = taxIdentifierId;
    return this;
  }

  /**
   * Id of the stored tax identifier.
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


  public TaxValidationValidationResult createdAt(String createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * When the result was stored.
   * @return createdAt
   */
  
  @JsonProperty(value = JSON_PROPERTY_CREATED_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getCreatedAt() {
    return createdAt;
  }


  @JsonProperty(value = JSON_PROPERTY_CREATED_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setCreatedAt(String createdAt) {
    this.createdAt = createdAt;
  }


  public TaxValidationValidationResult checkedAt(String checkedAt) {
    this.checkedAt = checkedAt;
    return this;
  }

  /**
   * When the registry answered, or the reviewer decided.
   * @return checkedAt
   */
  
  @JsonProperty(value = JSON_PROPERTY_CHECKED_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getCheckedAt() {
    return checkedAt;
  }


  @JsonProperty(value = JSON_PROPERTY_CHECKED_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setCheckedAt(String checkedAt) {
    this.checkedAt = checkedAt;
  }


  public TaxValidationValidationResult input(TaxValidationValidationInput input) {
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


  public TaxValidationValidationResult outcome(TaxValidationValidationOutcomeEnum outcome) {
    this.outcome = outcome;
    return this;
  }

  /**
   * Get outcome
   * @return outcome
   */
  
  @JsonProperty(value = JSON_PROPERTY_OUTCOME, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public TaxValidationValidationOutcomeEnum getOutcome() {
    return outcome;
  }


  @JsonProperty(value = JSON_PROPERTY_OUTCOME, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setOutcome(TaxValidationValidationOutcomeEnum outcome) {
    this.outcome = outcome;
  }


  public TaxValidationValidationResult provider(TaxValidationProviderEnum provider) {
    this.provider = provider;
    return this;
  }

  /**
   * Get provider
   * @return provider
   */
  
  @JsonProperty(value = JSON_PROPERTY_PROVIDER, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public TaxValidationProviderEnum getProvider() {
    return provider;
  }


  @JsonProperty(value = JSON_PROPERTY_PROVIDER, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setProvider(TaxValidationProviderEnum provider) {
    this.provider = provider;
  }


  public TaxValidationValidationResult providerStatus(TaxValidationProviderStatusEnum providerStatus) {
    this.providerStatus = providerStatus;
    return this;
  }

  /**
   * Get providerStatus
   * @return providerStatus
   */
  
  @JsonProperty(value = JSON_PROPERTY_PROVIDER_STATUS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public TaxValidationProviderStatusEnum getProviderStatus() {
    return providerStatus;
  }


  @JsonProperty(value = JSON_PROPERTY_PROVIDER_STATUS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setProviderStatus(TaxValidationProviderStatusEnum providerStatus) {
    this.providerStatus = providerStatus;
  }


  public TaxValidationValidationResult verificationMethod(TaxValidationVerificationMethodEnum verificationMethod) {
    this.verificationMethod = verificationMethod;
    return this;
  }

  /**
   * Get verificationMethod
   * @return verificationMethod
   */
  
  @JsonProperty(value = JSON_PROPERTY_VERIFICATION_METHOD, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public TaxValidationVerificationMethodEnum getVerificationMethod() {
    return verificationMethod;
  }


  @JsonProperty(value = JSON_PROPERTY_VERIFICATION_METHOD, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setVerificationMethod(TaxValidationVerificationMethodEnum verificationMethod) {
    this.verificationMethod = verificationMethod;
  }


  public TaxValidationValidationResult match(TaxValidationValidationMatch match) {
    this.match = match;
    return this;
  }

  /**
   * Get match
   * @return match
   */
  
  @JsonProperty(value = JSON_PROPERTY_MATCH, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public TaxValidationValidationMatch getMatch() {
    return match;
  }


  @JsonProperty(value = JSON_PROPERTY_MATCH, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setMatch(TaxValidationValidationMatch match) {
    this.match = match;
  }


  public TaxValidationValidationResult responseData(TaxValidationValidationResponseData responseData) {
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


  public TaxValidationValidationResult comment(String comment) {
    this.comment = comment;
    return this;
  }

  /**
   * Comment of the reviewer of a manual review.
   * @return comment
   */
  
  @JsonProperty(value = JSON_PROPERTY_COMMENT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getComment() {
    return comment;
  }


  @JsonProperty(value = JSON_PROPERTY_COMMENT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setComment(String comment) {
    this.comment = comment;
  }


  public TaxValidationValidationResult idempotencyKey(String idempotencyKey) {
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


  public TaxValidationValidationResult correlationId(String correlationId) {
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
   * Return true if this TaxValidationValidationResult object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TaxValidationValidationResult taxValidationValidationResult = (TaxValidationValidationResult) o;
    return Objects.equals(this.validationResultId, taxValidationValidationResult.validationResultId) &&
        Objects.equals(this.taxIdentifierId, taxValidationValidationResult.taxIdentifierId) &&
        Objects.equals(this.createdAt, taxValidationValidationResult.createdAt) &&
        Objects.equals(this.checkedAt, taxValidationValidationResult.checkedAt) &&
        Objects.equals(this.input, taxValidationValidationResult.input) &&
        Objects.equals(this.outcome, taxValidationValidationResult.outcome) &&
        Objects.equals(this.provider, taxValidationValidationResult.provider) &&
        Objects.equals(this.providerStatus, taxValidationValidationResult.providerStatus) &&
        Objects.equals(this.verificationMethod, taxValidationValidationResult.verificationMethod) &&
        Objects.equals(this.match, taxValidationValidationResult.match) &&
        Objects.equals(this.responseData, taxValidationValidationResult.responseData) &&
        Objects.equals(this.comment, taxValidationValidationResult.comment) &&
        Objects.equals(this.idempotencyKey, taxValidationValidationResult.idempotencyKey) &&
        Objects.equals(this.correlationId, taxValidationValidationResult.correlationId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(validationResultId, taxIdentifierId, createdAt, checkedAt, input, outcome, provider, providerStatus, verificationMethod, match, responseData, comment, idempotencyKey, correlationId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TaxValidationValidationResult {\n");
    sb.append("    validationResultId: ").append(toIndentedString(validationResultId)).append("\n");
    sb.append("    taxIdentifierId: ").append(toIndentedString(taxIdentifierId)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    checkedAt: ").append(toIndentedString(checkedAt)).append("\n");
    sb.append("    input: ").append(toIndentedString(input)).append("\n");
    sb.append("    outcome: ").append(toIndentedString(outcome)).append("\n");
    sb.append("    provider: ").append(toIndentedString(provider)).append("\n");
    sb.append("    providerStatus: ").append(toIndentedString(providerStatus)).append("\n");
    sb.append("    verificationMethod: ").append(toIndentedString(verificationMethod)).append("\n");
    sb.append("    match: ").append(toIndentedString(match)).append("\n");
    sb.append("    responseData: ").append(toIndentedString(responseData)).append("\n");
    sb.append("    comment: ").append(toIndentedString(comment)).append("\n");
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

    // add `validationResultId` to the URL query string
    if (getValidationResultId() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%svalidationResultId%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getValidationResultId()))));
    }

    // add `taxIdentifierId` to the URL query string
    if (getTaxIdentifierId() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%staxIdentifierId%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getTaxIdentifierId()))));
    }

    // add `createdAt` to the URL query string
    if (getCreatedAt() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%screatedAt%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getCreatedAt()))));
    }

    // add `checkedAt` to the URL query string
    if (getCheckedAt() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%scheckedAt%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getCheckedAt()))));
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

    // add `verificationMethod` to the URL query string
    if (getVerificationMethod() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sverificationMethod%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getVerificationMethod()))));
    }

    // add `match` to the URL query string
    if (getMatch() != null) {
      joiner.add(getMatch().toUrlQueryString(prefix + "match" + suffix));
    }

    // add `responseData` to the URL query string
    if (getResponseData() != null) {
      joiner.add(getResponseData().toUrlQueryString(prefix + "responseData" + suffix));
    }

    // add `comment` to the URL query string
    if (getComment() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%scomment%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getComment()))));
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

