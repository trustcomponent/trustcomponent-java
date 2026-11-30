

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
import com.trustcomponent.sdk.model.PlatformEventSourceEnum;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * Where in TrustComponent the event was recorded
 */
@JsonPropertyOrder({
  PlatformEventOrigin.JSON_PROPERTY_NAMESPACE,
  PlatformEventOrigin.JSON_PROPERTY_SOURCE,
  PlatformEventOrigin.JSON_PROPERTY_APPLICATION_NAME,
  PlatformEventOrigin.JSON_PROPERTY_TRACE_ID,
  PlatformEventOrigin.JSON_PROPERTY_TRANSACTION_ID
})

public class PlatformEventOrigin {
  public static final String JSON_PROPERTY_NAMESPACE = "namespace";
  
  private String namespace;

  public static final String JSON_PROPERTY_SOURCE = "source";
  
  private PlatformEventSourceEnum source;

  public static final String JSON_PROPERTY_APPLICATION_NAME = "applicationName";
  
  private String applicationName;

  public static final String JSON_PROPERTY_TRACE_ID = "traceId";
  
  private String traceId;

  public static final String JSON_PROPERTY_TRANSACTION_ID = "transactionId";
  
  private String transactionId;

  public PlatformEventOrigin() { 
  }

  public PlatformEventOrigin namespace(String namespace) {
    this.namespace = namespace;
    return this;
  }

  /**
   * Module or platform area that recorded the event
   * @return namespace
   */
  
  @JsonProperty(value = JSON_PROPERTY_NAMESPACE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getNamespace() {
    return namespace;
  }


  @JsonProperty(value = JSON_PROPERTY_NAMESPACE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setNamespace(String namespace) {
    this.namespace = namespace;
  }


  public PlatformEventOrigin source(PlatformEventSourceEnum source) {
    this.source = source;
    return this;
  }

  /**
   * Get source
   * @return source
   */
  
  @JsonProperty(value = JSON_PROPERTY_SOURCE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public PlatformEventSourceEnum getSource() {
    return source;
  }


  @JsonProperty(value = JSON_PROPERTY_SOURCE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setSource(PlatformEventSourceEnum source) {
    this.source = source;
  }


  public PlatformEventOrigin applicationName(String applicationName) {
    this.applicationName = applicationName;
    return this;
  }

  /**
   * Service that recorded the event
   * @return applicationName
   */
  
  @JsonProperty(value = JSON_PROPERTY_APPLICATION_NAME, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getApplicationName() {
    return applicationName;
  }


  @JsonProperty(value = JSON_PROPERTY_APPLICATION_NAME, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setApplicationName(String applicationName) {
    this.applicationName = applicationName;
  }


  public PlatformEventOrigin traceId(String traceId) {
    this.traceId = traceId;
    return this;
  }

  /**
   * Trace id to quote to support when asking about this event
   * @return traceId
   */
  
  @JsonProperty(value = JSON_PROPERTY_TRACE_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getTraceId() {
    return traceId;
  }


  @JsonProperty(value = JSON_PROPERTY_TRACE_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTraceId(String traceId) {
    this.traceId = traceId;
  }


  public PlatformEventOrigin transactionId(String transactionId) {
    this.transactionId = transactionId;
    return this;
  }

  /**
   * Transaction id within the trace
   * @return transactionId
   */
  
  @JsonProperty(value = JSON_PROPERTY_TRANSACTION_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getTransactionId() {
    return transactionId;
  }


  @JsonProperty(value = JSON_PROPERTY_TRANSACTION_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTransactionId(String transactionId) {
    this.transactionId = transactionId;
  }


  /**
   * Return true if this PlatformEventOrigin object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PlatformEventOrigin platformEventOrigin = (PlatformEventOrigin) o;
    return Objects.equals(this.namespace, platformEventOrigin.namespace) &&
        Objects.equals(this.source, platformEventOrigin.source) &&
        Objects.equals(this.applicationName, platformEventOrigin.applicationName) &&
        Objects.equals(this.traceId, platformEventOrigin.traceId) &&
        Objects.equals(this.transactionId, platformEventOrigin.transactionId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(namespace, source, applicationName, traceId, transactionId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PlatformEventOrigin {\n");
    sb.append("    namespace: ").append(toIndentedString(namespace)).append("\n");
    sb.append("    source: ").append(toIndentedString(source)).append("\n");
    sb.append("    applicationName: ").append(toIndentedString(applicationName)).append("\n");
    sb.append("    traceId: ").append(toIndentedString(traceId)).append("\n");
    sb.append("    transactionId: ").append(toIndentedString(transactionId)).append("\n");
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

    // add `namespace` to the URL query string
    if (getNamespace() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%snamespace%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getNamespace()))));
    }

    // add `source` to the URL query string
    if (getSource() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%ssource%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getSource()))));
    }

    // add `applicationName` to the URL query string
    if (getApplicationName() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sapplicationName%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getApplicationName()))));
    }

    // add `traceId` to the URL query string
    if (getTraceId() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%straceId%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getTraceId()))));
    }

    // add `transactionId` to the URL query string
    if (getTransactionId() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%stransactionId%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getTransactionId()))));
    }

    return joiner.toString();
  }
}

