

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
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * Sent with events of category ERRORS; occurrences with the same type, message and first stack frame form one error group
 */
@JsonPropertyOrder({
  AnalyticsServerEventBatchEventErrorCreateParams.JSON_PROPERTY_TYPE,
  AnalyticsServerEventBatchEventErrorCreateParams.JSON_PROPERTY_MESSAGE,
  AnalyticsServerEventBatchEventErrorCreateParams.JSON_PROPERTY_STACK,
  AnalyticsServerEventBatchEventErrorCreateParams.JSON_PROPERTY_SOURCE
})

public class AnalyticsServerEventBatchEventErrorCreateParams {
  public static final String JSON_PROPERTY_TYPE = "type";
  
  private String type;

  public static final String JSON_PROPERTY_MESSAGE = "message";
  
  private String message;

  public static final String JSON_PROPERTY_STACK = "stack";
  
  private String stack;

  public static final String JSON_PROPERTY_SOURCE = "source";
  
  private String source;

  public AnalyticsServerEventBatchEventErrorCreateParams() { 
  }

  public AnalyticsServerEventBatchEventErrorCreateParams type(String type) {
    this.type = type;
    return this;
  }

  /**
   * Exception class or kind
   * @return type
   */
  
  @JsonProperty(value = JSON_PROPERTY_TYPE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getType() {
    return type;
  }


  @JsonProperty(value = JSON_PROPERTY_TYPE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setType(String type) {
    this.type = type;
  }


  public AnalyticsServerEventBatchEventErrorCreateParams message(String message) {
    this.message = message;
    return this;
  }

  /**
   * Error message
   * @return message
   */
  
  @JsonProperty(value = JSON_PROPERTY_MESSAGE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getMessage() {
    return message;
  }


  @JsonProperty(value = JSON_PROPERTY_MESSAGE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setMessage(String message) {
    this.message = message;
  }


  public AnalyticsServerEventBatchEventErrorCreateParams stack(String stack) {
    this.stack = stack;
    return this;
  }

  /**
   * Stack trace of the backend
   * @return stack
   */
  
  @JsonProperty(value = JSON_PROPERTY_STACK, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getStack() {
    return stack;
  }


  @JsonProperty(value = JSON_PROPERTY_STACK, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setStack(String stack) {
    this.stack = stack;
  }


  public AnalyticsServerEventBatchEventErrorCreateParams source(String source) {
    this.source = source;
    return this;
  }

  /**
   * Component or file the error came from
   * @return source
   */
  
  @JsonProperty(value = JSON_PROPERTY_SOURCE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getSource() {
    return source;
  }


  @JsonProperty(value = JSON_PROPERTY_SOURCE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSource(String source) {
    this.source = source;
  }


  /**
   * Return true if this AnalyticsServerEventBatchEventErrorCreateParams object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AnalyticsServerEventBatchEventErrorCreateParams analyticsServerEventBatchEventErrorCreateParams = (AnalyticsServerEventBatchEventErrorCreateParams) o;
    return Objects.equals(this.type, analyticsServerEventBatchEventErrorCreateParams.type) &&
        Objects.equals(this.message, analyticsServerEventBatchEventErrorCreateParams.message) &&
        Objects.equals(this.stack, analyticsServerEventBatchEventErrorCreateParams.stack) &&
        Objects.equals(this.source, analyticsServerEventBatchEventErrorCreateParams.source);
  }

  @Override
  public int hashCode() {
    return Objects.hash(type, message, stack, source);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AnalyticsServerEventBatchEventErrorCreateParams {\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    message: ").append(toIndentedString(message)).append("\n");
    sb.append("    stack: ").append(toIndentedString(stack)).append("\n");
    sb.append("    source: ").append(toIndentedString(source)).append("\n");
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

    // add `message` to the URL query string
    if (getMessage() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%smessage%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getMessage()))));
    }

    // add `stack` to the URL query string
    if (getStack() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sstack%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getStack()))));
    }

    // add `source` to the URL query string
    if (getSource() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%ssource%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getSource()))));
    }

    return joiner.toString();
  }
}

