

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
 * Revenue in one currency
 */
@JsonPropertyOrder({
  AnalyticsStatsConversionsGoalRevenue.JSON_PROPERTY_CURRENCY,
  AnalyticsStatsConversionsGoalRevenue.JSON_PROPERTY_AMOUNT_MINOR
})

public class AnalyticsStatsConversionsGoalRevenue {
  public static final String JSON_PROPERTY_CURRENCY = "currency";
  
  private String currency;

  public static final String JSON_PROPERTY_AMOUNT_MINOR = "amountMinor";
  
  private Long amountMinor;

  public AnalyticsStatsConversionsGoalRevenue() { 
  }

  public AnalyticsStatsConversionsGoalRevenue currency(String currency) {
    this.currency = currency;
    return this;
  }

  /**
   * ISO 4217 currency code
   * @return currency
   */
  
  @JsonProperty(value = JSON_PROPERTY_CURRENCY, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getCurrency() {
    return currency;
  }


  @JsonProperty(value = JSON_PROPERTY_CURRENCY, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setCurrency(String currency) {
    this.currency = currency;
  }


  public AnalyticsStatsConversionsGoalRevenue amountMinor(Long amountMinor) {
    this.amountMinor = amountMinor;
    return this;
  }

  /**
   * Amount in the smallest unit of the currency, for example cents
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
   * Return true if this AnalyticsStatsConversionsGoalRevenue object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AnalyticsStatsConversionsGoalRevenue analyticsStatsConversionsGoalRevenue = (AnalyticsStatsConversionsGoalRevenue) o;
    return Objects.equals(this.currency, analyticsStatsConversionsGoalRevenue.currency) &&
        Objects.equals(this.amountMinor, analyticsStatsConversionsGoalRevenue.amountMinor);
  }

  @Override
  public int hashCode() {
    return Objects.hash(currency, amountMinor);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AnalyticsStatsConversionsGoalRevenue {\n");
    sb.append("    currency: ").append(toIndentedString(currency)).append("\n");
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

    // add `currency` to the URL query string
    if (getCurrency() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%scurrency%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getCurrency()))));
    }

    // add `amountMinor` to the URL query string
    if (getAmountMinor() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%samountMinor%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getAmountMinor()))));
    }

    return joiner.toString();
  }
}

