

package com.trustcomponent.sdk.model;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.StringJoiner;
import java.util.Objects;
import java.util.Map;
import java.util.HashMap;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Why an event was dropped. HOSTNAME: the url of the event names a hostname the website does not list. MALFORMED: a required block or value is missing or invalid. STALE: older than 48 hours. CONSENT, PLAN, RULE: the consent, the plan or a tracking rule does not allow it. DUPLICATE: the event id was already stored. DUPLICATE_ORDER: a purchase with this order id was already stored. ORDER_CONFIRMED: the purchase confirmed the browser purchase of the same order, which now carries its amount and order lines. UNKNOWN_ORDER: a refund names an order the website does not know. BROWSER_ONLY: the name or category is reserved for the browser. ERASED: the user asked for erasure. BOT and PRIVACY_SIGNAL apply to browser events only. 
 */
public enum AnalyticsServerEventBatchResultDropReasonEnum {
  
  HOSTNAME("HOSTNAME"),
  
  MALFORMED("MALFORMED"),
  
  STALE("STALE"),
  
  BOT("BOT"),
  
  PRIVACY_SIGNAL("PRIVACY_SIGNAL"),
  
  CONSENT("CONSENT"),
  
  PLAN("PLAN"),
  
  RULE("RULE"),
  
  DUPLICATE("DUPLICATE"),
  
  DUPLICATE_ORDER("DUPLICATE_ORDER"),
  
  ORDER_CONFIRMED("ORDER_CONFIRMED"),
  
  UNKNOWN_ORDER("UNKNOWN_ORDER"),
  
  BROWSER_ONLY("BROWSER_ONLY"),
  
  ERASED("ERASED");

  private String value;

  AnalyticsServerEventBatchResultDropReasonEnum(String value) {
    this.value = value;
  }

  @JsonValue
  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  @JsonCreator
  public static AnalyticsServerEventBatchResultDropReasonEnum fromValue(String value) {
    for (AnalyticsServerEventBatchResultDropReasonEnum b : AnalyticsServerEventBatchResultDropReasonEnum.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }

  /**
   * Convert the instance into URL query string.
   *
   * @param prefix prefix of the query string
   * @return URL query string
   */
  public String toUrlQueryString(String prefix) {
    if (prefix == null) {
      prefix = "";
    }

    return String.format(java.util.Locale.ROOT, "%s=%s", prefix, this.toString());
  }

}

