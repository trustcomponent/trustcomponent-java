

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
import java.util.Arrays;
import java.util.UUID;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * CaptchaVerificationResult
 */
@JsonPropertyOrder({
  CaptchaVerificationResult.JSON_PROPERTY_CAPTCHA_ID,
  CaptchaVerificationResult.JSON_PROPERTY_VERIFICATION_ID,
  CaptchaVerificationResult.JSON_PROPERTY_IS_VERIFICATION_PASSED,
  CaptchaVerificationResult.JSON_PROPERTY_SCORE,
  CaptchaVerificationResult.JSON_PROPERTY_DECISION_TYPE,
  CaptchaVerificationResult.JSON_PROPERTY_DECISION_ACTION,
  CaptchaVerificationResult.JSON_PROPERTY_IS_GATEWAY_FAILOVER_ACTIVE,
  CaptchaVerificationResult.JSON_PROPERTY_IS_RISK_SCORING_ENABLED,
  CaptchaVerificationResult.JSON_PROPERTY_IS_MINIMAL_DATA_MODE_ENABLED,
  CaptchaVerificationResult.JSON_PROPERTY_ORIGIN,
  CaptchaVerificationResult.JSON_PROPERTY_IP_ADDRESS,
  CaptchaVerificationResult.JSON_PROPERTY_COUNTRY_CODE,
  CaptchaVerificationResult.JSON_PROPERTY_DEVICE_FAMILY,
  CaptchaVerificationResult.JSON_PROPERTY_OPERATING_SYSTEM,
  CaptchaVerificationResult.JSON_PROPERTY_BROWSER,
  CaptchaVerificationResult.JSON_PROPERTY_VERIFICATION_STARTED_AT,
  CaptchaVerificationResult.JSON_PROPERTY_VERIFICATION_FINISHED_AT,
  CaptchaVerificationResult.JSON_PROPERTY_RESULT_EXPIRES_AT,
  CaptchaVerificationResult.JSON_PROPERTY_RESULT_FIRST_FETCHED_AT,
  CaptchaVerificationResult.JSON_PROPERTY_RESULT_LAST_FETCHED_AT
})

public class CaptchaVerificationResult {
  public static final String JSON_PROPERTY_CAPTCHA_ID = "captchaId";
  
  private UUID captchaId;

  public static final String JSON_PROPERTY_VERIFICATION_ID = "verificationId";
  
  private UUID verificationId;

  public static final String JSON_PROPERTY_IS_VERIFICATION_PASSED = "isVerificationPassed";
  
  private Boolean isVerificationPassed;

  public static final String JSON_PROPERTY_SCORE = "score";
  
  private Double score;

  public static final String JSON_PROPERTY_DECISION_TYPE = "decisionType";
  
  private String decisionType;

  public static final String JSON_PROPERTY_DECISION_ACTION = "decisionAction";
  
  private String decisionAction;

  public static final String JSON_PROPERTY_IS_GATEWAY_FAILOVER_ACTIVE = "isGatewayFailoverActive";
  
  private Boolean isGatewayFailoverActive;

  public static final String JSON_PROPERTY_IS_RISK_SCORING_ENABLED = "isRiskScoringEnabled";
  
  private Boolean isRiskScoringEnabled;

  public static final String JSON_PROPERTY_IS_MINIMAL_DATA_MODE_ENABLED = "isMinimalDataModeEnabled";
  
  private Boolean isMinimalDataModeEnabled;

  public static final String JSON_PROPERTY_ORIGIN = "origin";
  
  private String origin;

  public static final String JSON_PROPERTY_IP_ADDRESS = "ipAddress";
  
  private String ipAddress;

  public static final String JSON_PROPERTY_COUNTRY_CODE = "countryCode";
  
  private String countryCode;

  public static final String JSON_PROPERTY_DEVICE_FAMILY = "deviceFamily";
  
  private String deviceFamily;

  public static final String JSON_PROPERTY_OPERATING_SYSTEM = "operatingSystem";
  
  private String operatingSystem;

  public static final String JSON_PROPERTY_BROWSER = "browser";
  
  private String browser;

  public static final String JSON_PROPERTY_VERIFICATION_STARTED_AT = "verificationStartedAt";
  
  private String verificationStartedAt;

  public static final String JSON_PROPERTY_VERIFICATION_FINISHED_AT = "verificationFinishedAt";
  
  private String verificationFinishedAt;

  public static final String JSON_PROPERTY_RESULT_EXPIRES_AT = "resultExpiresAt";
  
  private String resultExpiresAt;

  public static final String JSON_PROPERTY_RESULT_FIRST_FETCHED_AT = "resultFirstFetchedAt";
  
  private String resultFirstFetchedAt;

  public static final String JSON_PROPERTY_RESULT_LAST_FETCHED_AT = "resultLastFetchedAt";
  
  private String resultLastFetchedAt;

  public CaptchaVerificationResult() { 
  }

  public CaptchaVerificationResult captchaId(UUID captchaId) {
    this.captchaId = captchaId;
    return this;
  }

  /**
   * Id of the captcha (in the dashboard) the verification ran on.
   * @return captchaId
   */
  
  @JsonProperty(value = JSON_PROPERTY_CAPTCHA_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getCaptchaId() {
    return captchaId;
  }


  @JsonProperty(value = JSON_PROPERTY_CAPTCHA_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setCaptchaId(UUID captchaId) {
    this.captchaId = captchaId;
  }


  public CaptchaVerificationResult verificationId(UUID verificationId) {
    this.verificationId = verificationId;
    return this;
  }

  /**
   * Id of the verification, the one from the token.
   * @return verificationId
   */
  
  @JsonProperty(value = JSON_PROPERTY_VERIFICATION_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getVerificationId() {
    return verificationId;
  }


  @JsonProperty(value = JSON_PROPERTY_VERIFICATION_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setVerificationId(UUID verificationId) {
    this.verificationId = verificationId;
  }


  public CaptchaVerificationResult isVerificationPassed(Boolean isVerificationPassed) {
    this.isVerificationPassed = isVerificationPassed;
    return this;
  }

  /**
   * Whether the visitor passed the CAPTCHA. The field most integrations act on.
   * @return isVerificationPassed
   */
  
  @JsonProperty(value = JSON_PROPERTY_IS_VERIFICATION_PASSED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getIsVerificationPassed() {
    return isVerificationPassed;
  }


  @JsonProperty(value = JSON_PROPERTY_IS_VERIFICATION_PASSED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setIsVerificationPassed(Boolean isVerificationPassed) {
    this.isVerificationPassed = isVerificationPassed;
  }


  public CaptchaVerificationResult score(Double score) {
    this.score = score;
    return this;
  }

  /**
   * Risk that the request is automated, from 0 (probably human) to 1 (probably automated).
   * minimum: 0
   * maximum: 1
   * @return score
   */
  
  @JsonProperty(value = JSON_PROPERTY_SCORE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getScore() {
    return score;
  }


  @JsonProperty(value = JSON_PROPERTY_SCORE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setScore(Double score) {
    this.score = score;
  }


  public CaptchaVerificationResult decisionType(String decisionType) {
    this.decisionType = decisionType;
    return this;
  }

  /**
   * How the verification outcome was determined. Possible values include STANDARD, BYPASS_KEY, CUSTOM_ACCESS_RULE, GLOBAL_IP_ACCESS_RULE, FAILOVER, FAILOVER_TOLERANCE.
   * @return decisionType
   */
  
  @JsonProperty(value = JSON_PROPERTY_DECISION_TYPE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getDecisionType() {
    return decisionType;
  }


  @JsonProperty(value = JSON_PROPERTY_DECISION_TYPE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setDecisionType(String decisionType) {
    this.decisionType = decisionType;
  }


  public CaptchaVerificationResult decisionAction(String decisionAction) {
    this.decisionAction = decisionAction;
    return this;
  }

  /**
   * The recommended action for this verification. Possible values include NO_ACTION, ALLOW, BLOCK, CUSTOM.
   * @return decisionAction
   */
  
  @JsonProperty(value = JSON_PROPERTY_DECISION_ACTION, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getDecisionAction() {
    return decisionAction;
  }


  @JsonProperty(value = JSON_PROPERTY_DECISION_ACTION, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setDecisionAction(String decisionAction) {
    this.decisionAction = decisionAction;
  }


  public CaptchaVerificationResult isGatewayFailoverActive(Boolean isGatewayFailoverActive) {
    this.isGatewayFailoverActive = isGatewayFailoverActive;
    return this;
  }

  /**
   * True when the gateway synthesized this result because the captcha service was unreachable.
   * @return isGatewayFailoverActive
   */
  
  @JsonProperty(value = JSON_PROPERTY_IS_GATEWAY_FAILOVER_ACTIVE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getIsGatewayFailoverActive() {
    return isGatewayFailoverActive;
  }


  @JsonProperty(value = JSON_PROPERTY_IS_GATEWAY_FAILOVER_ACTIVE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setIsGatewayFailoverActive(Boolean isGatewayFailoverActive) {
    this.isGatewayFailoverActive = isGatewayFailoverActive;
  }


  public CaptchaVerificationResult isRiskScoringEnabled(Boolean isRiskScoringEnabled) {
    this.isRiskScoringEnabled = isRiskScoringEnabled;
    return this;
  }

  /**
   * Whether the risk analysis of the captcha was switched on for this verification.
   * @return isRiskScoringEnabled
   */
  
  @JsonProperty(value = JSON_PROPERTY_IS_RISK_SCORING_ENABLED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getIsRiskScoringEnabled() {
    return isRiskScoringEnabled;
  }


  @JsonProperty(value = JSON_PROPERTY_IS_RISK_SCORING_ENABLED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setIsRiskScoringEnabled(Boolean isRiskScoringEnabled) {
    this.isRiskScoringEnabled = isRiskScoringEnabled;
  }


  public CaptchaVerificationResult isMinimalDataModeEnabled(Boolean isMinimalDataModeEnabled) {
    this.isMinimalDataModeEnabled = isMinimalDataModeEnabled;
    return this;
  }

  /**
   * Whether the captcha runs in minimal data mode; then origin, IP address and device fields are empty.
   * @return isMinimalDataModeEnabled
   */
  
  @JsonProperty(value = JSON_PROPERTY_IS_MINIMAL_DATA_MODE_ENABLED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getIsMinimalDataModeEnabled() {
    return isMinimalDataModeEnabled;
  }


  @JsonProperty(value = JSON_PROPERTY_IS_MINIMAL_DATA_MODE_ENABLED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setIsMinimalDataModeEnabled(Boolean isMinimalDataModeEnabled) {
    this.isMinimalDataModeEnabled = isMinimalDataModeEnabled;
  }


  public CaptchaVerificationResult origin(String origin) {
    this.origin = origin;
    return this;
  }

  /**
   * Origin of the page the widget ran on.
   * @return origin
   */
  
  @JsonProperty(value = JSON_PROPERTY_ORIGIN, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getOrigin() {
    return origin;
  }


  @JsonProperty(value = JSON_PROPERTY_ORIGIN, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setOrigin(String origin) {
    this.origin = origin;
  }


  public CaptchaVerificationResult ipAddress(String ipAddress) {
    this.ipAddress = ipAddress;
    return this;
  }

  /**
   * IP address of the visitor.
   * @return ipAddress
   */
  
  @JsonProperty(value = JSON_PROPERTY_IP_ADDRESS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getIpAddress() {
    return ipAddress;
  }


  @JsonProperty(value = JSON_PROPERTY_IP_ADDRESS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setIpAddress(String ipAddress) {
    this.ipAddress = ipAddress;
  }


  public CaptchaVerificationResult countryCode(String countryCode) {
    this.countryCode = countryCode;
    return this;
  }

  /**
   * Two-letter ISO 3166-1 alpha-2 country code derived from the client IP. Empty string if not resolvable.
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


  public CaptchaVerificationResult deviceFamily(String deviceFamily) {
    this.deviceFamily = deviceFamily;
    return this;
  }

  /**
   * Device family of the visitor, from the user agent.
   * @return deviceFamily
   */
  
  @JsonProperty(value = JSON_PROPERTY_DEVICE_FAMILY, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getDeviceFamily() {
    return deviceFamily;
  }


  @JsonProperty(value = JSON_PROPERTY_DEVICE_FAMILY, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setDeviceFamily(String deviceFamily) {
    this.deviceFamily = deviceFamily;
  }


  public CaptchaVerificationResult operatingSystem(String operatingSystem) {
    this.operatingSystem = operatingSystem;
    return this;
  }

  /**
   * Operating system of the visitor, from the user agent.
   * @return operatingSystem
   */
  
  @JsonProperty(value = JSON_PROPERTY_OPERATING_SYSTEM, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getOperatingSystem() {
    return operatingSystem;
  }


  @JsonProperty(value = JSON_PROPERTY_OPERATING_SYSTEM, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setOperatingSystem(String operatingSystem) {
    this.operatingSystem = operatingSystem;
  }


  public CaptchaVerificationResult browser(String browser) {
    this.browser = browser;
    return this;
  }

  /**
   * Browser of the visitor, from the user agent.
   * @return browser
   */
  
  @JsonProperty(value = JSON_PROPERTY_BROWSER, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getBrowser() {
    return browser;
  }


  @JsonProperty(value = JSON_PROPERTY_BROWSER, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setBrowser(String browser) {
    this.browser = browser;
  }


  public CaptchaVerificationResult verificationStartedAt(String verificationStartedAt) {
    this.verificationStartedAt = verificationStartedAt;
    return this;
  }

  /**
   * When the widget started the verification.
   * @return verificationStartedAt
   */
  
  @JsonProperty(value = JSON_PROPERTY_VERIFICATION_STARTED_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getVerificationStartedAt() {
    return verificationStartedAt;
  }


  @JsonProperty(value = JSON_PROPERTY_VERIFICATION_STARTED_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setVerificationStartedAt(String verificationStartedAt) {
    this.verificationStartedAt = verificationStartedAt;
  }


  public CaptchaVerificationResult verificationFinishedAt(String verificationFinishedAt) {
    this.verificationFinishedAt = verificationFinishedAt;
    return this;
  }

  /**
   * When the visitor finished the verification.
   * @return verificationFinishedAt
   */
  
  @JsonProperty(value = JSON_PROPERTY_VERIFICATION_FINISHED_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getVerificationFinishedAt() {
    return verificationFinishedAt;
  }


  @JsonProperty(value = JSON_PROPERTY_VERIFICATION_FINISHED_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setVerificationFinishedAt(String verificationFinishedAt) {
    this.verificationFinishedAt = verificationFinishedAt;
  }


  public CaptchaVerificationResult resultExpiresAt(String resultExpiresAt) {
    this.resultExpiresAt = resultExpiresAt;
    return this;
  }

  /**
   * Until when the result can be retrieved.
   * @return resultExpiresAt
   */
  
  @JsonProperty(value = JSON_PROPERTY_RESULT_EXPIRES_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getResultExpiresAt() {
    return resultExpiresAt;
  }


  @JsonProperty(value = JSON_PROPERTY_RESULT_EXPIRES_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setResultExpiresAt(String resultExpiresAt) {
    this.resultExpiresAt = resultExpiresAt;
  }


  public CaptchaVerificationResult resultFirstFetchedAt(String resultFirstFetchedAt) {
    this.resultFirstFetchedAt = resultFirstFetchedAt;
    return this;
  }

  /**
   * When the result was retrieved for the first time.
   * @return resultFirstFetchedAt
   */
  
  @JsonProperty(value = JSON_PROPERTY_RESULT_FIRST_FETCHED_AT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getResultFirstFetchedAt() {
    return resultFirstFetchedAt;
  }


  @JsonProperty(value = JSON_PROPERTY_RESULT_FIRST_FETCHED_AT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setResultFirstFetchedAt(String resultFirstFetchedAt) {
    this.resultFirstFetchedAt = resultFirstFetchedAt;
  }


  public CaptchaVerificationResult resultLastFetchedAt(String resultLastFetchedAt) {
    this.resultLastFetchedAt = resultLastFetchedAt;
    return this;
  }

  /**
   * When the result was retrieved for the last time.
   * @return resultLastFetchedAt
   */
  
  @JsonProperty(value = JSON_PROPERTY_RESULT_LAST_FETCHED_AT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getResultLastFetchedAt() {
    return resultLastFetchedAt;
  }


  @JsonProperty(value = JSON_PROPERTY_RESULT_LAST_FETCHED_AT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setResultLastFetchedAt(String resultLastFetchedAt) {
    this.resultLastFetchedAt = resultLastFetchedAt;
  }


  /**
   * Return true if this CaptchaVerificationResult object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CaptchaVerificationResult captchaVerificationResult = (CaptchaVerificationResult) o;
    return Objects.equals(this.captchaId, captchaVerificationResult.captchaId) &&
        Objects.equals(this.verificationId, captchaVerificationResult.verificationId) &&
        Objects.equals(this.isVerificationPassed, captchaVerificationResult.isVerificationPassed) &&
        Objects.equals(this.score, captchaVerificationResult.score) &&
        Objects.equals(this.decisionType, captchaVerificationResult.decisionType) &&
        Objects.equals(this.decisionAction, captchaVerificationResult.decisionAction) &&
        Objects.equals(this.isGatewayFailoverActive, captchaVerificationResult.isGatewayFailoverActive) &&
        Objects.equals(this.isRiskScoringEnabled, captchaVerificationResult.isRiskScoringEnabled) &&
        Objects.equals(this.isMinimalDataModeEnabled, captchaVerificationResult.isMinimalDataModeEnabled) &&
        Objects.equals(this.origin, captchaVerificationResult.origin) &&
        Objects.equals(this.ipAddress, captchaVerificationResult.ipAddress) &&
        Objects.equals(this.countryCode, captchaVerificationResult.countryCode) &&
        Objects.equals(this.deviceFamily, captchaVerificationResult.deviceFamily) &&
        Objects.equals(this.operatingSystem, captchaVerificationResult.operatingSystem) &&
        Objects.equals(this.browser, captchaVerificationResult.browser) &&
        Objects.equals(this.verificationStartedAt, captchaVerificationResult.verificationStartedAt) &&
        Objects.equals(this.verificationFinishedAt, captchaVerificationResult.verificationFinishedAt) &&
        Objects.equals(this.resultExpiresAt, captchaVerificationResult.resultExpiresAt) &&
        Objects.equals(this.resultFirstFetchedAt, captchaVerificationResult.resultFirstFetchedAt) &&
        Objects.equals(this.resultLastFetchedAt, captchaVerificationResult.resultLastFetchedAt);
  }

  @Override
  public int hashCode() {
    return Objects.hash(captchaId, verificationId, isVerificationPassed, score, decisionType, decisionAction, isGatewayFailoverActive, isRiskScoringEnabled, isMinimalDataModeEnabled, origin, ipAddress, countryCode, deviceFamily, operatingSystem, browser, verificationStartedAt, verificationFinishedAt, resultExpiresAt, resultFirstFetchedAt, resultLastFetchedAt);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CaptchaVerificationResult {\n");
    sb.append("    captchaId: ").append(toIndentedString(captchaId)).append("\n");
    sb.append("    verificationId: ").append(toIndentedString(verificationId)).append("\n");
    sb.append("    isVerificationPassed: ").append(toIndentedString(isVerificationPassed)).append("\n");
    sb.append("    score: ").append(toIndentedString(score)).append("\n");
    sb.append("    decisionType: ").append(toIndentedString(decisionType)).append("\n");
    sb.append("    decisionAction: ").append(toIndentedString(decisionAction)).append("\n");
    sb.append("    isGatewayFailoverActive: ").append(toIndentedString(isGatewayFailoverActive)).append("\n");
    sb.append("    isRiskScoringEnabled: ").append(toIndentedString(isRiskScoringEnabled)).append("\n");
    sb.append("    isMinimalDataModeEnabled: ").append(toIndentedString(isMinimalDataModeEnabled)).append("\n");
    sb.append("    origin: ").append(toIndentedString(origin)).append("\n");
    sb.append("    ipAddress: ").append(toIndentedString(ipAddress)).append("\n");
    sb.append("    countryCode: ").append(toIndentedString(countryCode)).append("\n");
    sb.append("    deviceFamily: ").append(toIndentedString(deviceFamily)).append("\n");
    sb.append("    operatingSystem: ").append(toIndentedString(operatingSystem)).append("\n");
    sb.append("    browser: ").append(toIndentedString(browser)).append("\n");
    sb.append("    verificationStartedAt: ").append(toIndentedString(verificationStartedAt)).append("\n");
    sb.append("    verificationFinishedAt: ").append(toIndentedString(verificationFinishedAt)).append("\n");
    sb.append("    resultExpiresAt: ").append(toIndentedString(resultExpiresAt)).append("\n");
    sb.append("    resultFirstFetchedAt: ").append(toIndentedString(resultFirstFetchedAt)).append("\n");
    sb.append("    resultLastFetchedAt: ").append(toIndentedString(resultLastFetchedAt)).append("\n");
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

    // add `captchaId` to the URL query string
    if (getCaptchaId() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%scaptchaId%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getCaptchaId()))));
    }

    // add `verificationId` to the URL query string
    if (getVerificationId() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sverificationId%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getVerificationId()))));
    }

    // add `isVerificationPassed` to the URL query string
    if (getIsVerificationPassed() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sisVerificationPassed%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getIsVerificationPassed()))));
    }

    // add `score` to the URL query string
    if (getScore() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sscore%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getScore()))));
    }

    // add `decisionType` to the URL query string
    if (getDecisionType() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sdecisionType%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getDecisionType()))));
    }

    // add `decisionAction` to the URL query string
    if (getDecisionAction() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sdecisionAction%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getDecisionAction()))));
    }

    // add `isGatewayFailoverActive` to the URL query string
    if (getIsGatewayFailoverActive() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sisGatewayFailoverActive%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getIsGatewayFailoverActive()))));
    }

    // add `isRiskScoringEnabled` to the URL query string
    if (getIsRiskScoringEnabled() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sisRiskScoringEnabled%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getIsRiskScoringEnabled()))));
    }

    // add `isMinimalDataModeEnabled` to the URL query string
    if (getIsMinimalDataModeEnabled() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sisMinimalDataModeEnabled%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getIsMinimalDataModeEnabled()))));
    }

    // add `origin` to the URL query string
    if (getOrigin() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sorigin%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getOrigin()))));
    }

    // add `ipAddress` to the URL query string
    if (getIpAddress() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sipAddress%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getIpAddress()))));
    }

    // add `countryCode` to the URL query string
    if (getCountryCode() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%scountryCode%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getCountryCode()))));
    }

    // add `deviceFamily` to the URL query string
    if (getDeviceFamily() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sdeviceFamily%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getDeviceFamily()))));
    }

    // add `operatingSystem` to the URL query string
    if (getOperatingSystem() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%soperatingSystem%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getOperatingSystem()))));
    }

    // add `browser` to the URL query string
    if (getBrowser() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sbrowser%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getBrowser()))));
    }

    // add `verificationStartedAt` to the URL query string
    if (getVerificationStartedAt() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sverificationStartedAt%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getVerificationStartedAt()))));
    }

    // add `verificationFinishedAt` to the URL query string
    if (getVerificationFinishedAt() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sverificationFinishedAt%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getVerificationFinishedAt()))));
    }

    // add `resultExpiresAt` to the URL query string
    if (getResultExpiresAt() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sresultExpiresAt%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getResultExpiresAt()))));
    }

    // add `resultFirstFetchedAt` to the URL query string
    if (getResultFirstFetchedAt() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sresultFirstFetchedAt%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getResultFirstFetchedAt()))));
    }

    // add `resultLastFetchedAt` to the URL query string
    if (getResultLastFetchedAt() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sresultLastFetchedAt%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getResultLastFetchedAt()))));
    }

    return joiner.toString();
  }
}

