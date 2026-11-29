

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
import com.trustcomponent.sdk.model.AnalyticsStatsConversionsGoalRevenue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * Conversions of one goal
 */
@JsonPropertyOrder({
  AnalyticsStatsConversionsGoal.JSON_PROPERTY_GOAL_ID,
  AnalyticsStatsConversionsGoal.JSON_PROPERTY_NAME,
  AnalyticsStatsConversionsGoal.JSON_PROPERTY_CONVERSIONS,
  AnalyticsStatsConversionsGoal.JSON_PROPERTY_CONVERSION_RATE_PERCENT,
  AnalyticsStatsConversionsGoal.JSON_PROPERTY_REVENUE
})

public class AnalyticsStatsConversionsGoal {
  public static final String JSON_PROPERTY_GOAL_ID = "goalId";
  
  private UUID goalId;

  public static final String JSON_PROPERTY_NAME = "name";
  
  private String name;

  public static final String JSON_PROPERTY_CONVERSIONS = "conversions";
  
  private Long conversions;

  public static final String JSON_PROPERTY_CONVERSION_RATE_PERCENT = "conversionRatePercent";
  
  private Double conversionRatePercent;

  public static final String JSON_PROPERTY_REVENUE = "revenue";
  
  private List<AnalyticsStatsConversionsGoalRevenue> revenue = new ArrayList<>();

  public AnalyticsStatsConversionsGoal() { 
  }

  public AnalyticsStatsConversionsGoal goalId(UUID goalId) {
    this.goalId = goalId;
    return this;
  }

  /**
   * Id of the goal
   * @return goalId
   */
  
  @JsonProperty(value = JSON_PROPERTY_GOAL_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getGoalId() {
    return goalId;
  }


  @JsonProperty(value = JSON_PROPERTY_GOAL_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setGoalId(UUID goalId) {
    this.goalId = goalId;
  }


  public AnalyticsStatsConversionsGoal name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Name of the goal
   * @return name
   */
  
  @JsonProperty(value = JSON_PROPERTY_NAME, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getName() {
    return name;
  }


  @JsonProperty(value = JSON_PROPERTY_NAME, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setName(String name) {
    this.name = name;
  }


  public AnalyticsStatsConversionsGoal conversions(Long conversions) {
    this.conversions = conversions;
    return this;
  }

  /**
   * Sessions that reached the goal
   * @return conversions
   */
  
  @JsonProperty(value = JSON_PROPERTY_CONVERSIONS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getConversions() {
    return conversions;
  }


  @JsonProperty(value = JSON_PROPERTY_CONVERSIONS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setConversions(Long conversions) {
    this.conversions = conversions;
  }


  public AnalyticsStatsConversionsGoal conversionRatePercent(Double conversionRatePercent) {
    this.conversionRatePercent = conversionRatePercent;
    return this;
  }

  /**
   * Converting sessions per session in percent; null without sessions
   * @return conversionRatePercent
   */
  
  @JsonProperty(value = JSON_PROPERTY_CONVERSION_RATE_PERCENT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getConversionRatePercent() {
    return conversionRatePercent;
  }


  @JsonProperty(value = JSON_PROPERTY_CONVERSION_RATE_PERCENT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setConversionRatePercent(Double conversionRatePercent) {
    this.conversionRatePercent = conversionRatePercent;
  }


  public AnalyticsStatsConversionsGoal revenue(List<AnalyticsStatsConversionsGoalRevenue> revenue) {
    this.revenue = revenue;
    return this;
  }

  public AnalyticsStatsConversionsGoal addRevenueItem(AnalyticsStatsConversionsGoalRevenue revenueItem) {
    if (this.revenue == null) {
      this.revenue = new ArrayList<>();
    }
    this.revenue.add(revenueItem);
    return this;
  }

  /**
   * Purchases net of refunds of the converting sessions, one entry per currency; empty when a filter is set
   * @return revenue
   */
  
  @JsonProperty(value = JSON_PROPERTY_REVENUE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<AnalyticsStatsConversionsGoalRevenue> getRevenue() {
    return revenue;
  }


  @JsonProperty(value = JSON_PROPERTY_REVENUE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setRevenue(List<AnalyticsStatsConversionsGoalRevenue> revenue) {
    this.revenue = revenue;
  }


  /**
   * Return true if this AnalyticsStatsConversionsGoal object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AnalyticsStatsConversionsGoal analyticsStatsConversionsGoal = (AnalyticsStatsConversionsGoal) o;
    return Objects.equals(this.goalId, analyticsStatsConversionsGoal.goalId) &&
        Objects.equals(this.name, analyticsStatsConversionsGoal.name) &&
        Objects.equals(this.conversions, analyticsStatsConversionsGoal.conversions) &&
        Objects.equals(this.conversionRatePercent, analyticsStatsConversionsGoal.conversionRatePercent) &&
        Objects.equals(this.revenue, analyticsStatsConversionsGoal.revenue);
  }

  @Override
  public int hashCode() {
    return Objects.hash(goalId, name, conversions, conversionRatePercent, revenue);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AnalyticsStatsConversionsGoal {\n");
    sb.append("    goalId: ").append(toIndentedString(goalId)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    conversions: ").append(toIndentedString(conversions)).append("\n");
    sb.append("    conversionRatePercent: ").append(toIndentedString(conversionRatePercent)).append("\n");
    sb.append("    revenue: ").append(toIndentedString(revenue)).append("\n");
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

    // add `goalId` to the URL query string
    if (getGoalId() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sgoalId%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getGoalId()))));
    }

    // add `name` to the URL query string
    if (getName() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sname%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getName()))));
    }

    // add `conversions` to the URL query string
    if (getConversions() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sconversions%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getConversions()))));
    }

    // add `conversionRatePercent` to the URL query string
    if (getConversionRatePercent() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sconversionRatePercent%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getConversionRatePercent()))));
    }

    // add `revenue` to the URL query string
    if (getRevenue() != null) {
      for (int i = 0; i < getRevenue().size(); i++) {
        if (getRevenue().get(i) != null) {
          joiner.add(getRevenue().get(i).toUrlQueryString(String.format(java.util.Locale.ROOT, "%srevenue%s%s", prefix, suffix,
          "".equals(suffix) ? "" : String.format(java.util.Locale.ROOT, "%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    return joiner.toString();
  }
}

