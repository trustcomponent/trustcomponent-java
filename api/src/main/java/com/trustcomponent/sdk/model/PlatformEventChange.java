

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
import com.trustcomponent.sdk.model.PlatformEventChangeOperationEnum;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * One changed field
 */
@JsonPropertyOrder({
  PlatformEventChange.JSON_PROPERTY_FIELD,
  PlatformEventChange.JSON_PROPERTY_OPERATION,
  PlatformEventChange.JSON_PROPERTY_BEFORE,
  PlatformEventChange.JSON_PROPERTY_AFTER,
  PlatformEventChange.JSON_PROPERTY_IS_REDACTED
})

public class PlatformEventChange {
  public static final String JSON_PROPERTY_FIELD = "field";
  
  private String field;

  public static final String JSON_PROPERTY_OPERATION = "operation";
  
  private PlatformEventChangeOperationEnum operation;

  public static final String JSON_PROPERTY_BEFORE = "before";
  
  private String before;

  public static final String JSON_PROPERTY_AFTER = "after";
  
  private String after;

  public static final String JSON_PROPERTY_IS_REDACTED = "isRedacted";
  
  private Boolean isRedacted;

  public PlatformEventChange() { 
  }

  public PlatformEventChange field(String field) {
    this.field = field;
    return this;
  }

  /**
   * Name of the field
   * @return field
   */
  
  @JsonProperty(value = JSON_PROPERTY_FIELD, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getField() {
    return field;
  }


  @JsonProperty(value = JSON_PROPERTY_FIELD, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setField(String field) {
    this.field = field;
  }


  public PlatformEventChange operation(PlatformEventChangeOperationEnum operation) {
    this.operation = operation;
    return this;
  }

  /**
   * Get operation
   * @return operation
   */
  
  @JsonProperty(value = JSON_PROPERTY_OPERATION, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public PlatformEventChangeOperationEnum getOperation() {
    return operation;
  }


  @JsonProperty(value = JSON_PROPERTY_OPERATION, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setOperation(PlatformEventChangeOperationEnum operation) {
    this.operation = operation;
  }


  public PlatformEventChange before(String before) {
    this.before = before;
    return this;
  }

  /**
   * Value before the change
   * @return before
   */
  
  @JsonProperty(value = JSON_PROPERTY_BEFORE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getBefore() {
    return before;
  }


  @JsonProperty(value = JSON_PROPERTY_BEFORE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setBefore(String before) {
    this.before = before;
  }


  public PlatformEventChange after(String after) {
    this.after = after;
    return this;
  }

  /**
   * Value after the change
   * @return after
   */
  
  @JsonProperty(value = JSON_PROPERTY_AFTER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getAfter() {
    return after;
  }


  @JsonProperty(value = JSON_PROPERTY_AFTER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAfter(String after) {
    this.after = after;
  }


  public PlatformEventChange isRedacted(Boolean isRedacted) {
    this.isRedacted = isRedacted;
    return this;
  }

  /**
   * Whether the values are masked because they are secret
   * @return isRedacted
   */
  
  @JsonProperty(value = JSON_PROPERTY_IS_REDACTED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getIsRedacted() {
    return isRedacted;
  }


  @JsonProperty(value = JSON_PROPERTY_IS_REDACTED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setIsRedacted(Boolean isRedacted) {
    this.isRedacted = isRedacted;
  }


  /**
   * Return true if this PlatformEventChange object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PlatformEventChange platformEventChange = (PlatformEventChange) o;
    return Objects.equals(this.field, platformEventChange.field) &&
        Objects.equals(this.operation, platformEventChange.operation) &&
        Objects.equals(this.before, platformEventChange.before) &&
        Objects.equals(this.after, platformEventChange.after) &&
        Objects.equals(this.isRedacted, platformEventChange.isRedacted);
  }

  @Override
  public int hashCode() {
    return Objects.hash(field, operation, before, after, isRedacted);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PlatformEventChange {\n");
    sb.append("    field: ").append(toIndentedString(field)).append("\n");
    sb.append("    operation: ").append(toIndentedString(operation)).append("\n");
    sb.append("    before: ").append(toIndentedString(before)).append("\n");
    sb.append("    after: ").append(toIndentedString(after)).append("\n");
    sb.append("    isRedacted: ").append(toIndentedString(isRedacted)).append("\n");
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

    // add `field` to the URL query string
    if (getField() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sfield%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getField()))));
    }

    // add `operation` to the URL query string
    if (getOperation() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%soperation%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getOperation()))));
    }

    // add `before` to the URL query string
    if (getBefore() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sbefore%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getBefore()))));
    }

    // add `after` to the URL query string
    if (getAfter() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%safter%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getAfter()))));
    }

    // add `isRedacted` to the URL query string
    if (getIsRedacted() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sisRedacted%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getIsRedacted()))));
    }

    return joiner.toString();
  }
}

