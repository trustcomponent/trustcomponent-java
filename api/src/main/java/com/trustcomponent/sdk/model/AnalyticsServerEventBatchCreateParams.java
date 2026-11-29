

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
import com.trustcomponent.sdk.model.AnalyticsServerEventBatchEventCreateParams;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * AnalyticsServerEventBatchCreateParams
 */
@JsonPropertyOrder({
  AnalyticsServerEventBatchCreateParams.JSON_PROPERTY_WEBSITE_ID,
  AnalyticsServerEventBatchCreateParams.JSON_PROPERTY_SENT_AT,
  AnalyticsServerEventBatchCreateParams.JSON_PROPERTY_HAS_CONSENT,
  AnalyticsServerEventBatchCreateParams.JSON_PROPERTY_RELEASE,
  AnalyticsServerEventBatchCreateParams.JSON_PROPERTY_EVENTS
})

public class AnalyticsServerEventBatchCreateParams {
  public static final String JSON_PROPERTY_WEBSITE_ID = "websiteId";
  
  private UUID websiteId;

  public static final String JSON_PROPERTY_SENT_AT = "sentAt";
  
  private String sentAt;

  public static final String JSON_PROPERTY_HAS_CONSENT = "hasConsent";
  
  private Boolean hasConsent;

  public static final String JSON_PROPERTY_RELEASE = "release";
  
  private String release;

  public static final String JSON_PROPERTY_EVENTS = "events";
  
  private List<AnalyticsServerEventBatchEventCreateParams> events = new ArrayList<>();

  public AnalyticsServerEventBatchCreateParams() { 
  }

  public AnalyticsServerEventBatchCreateParams websiteId(UUID websiteId) {
    this.websiteId = websiteId;
    return this;
  }

  /**
   * Id of the website the events belong to, shown in the website settings next to the site key
   * @return websiteId
   */
  
  @JsonProperty(value = JSON_PROPERTY_WEBSITE_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getWebsiteId() {
    return websiteId;
  }


  @JsonProperty(value = JSON_PROPERTY_WEBSITE_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setWebsiteId(UUID websiteId) {
    this.websiteId = websiteId;
  }


  public AnalyticsServerEventBatchCreateParams sentAt(String sentAt) {
    this.sentAt = sentAt;
    return this;
  }

  /**
   * When the backend sent the batch, used to correct clock drift of the sending server
   * @return sentAt
   */
  
  @JsonProperty(value = JSON_PROPERTY_SENT_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getSentAt() {
    return sentAt;
  }


  @JsonProperty(value = JSON_PROPERTY_SENT_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setSentAt(String sentAt) {
    this.sentAt = sentAt;
  }


  public AnalyticsServerEventBatchCreateParams hasConsent(Boolean hasConsent) {
    this.hasConsent = hasConsent;
    return this;
  }

  /**
   * Whether the end users consented, as the operator&#39;s own consent records say. Applies to every event that does not carry its own hasConsent; plan and website settings decide what is stored with and without it
   * @return hasConsent
   */
  
  @JsonProperty(value = JSON_PROPERTY_HAS_CONSENT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getHasConsent() {
    return hasConsent;
  }


  @JsonProperty(value = JSON_PROPERTY_HAS_CONSENT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setHasConsent(Boolean hasConsent) {
    this.hasConsent = hasConsent;
  }


  public AnalyticsServerEventBatchCreateParams release(String release) {
    this.release = release;
    return this;
  }

  /**
   * Version of the backend, so errors can be compared between releases
   * @return release
   */
  
  @JsonProperty(value = JSON_PROPERTY_RELEASE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getRelease() {
    return release;
  }


  @JsonProperty(value = JSON_PROPERTY_RELEASE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setRelease(String release) {
    this.release = release;
  }


  public AnalyticsServerEventBatchCreateParams events(List<AnalyticsServerEventBatchEventCreateParams> events) {
    this.events = events;
    return this;
  }

  public AnalyticsServerEventBatchCreateParams addEventsItem(AnalyticsServerEventBatchEventCreateParams eventsItem) {
    if (this.events == null) {
      this.events = new ArrayList<>();
    }
    this.events.add(eventsItem);
    return this;
  }

  /**
   * Events in the order they happened, at most 50 per batch
   * @return events
   */
  
  @JsonProperty(value = JSON_PROPERTY_EVENTS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<AnalyticsServerEventBatchEventCreateParams> getEvents() {
    return events;
  }


  @JsonProperty(value = JSON_PROPERTY_EVENTS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setEvents(List<AnalyticsServerEventBatchEventCreateParams> events) {
    this.events = events;
  }


  /**
   * Return true if this AnalyticsServerEventBatchCreateParams object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AnalyticsServerEventBatchCreateParams analyticsServerEventBatchCreateParams = (AnalyticsServerEventBatchCreateParams) o;
    return Objects.equals(this.websiteId, analyticsServerEventBatchCreateParams.websiteId) &&
        Objects.equals(this.sentAt, analyticsServerEventBatchCreateParams.sentAt) &&
        Objects.equals(this.hasConsent, analyticsServerEventBatchCreateParams.hasConsent) &&
        Objects.equals(this.release, analyticsServerEventBatchCreateParams.release) &&
        Objects.equals(this.events, analyticsServerEventBatchCreateParams.events);
  }

  @Override
  public int hashCode() {
    return Objects.hash(websiteId, sentAt, hasConsent, release, events);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AnalyticsServerEventBatchCreateParams {\n");
    sb.append("    websiteId: ").append(toIndentedString(websiteId)).append("\n");
    sb.append("    sentAt: ").append(toIndentedString(sentAt)).append("\n");
    sb.append("    hasConsent: ").append(toIndentedString(hasConsent)).append("\n");
    sb.append("    release: ").append(toIndentedString(release)).append("\n");
    sb.append("    events: ").append(toIndentedString(events)).append("\n");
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

    // add `websiteId` to the URL query string
    if (getWebsiteId() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%swebsiteId%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getWebsiteId()))));
    }

    // add `sentAt` to the URL query string
    if (getSentAt() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%ssentAt%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getSentAt()))));
    }

    // add `hasConsent` to the URL query string
    if (getHasConsent() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%shasConsent%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getHasConsent()))));
    }

    // add `release` to the URL query string
    if (getRelease() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%srelease%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getRelease()))));
    }

    // add `events` to the URL query string
    if (getEvents() != null) {
      for (int i = 0; i < getEvents().size(); i++) {
        if (getEvents().get(i) != null) {
          joiner.add(getEvents().get(i).toUrlQueryString(String.format(java.util.Locale.ROOT, "%sevents%s%s", prefix, suffix,
          "".equals(suffix) ? "" : String.format(java.util.Locale.ROOT, "%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    return joiner.toString();
  }
}

