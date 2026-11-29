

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
import com.trustcomponent.sdk.model.PlatformEventActorAutomation;
import com.trustcomponent.sdk.model.PlatformEventActorTypeEnum;
import java.util.Arrays;
import java.util.UUID;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * Who caused the event
 */
@JsonPropertyOrder({
  PlatformEventActor.JSON_PROPERTY_TYPE,
  PlatformEventActor.JSON_PROPERTY_USER_ID,
  PlatformEventActor.JSON_PROPERTY_API_KEY_ID,
  PlatformEventActor.JSON_PROPERTY_AUTOMATION
})

public class PlatformEventActor {
  public static final String JSON_PROPERTY_TYPE = "type";
  
  private PlatformEventActorTypeEnum type;

  public static final String JSON_PROPERTY_USER_ID = "userId";
  
  private UUID userId;

  public static final String JSON_PROPERTY_API_KEY_ID = "apiKeyId";
  
  private UUID apiKeyId;

  public static final String JSON_PROPERTY_AUTOMATION = "automation";
  
  private PlatformEventActorAutomation automation;

  public PlatformEventActor() { 
  }

  public PlatformEventActor type(PlatformEventActorTypeEnum type) {
    this.type = type;
    return this;
  }

  /**
   * Get type
   * @return type
   */
  
  @JsonProperty(value = JSON_PROPERTY_TYPE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public PlatformEventActorTypeEnum getType() {
    return type;
  }


  @JsonProperty(value = JSON_PROPERTY_TYPE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setType(PlatformEventActorTypeEnum type) {
    this.type = type;
  }


  public PlatformEventActor userId(UUID userId) {
    this.userId = userId;
    return this;
  }

  /**
   * Id of the user, set when the type is USER
   * @return userId
   */
  
  @JsonProperty(value = JSON_PROPERTY_USER_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UUID getUserId() {
    return userId;
  }


  @JsonProperty(value = JSON_PROPERTY_USER_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setUserId(UUID userId) {
    this.userId = userId;
  }


  public PlatformEventActor apiKeyId(UUID apiKeyId) {
    this.apiKeyId = apiKeyId;
    return this;
  }

  /**
   * Id of the API key, set when the type is API_KEY
   * @return apiKeyId
   */
  
  @JsonProperty(value = JSON_PROPERTY_API_KEY_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UUID getApiKeyId() {
    return apiKeyId;
  }


  @JsonProperty(value = JSON_PROPERTY_API_KEY_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setApiKeyId(UUID apiKeyId) {
    this.apiKeyId = apiKeyId;
  }


  public PlatformEventActor automation(PlatformEventActorAutomation automation) {
    this.automation = automation;
    return this;
  }

  /**
   * Get automation
   * @return automation
   */
  
  @JsonProperty(value = JSON_PROPERTY_AUTOMATION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public PlatformEventActorAutomation getAutomation() {
    return automation;
  }


  @JsonProperty(value = JSON_PROPERTY_AUTOMATION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAutomation(PlatformEventActorAutomation automation) {
    this.automation = automation;
  }


  /**
   * Return true if this PlatformEventActor object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PlatformEventActor platformEventActor = (PlatformEventActor) o;
    return Objects.equals(this.type, platformEventActor.type) &&
        Objects.equals(this.userId, platformEventActor.userId) &&
        Objects.equals(this.apiKeyId, platformEventActor.apiKeyId) &&
        Objects.equals(this.automation, platformEventActor.automation);
  }

  @Override
  public int hashCode() {
    return Objects.hash(type, userId, apiKeyId, automation);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PlatformEventActor {\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    userId: ").append(toIndentedString(userId)).append("\n");
    sb.append("    apiKeyId: ").append(toIndentedString(apiKeyId)).append("\n");
    sb.append("    automation: ").append(toIndentedString(automation)).append("\n");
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

    // add `type` to the URL query string
    if (getType() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%stype%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getType()))));
    }

    // add `userId` to the URL query string
    if (getUserId() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%suserId%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getUserId()))));
    }

    // add `apiKeyId` to the URL query string
    if (getApiKeyId() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sapiKeyId%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getApiKeyId()))));
    }

    // add `automation` to the URL query string
    if (getAutomation() != null) {
      joiner.add(getAutomation().toUrlQueryString(prefix + "automation" + suffix));
    }

    return joiner.toString();
  }
}

