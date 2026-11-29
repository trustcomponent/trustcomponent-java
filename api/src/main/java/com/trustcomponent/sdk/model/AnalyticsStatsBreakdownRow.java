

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
import com.trustcomponent.sdk.model.AnalyticsStatsBreakdownRowPage;
import com.trustcomponent.sdk.model.AnalyticsStatsTotals;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * Key figures of one value of the dimension
 */
@JsonPropertyOrder({
  AnalyticsStatsBreakdownRow.JSON_PROPERTY_VALUE,
  AnalyticsStatsBreakdownRow.JSON_PROPERTY_TOTALS,
  AnalyticsStatsBreakdownRow.JSON_PROPERTY_PAGE
})

public class AnalyticsStatsBreakdownRow {
  public static final String JSON_PROPERTY_VALUE = "value";
  
  private String value;

  public static final String JSON_PROPERTY_TOTALS = "totals";
  
  private AnalyticsStatsTotals totals;

  public static final String JSON_PROPERTY_PAGE = "page";
  
  private AnalyticsStatsBreakdownRowPage page;

  public AnalyticsStatsBreakdownRow() { 
  }

  public AnalyticsStatsBreakdownRow value(String value) {
    this.value = value;
    return this;
  }

  /**
   * Value of the dimension; &#x60;(unknown)&#x60; collects events without one, and on the page dimensions &#x60;(server)&#x60; collects server events sent without a url
   * @return value
   */
  
  @JsonProperty(value = JSON_PROPERTY_VALUE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getValue() {
    return value;
  }


  @JsonProperty(value = JSON_PROPERTY_VALUE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setValue(String value) {
    this.value = value;
  }


  public AnalyticsStatsBreakdownRow totals(AnalyticsStatsTotals totals) {
    this.totals = totals;
    return this;
  }

  /**
   * Get totals
   * @return totals
   */
  
  @JsonProperty(value = JSON_PROPERTY_TOTALS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public AnalyticsStatsTotals getTotals() {
    return totals;
  }


  @JsonProperty(value = JSON_PROPERTY_TOTALS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setTotals(AnalyticsStatsTotals totals) {
    this.totals = totals;
  }


  public AnalyticsStatsBreakdownRow page(AnalyticsStatsBreakdownRowPage page) {
    this.page = page;
    return this;
  }

  /**
   * Get page
   * @return page
   */
  
  @JsonProperty(value = JSON_PROPERTY_PAGE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public AnalyticsStatsBreakdownRowPage getPage() {
    return page;
  }


  @JsonProperty(value = JSON_PROPERTY_PAGE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPage(AnalyticsStatsBreakdownRowPage page) {
    this.page = page;
  }


  /**
   * Return true if this AnalyticsStatsBreakdownRow object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AnalyticsStatsBreakdownRow analyticsStatsBreakdownRow = (AnalyticsStatsBreakdownRow) o;
    return Objects.equals(this.value, analyticsStatsBreakdownRow.value) &&
        Objects.equals(this.totals, analyticsStatsBreakdownRow.totals) &&
        Objects.equals(this.page, analyticsStatsBreakdownRow.page);
  }

  @Override
  public int hashCode() {
    return Objects.hash(value, totals, page);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AnalyticsStatsBreakdownRow {\n");
    sb.append("    value: ").append(toIndentedString(value)).append("\n");
    sb.append("    totals: ").append(toIndentedString(totals)).append("\n");
    sb.append("    page: ").append(toIndentedString(page)).append("\n");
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

    // add `value` to the URL query string
    if (getValue() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%svalue%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getValue()))));
    }

    // add `totals` to the URL query string
    if (getTotals() != null) {
      joiner.add(getTotals().toUrlQueryString(prefix + "totals" + suffix));
    }

    // add `page` to the URL query string
    if (getPage() != null) {
      joiner.add(getPage().toUrlQueryString(prefix + "page" + suffix));
    }

    return joiner.toString();
  }
}

