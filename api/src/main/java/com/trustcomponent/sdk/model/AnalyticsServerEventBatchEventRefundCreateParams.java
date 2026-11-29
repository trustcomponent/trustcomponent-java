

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
 * Sent with the &#x60;refund&#x60; event; the order must be known to the website, a refund of an unknown order is dropped and counted as UNKNOWN_ORDER
 */
@JsonPropertyOrder({
  AnalyticsServerEventBatchEventRefundCreateParams.JSON_PROPERTY_ORDER_ID,
  AnalyticsServerEventBatchEventRefundCreateParams.JSON_PROPERTY_AMOUNT_MINOR
})

public class AnalyticsServerEventBatchEventRefundCreateParams {
  public static final String JSON_PROPERTY_ORDER_ID = "orderId";
  
  private String orderId;

  public static final String JSON_PROPERTY_AMOUNT_MINOR = "amountMinor";
  
  private Long amountMinor;

  public AnalyticsServerEventBatchEventRefundCreateParams() { 
  }

  public AnalyticsServerEventBatchEventRefundCreateParams orderId(String orderId) {
    this.orderId = orderId;
    return this;
  }

  /**
   * Order id of the purchase that is refunded
   * @return orderId
   */
  
  @JsonProperty(value = JSON_PROPERTY_ORDER_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getOrderId() {
    return orderId;
  }


  @JsonProperty(value = JSON_PROPERTY_ORDER_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setOrderId(String orderId) {
    this.orderId = orderId;
  }


  public AnalyticsServerEventBatchEventRefundCreateParams amountMinor(Long amountMinor) {
    this.amountMinor = amountMinor;
    return this;
  }

  /**
   * Refunded amount in the minor unit of the order currency, 1 to 1000000000000; several refunds add up, never beyond the order total. A refund is counted once per event id, so send the id of the refund as the id of the event
   * minimum: 1
   * @return amountMinor
   */
  
  @JsonProperty(value = JSON_PROPERTY_AMOUNT_MINOR, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getAmountMinor() {
    return amountMinor;
  }


  @JsonProperty(value = JSON_PROPERTY_AMOUNT_MINOR, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setAmountMinor(Long amountMinor) {
    this.amountMinor = amountMinor;
  }


  /**
   * Return true if this AnalyticsServerEventBatchEventRefundCreateParams object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AnalyticsServerEventBatchEventRefundCreateParams analyticsServerEventBatchEventRefundCreateParams = (AnalyticsServerEventBatchEventRefundCreateParams) o;
    return Objects.equals(this.orderId, analyticsServerEventBatchEventRefundCreateParams.orderId) &&
        Objects.equals(this.amountMinor, analyticsServerEventBatchEventRefundCreateParams.amountMinor);
  }

  @Override
  public int hashCode() {
    return Objects.hash(orderId, amountMinor);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AnalyticsServerEventBatchEventRefundCreateParams {\n");
    sb.append("    orderId: ").append(toIndentedString(orderId)).append("\n");
    sb.append("    amountMinor: ").append(toIndentedString(amountMinor)).append("\n");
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

    // add `orderId` to the URL query string
    if (getOrderId() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sorderId%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getOrderId()))));
    }

    // add `amountMinor` to the URL query string
    if (getAmountMinor() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%samountMinor%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getAmountMinor()))));
    }

    return joiner.toString();
  }
}

