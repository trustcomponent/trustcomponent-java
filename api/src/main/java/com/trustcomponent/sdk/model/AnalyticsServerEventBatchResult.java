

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
import com.trustcomponent.sdk.model.AnalyticsServerEventBatchResultDropped;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * AnalyticsServerEventBatchResult
 */
@JsonPropertyOrder({
  AnalyticsServerEventBatchResult.JSON_PROPERTY_ACCEPTED,
  AnalyticsServerEventBatchResult.JSON_PROPERTY_DROPPED
})

public class AnalyticsServerEventBatchResult {
  public static final String JSON_PROPERTY_ACCEPTED = "accepted";
  
  private Integer accepted;

  public static final String JSON_PROPERTY_DROPPED = "dropped";
  
  private List<AnalyticsServerEventBatchResultDropped> dropped = new ArrayList<>();

  public AnalyticsServerEventBatchResult() { 
  }

  public AnalyticsServerEventBatchResult accepted(Integer accepted) {
    this.accepted = accepted;
    return this;
  }

  /**
   * Events written
   * @return accepted
   */
  
  @JsonProperty(value = JSON_PROPERTY_ACCEPTED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Integer getAccepted() {
    return accepted;
  }


  @JsonProperty(value = JSON_PROPERTY_ACCEPTED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setAccepted(Integer accepted) {
    this.accepted = accepted;
  }


  public AnalyticsServerEventBatchResult dropped(List<AnalyticsServerEventBatchResultDropped> dropped) {
    this.dropped = dropped;
    return this;
  }

  public AnalyticsServerEventBatchResult addDroppedItem(AnalyticsServerEventBatchResultDropped droppedItem) {
    if (this.dropped == null) {
      this.dropped = new ArrayList<>();
    }
    this.dropped.add(droppedItem);
    return this;
  }

  /**
   * Events dropped, one entry per reason that occurred in the batch
   * @return dropped
   */
  
  @JsonProperty(value = JSON_PROPERTY_DROPPED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<AnalyticsServerEventBatchResultDropped> getDropped() {
    return dropped;
  }


  @JsonProperty(value = JSON_PROPERTY_DROPPED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setDropped(List<AnalyticsServerEventBatchResultDropped> dropped) {
    this.dropped = dropped;
  }


  /**
   * Return true if this AnalyticsServerEventBatchResult object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AnalyticsServerEventBatchResult analyticsServerEventBatchResult = (AnalyticsServerEventBatchResult) o;
    return Objects.equals(this.accepted, analyticsServerEventBatchResult.accepted) &&
        Objects.equals(this.dropped, analyticsServerEventBatchResult.dropped);
  }

  @Override
  public int hashCode() {
    return Objects.hash(accepted, dropped);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AnalyticsServerEventBatchResult {\n");
    sb.append("    accepted: ").append(toIndentedString(accepted)).append("\n");
    sb.append("    dropped: ").append(toIndentedString(dropped)).append("\n");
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

    // add `accepted` to the URL query string
    if (getAccepted() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%saccepted%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getAccepted()))));
    }

    // add `dropped` to the URL query string
    if (getDropped() != null) {
      for (int i = 0; i < getDropped().size(); i++) {
        if (getDropped().get(i) != null) {
          joiner.add(getDropped().get(i).toUrlQueryString(String.format(java.util.Locale.ROOT, "%sdropped%s%s", prefix, suffix,
          "".equals(suffix) ? "" : String.format(java.util.Locale.ROOT, "%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    return joiner.toString();
  }
}

