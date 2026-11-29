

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
import com.trustcomponent.sdk.model.AnalyticsStatsConversionsGoal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * Conversions of every goal in a range
 */
@JsonPropertyOrder({
  AnalyticsStatsConversions.JSON_PROPERTY_FROM,
  AnalyticsStatsConversions.JSON_PROPERTY_TO,
  AnalyticsStatsConversions.JSON_PROPERTY_SESSIONS,
  AnalyticsStatsConversions.JSON_PROPERTY_GOALS
})

public class AnalyticsStatsConversions {
  public static final String JSON_PROPERTY_FROM = "from";
  
  private String from;

  public static final String JSON_PROPERTY_TO = "to";
  
  private String to;

  public static final String JSON_PROPERTY_SESSIONS = "sessions";
  
  private Long sessions;

  public static final String JSON_PROPERTY_GOALS = "goals";
  
  private List<AnalyticsStatsConversionsGoal> goals = new ArrayList<>();

  public AnalyticsStatsConversions() { 
  }

  public AnalyticsStatsConversions from(String from) {
    this.from = from;
    return this;
  }

  /**
   * Start of the range
   * @return from
   */
  
  @JsonProperty(value = JSON_PROPERTY_FROM, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getFrom() {
    return from;
  }


  @JsonProperty(value = JSON_PROPERTY_FROM, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setFrom(String from) {
    this.from = from;
  }


  public AnalyticsStatsConversions to(String to) {
    this.to = to;
    return this;
  }

  /**
   * End of the range
   * @return to
   */
  
  @JsonProperty(value = JSON_PROPERTY_TO, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getTo() {
    return to;
  }


  @JsonProperty(value = JSON_PROPERTY_TO, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setTo(String to) {
    this.to = to;
  }


  public AnalyticsStatsConversions sessions(Long sessions) {
    this.sessions = sessions;
    return this;
  }

  /**
   * Sessions with at least one browser event in the range, the base of every conversion rate
   * @return sessions
   */
  
  @JsonProperty(value = JSON_PROPERTY_SESSIONS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getSessions() {
    return sessions;
  }


  @JsonProperty(value = JSON_PROPERTY_SESSIONS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setSessions(Long sessions) {
    this.sessions = sessions;
  }


  public AnalyticsStatsConversions goals(List<AnalyticsStatsConversionsGoal> goals) {
    this.goals = goals;
    return this;
  }

  public AnalyticsStatsConversions addGoalsItem(AnalyticsStatsConversionsGoal goalsItem) {
    if (this.goals == null) {
      this.goals = new ArrayList<>();
    }
    this.goals.add(goalsItem);
    return this;
  }

  /**
   * One row per goal of the website
   * @return goals
   */
  
  @JsonProperty(value = JSON_PROPERTY_GOALS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<AnalyticsStatsConversionsGoal> getGoals() {
    return goals;
  }


  @JsonProperty(value = JSON_PROPERTY_GOALS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setGoals(List<AnalyticsStatsConversionsGoal> goals) {
    this.goals = goals;
  }


  /**
   * Return true if this AnalyticsStatsConversions object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AnalyticsStatsConversions analyticsStatsConversions = (AnalyticsStatsConversions) o;
    return Objects.equals(this.from, analyticsStatsConversions.from) &&
        Objects.equals(this.to, analyticsStatsConversions.to) &&
        Objects.equals(this.sessions, analyticsStatsConversions.sessions) &&
        Objects.equals(this.goals, analyticsStatsConversions.goals);
  }

  @Override
  public int hashCode() {
    return Objects.hash(from, to, sessions, goals);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AnalyticsStatsConversions {\n");
    sb.append("    from: ").append(toIndentedString(from)).append("\n");
    sb.append("    to: ").append(toIndentedString(to)).append("\n");
    sb.append("    sessions: ").append(toIndentedString(sessions)).append("\n");
    sb.append("    goals: ").append(toIndentedString(goals)).append("\n");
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

    // add `from` to the URL query string
    if (getFrom() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sfrom%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getFrom()))));
    }

    // add `to` to the URL query string
    if (getTo() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sto%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getTo()))));
    }

    // add `sessions` to the URL query string
    if (getSessions() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%ssessions%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getSessions()))));
    }

    // add `goals` to the URL query string
    if (getGoals() != null) {
      for (int i = 0; i < getGoals().size(); i++) {
        if (getGoals().get(i) != null) {
          joiner.add(getGoals().get(i).toUrlQueryString(String.format(java.util.Locale.ROOT, "%sgoals%s%s", prefix, suffix,
          "".equals(suffix) ? "" : String.format(java.util.Locale.ROOT, "%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    return joiner.toString();
  }
}

