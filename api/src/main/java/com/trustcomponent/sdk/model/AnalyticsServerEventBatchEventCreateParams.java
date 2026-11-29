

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
import com.trustcomponent.sdk.model.AnalyticsEventCategoryEnum;
import com.trustcomponent.sdk.model.AnalyticsServerEventBatchEventCommerceCreateParams;
import com.trustcomponent.sdk.model.AnalyticsServerEventBatchEventErrorCreateParams;
import com.trustcomponent.sdk.model.AnalyticsServerEventBatchEventRefundCreateParams;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * One event of any name, or one of the reserved &#x60;identify&#x60;, &#x60;purchase&#x60;, &#x60;refund&#x60; and &#x60;error&#x60;; a &#x60;purchase&#x60; needs the &#x60;commerce&#x60; block, a &#x60;refund&#x60; the &#x60;refund&#x60; block and every event of category ERRORS the &#x60;error&#x60; block
 */
@JsonPropertyOrder({
  AnalyticsServerEventBatchEventCreateParams.JSON_PROPERTY_ID,
  AnalyticsServerEventBatchEventCreateParams.JSON_PROPERTY_OCCURRED_AT,
  AnalyticsServerEventBatchEventCreateParams.JSON_PROPERTY_NAME,
  AnalyticsServerEventBatchEventCreateParams.JSON_PROPERTY_CATEGORY,
  AnalyticsServerEventBatchEventCreateParams.JSON_PROPERTY_PAGE_VIEW_ID,
  AnalyticsServerEventBatchEventCreateParams.JSON_PROPERTY_USER_ID,
  AnalyticsServerEventBatchEventCreateParams.JSON_PROPERTY_URL,
  AnalyticsServerEventBatchEventCreateParams.JSON_PROPERTY_PAGE_PATTERN,
  AnalyticsServerEventBatchEventCreateParams.JSON_PROPERTY_IP_ADDRESS,
  AnalyticsServerEventBatchEventCreateParams.JSON_PROPERTY_USER_AGENT,
  AnalyticsServerEventBatchEventCreateParams.JSON_PROPERTY_HAS_CONSENT,
  AnalyticsServerEventBatchEventCreateParams.JSON_PROPERTY_PROPERTIES,
  AnalyticsServerEventBatchEventCreateParams.JSON_PROPERTY_COMMERCE,
  AnalyticsServerEventBatchEventCreateParams.JSON_PROPERTY_REFUND,
  AnalyticsServerEventBatchEventCreateParams.JSON_PROPERTY_ERROR
})

public class AnalyticsServerEventBatchEventCreateParams {
  public static final String JSON_PROPERTY_ID = "id";
  
  private String id;

  public static final String JSON_PROPERTY_OCCURRED_AT = "occurredAt";
  
  private String occurredAt;

  public static final String JSON_PROPERTY_NAME = "name";
  
  private String name;

  public static final String JSON_PROPERTY_CATEGORY = "category";
  
  private AnalyticsEventCategoryEnum category;

  public static final String JSON_PROPERTY_PAGE_VIEW_ID = "pageViewId";
  
  private UUID pageViewId;

  public static final String JSON_PROPERTY_USER_ID = "userId";
  
  private String userId;

  public static final String JSON_PROPERTY_URL = "url";
  
  private String url;

  public static final String JSON_PROPERTY_PAGE_PATTERN = "pagePattern";
  
  private String pagePattern;

  public static final String JSON_PROPERTY_IP_ADDRESS = "ipAddress";
  
  private String ipAddress;

  public static final String JSON_PROPERTY_USER_AGENT = "userAgent";
  
  private String userAgent;

  public static final String JSON_PROPERTY_HAS_CONSENT = "hasConsent";
  
  private Boolean hasConsent;

  public static final String JSON_PROPERTY_PROPERTIES = "properties";
  
  private Map<String, String> properties = new HashMap<>();

  public static final String JSON_PROPERTY_COMMERCE = "commerce";
  
  private AnalyticsServerEventBatchEventCommerceCreateParams commerce;

  public static final String JSON_PROPERTY_REFUND = "refund";
  
  private AnalyticsServerEventBatchEventRefundCreateParams refund;

  public static final String JSON_PROPERTY_ERROR = "error";
  
  private AnalyticsServerEventBatchEventErrorCreateParams error;

  public AnalyticsServerEventBatchEventCreateParams() { 
  }

  public AnalyticsServerEventBatchEventCreateParams id(String id) {
    this.id = id;
    return this;
  }

  /**
   * Stable id of the event, unique within the website and compared exactly. A UUID, or the id the event already has in your system (an order id, the id of a payment provider&#39;s refund or webhook event); a retried batch and a webhook delivered twice then never create a second copy
   * @return id
   */
  
  @JsonProperty(value = JSON_PROPERTY_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getId() {
    return id;
  }


  @JsonProperty(value = JSON_PROPERTY_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setId(String id) {
    this.id = id;
  }


  public AnalyticsServerEventBatchEventCreateParams occurredAt(String occurredAt) {
    this.occurredAt = occurredAt;
    return this;
  }

  /**
   * When the event happened; events older than 48 hours are dropped as stale, and a time ahead of the server is stored as the time of receipt
   * @return occurredAt
   */
  
  @JsonProperty(value = JSON_PROPERTY_OCCURRED_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getOccurredAt() {
    return occurredAt;
  }


  @JsonProperty(value = JSON_PROPERTY_OCCURRED_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setOccurredAt(String occurredAt) {
    this.occurredAt = occurredAt;
  }


  public AnalyticsServerEventBatchEventCreateParams name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Event name; &#x60;identify&#x60;, &#x60;purchase&#x60;, &#x60;refund&#x60; and &#x60;error&#x60; are reserved, &#x60;pageview&#x60; and &#x60;pageleave&#x60; are browser-only and dropped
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


  public AnalyticsServerEventBatchEventCreateParams category(AnalyticsEventCategoryEnum category) {
    this.category = category;
    return this;
  }

  /**
   * Get category
   * @return category
   */
  
  @JsonProperty(value = JSON_PROPERTY_CATEGORY, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public AnalyticsEventCategoryEnum getCategory() {
    return category;
  }


  @JsonProperty(value = JSON_PROPERTY_CATEGORY, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setCategory(AnalyticsEventCategoryEnum category) {
    this.category = category;
  }


  public AnalyticsServerEventBatchEventCreateParams pageViewId(UUID pageViewId) {
    this.pageViewId = pageViewId;
    return this;
  }

  /**
   * Page load of the browser the event belongs to, when the backend knows it (the SDK exposes it through getPageViewId()); the event then joins the visit of that page load. Without it the event joins the latest session of the userId within 30 minutes or opens a server session without a page
   * @return pageViewId
   */
  
  @JsonProperty(value = JSON_PROPERTY_PAGE_VIEW_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UUID getPageViewId() {
    return pageViewId;
  }


  @JsonProperty(value = JSON_PROPERTY_PAGE_VIEW_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPageViewId(UUID pageViewId) {
    this.pageViewId = pageViewId;
  }


  public AnalyticsServerEventBatchEventCreateParams userId(String userId) {
    this.userId = userId;
    return this;
  }

  /**
   * Id of the user in the customer&#39;s system; never an e-mail address. Required when pageViewId is absent, except on a &#x60;refund&#x60;, which its order id identifies
   * @return userId
   */
  
  @JsonProperty(value = JSON_PROPERTY_USER_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getUserId() {
    return userId;
  }


  @JsonProperty(value = JSON_PROPERTY_USER_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setUserId(String userId) {
    this.userId = userId;
  }


  public AnalyticsServerEventBatchEventCreateParams url(String url) {
    this.url = url;
    return this;
  }

  /**
   * Page the event relates to, when there is one; the server keeps hostname, path and the query parameters the website&#39;s filter keeps, and reads the campaign parameters. Without it the event counts for no page
   * @return url
   */
  
  @JsonProperty(value = JSON_PROPERTY_URL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getUrl() {
    return url;
  }


  @JsonProperty(value = JSON_PROPERTY_URL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setUrl(String url) {
    this.url = url;
  }


  public AnalyticsServerEventBatchEventCreateParams pagePattern(String pagePattern) {
    this.pagePattern = pagePattern;
    return this;
  }

  /**
   * Route of the page as the website knows it, with its variables written as :name or *, e.g. /orders/:orderId/complete. Groups the page in reports; ignored when it does not match the path of url
   * @return pagePattern
   */
  
  @JsonProperty(value = JSON_PROPERTY_PAGE_PATTERN, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getPagePattern() {
    return pagePattern;
  }


  @JsonProperty(value = JSON_PROPERTY_PAGE_PATTERN, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPagePattern(String pagePattern) {
    this.pagePattern = pagePattern;
  }


  public AnalyticsServerEventBatchEventCreateParams ipAddress(String ipAddress) {
    this.ipAddress = ipAddress;
    return this;
  }

  /**
   * Address of the end user, used for geo and tracking rules only and never stored; without it the geo stays unknown
   * @return ipAddress
   */
  
  @JsonProperty(value = JSON_PROPERTY_IP_ADDRESS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getIpAddress() {
    return ipAddress;
  }


  @JsonProperty(value = JSON_PROPERTY_IP_ADDRESS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setIpAddress(String ipAddress) {
    this.ipAddress = ipAddress;
  }


  public AnalyticsServerEventBatchEventCreateParams userAgent(String userAgent) {
    this.userAgent = userAgent;
    return this;
  }

  /**
   * User agent of the end user, used for browser and device only and never stored; without it the device stays unknown
   * @return userAgent
   */
  
  @JsonProperty(value = JSON_PROPERTY_USER_AGENT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getUserAgent() {
    return userAgent;
  }


  @JsonProperty(value = JSON_PROPERTY_USER_AGENT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setUserAgent(String userAgent) {
    this.userAgent = userAgent;
  }


  public AnalyticsServerEventBatchEventCreateParams hasConsent(Boolean hasConsent) {
    this.hasConsent = hasConsent;
    return this;
  }

  /**
   * Whether the end user of this event consented. Takes precedence over hasConsent of the batch, which applies when it is left out, so one batch can carry events of users with and without consent
   * @return hasConsent
   */
  
  @JsonProperty(value = JSON_PROPERTY_HAS_CONSENT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getHasConsent() {
    return hasConsent;
  }


  @JsonProperty(value = JSON_PROPERTY_HAS_CONSENT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setHasConsent(Boolean hasConsent) {
    this.hasConsent = hasConsent;
  }


  public AnalyticsServerEventBatchEventCreateParams properties(Map<String, String> properties) {
    this.properties = properties;
    return this;
  }

  public AnalyticsServerEventBatchEventCreateParams putPropertiesItem(String key, String propertiesItem) {
    if (this.properties == null) {
      this.properties = new HashMap<>();
    }
    this.properties.put(key, propertiesItem);
    return this;
  }

  /**
   * Custom properties of the event. The server keeps at most 50 keys of up to 100 characters and cuts values after 500 characters; a key with a control character and a value that is &#x60;null&#x60; are left out; for &#x60;identify&#x60; these are the traits
   * @return properties
   */
  
  @JsonProperty(value = JSON_PROPERTY_PROPERTIES, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Map<String, String> getProperties() {
    return properties;
  }


  @JsonProperty(value = JSON_PROPERTY_PROPERTIES, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setProperties(Map<String, String> properties) {
    this.properties = properties;
  }


  public AnalyticsServerEventBatchEventCreateParams commerce(AnalyticsServerEventBatchEventCommerceCreateParams commerce) {
    this.commerce = commerce;
    return this;
  }

  /**
   * Get commerce
   * @return commerce
   */
  
  @JsonProperty(value = JSON_PROPERTY_COMMERCE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public AnalyticsServerEventBatchEventCommerceCreateParams getCommerce() {
    return commerce;
  }


  @JsonProperty(value = JSON_PROPERTY_COMMERCE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setCommerce(AnalyticsServerEventBatchEventCommerceCreateParams commerce) {
    this.commerce = commerce;
  }


  public AnalyticsServerEventBatchEventCreateParams refund(AnalyticsServerEventBatchEventRefundCreateParams refund) {
    this.refund = refund;
    return this;
  }

  /**
   * Get refund
   * @return refund
   */
  
  @JsonProperty(value = JSON_PROPERTY_REFUND, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public AnalyticsServerEventBatchEventRefundCreateParams getRefund() {
    return refund;
  }


  @JsonProperty(value = JSON_PROPERTY_REFUND, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setRefund(AnalyticsServerEventBatchEventRefundCreateParams refund) {
    this.refund = refund;
  }


  public AnalyticsServerEventBatchEventCreateParams error(AnalyticsServerEventBatchEventErrorCreateParams error) {
    this.error = error;
    return this;
  }

  /**
   * Get error
   * @return error
   */
  
  @JsonProperty(value = JSON_PROPERTY_ERROR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public AnalyticsServerEventBatchEventErrorCreateParams getError() {
    return error;
  }


  @JsonProperty(value = JSON_PROPERTY_ERROR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setError(AnalyticsServerEventBatchEventErrorCreateParams error) {
    this.error = error;
  }


  /**
   * Return true if this AnalyticsServerEventBatchEventCreateParams object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AnalyticsServerEventBatchEventCreateParams analyticsServerEventBatchEventCreateParams = (AnalyticsServerEventBatchEventCreateParams) o;
    return Objects.equals(this.id, analyticsServerEventBatchEventCreateParams.id) &&
        Objects.equals(this.occurredAt, analyticsServerEventBatchEventCreateParams.occurredAt) &&
        Objects.equals(this.name, analyticsServerEventBatchEventCreateParams.name) &&
        Objects.equals(this.category, analyticsServerEventBatchEventCreateParams.category) &&
        Objects.equals(this.pageViewId, analyticsServerEventBatchEventCreateParams.pageViewId) &&
        Objects.equals(this.userId, analyticsServerEventBatchEventCreateParams.userId) &&
        Objects.equals(this.url, analyticsServerEventBatchEventCreateParams.url) &&
        Objects.equals(this.pagePattern, analyticsServerEventBatchEventCreateParams.pagePattern) &&
        Objects.equals(this.ipAddress, analyticsServerEventBatchEventCreateParams.ipAddress) &&
        Objects.equals(this.userAgent, analyticsServerEventBatchEventCreateParams.userAgent) &&
        Objects.equals(this.hasConsent, analyticsServerEventBatchEventCreateParams.hasConsent) &&
        Objects.equals(this.properties, analyticsServerEventBatchEventCreateParams.properties) &&
        Objects.equals(this.commerce, analyticsServerEventBatchEventCreateParams.commerce) &&
        Objects.equals(this.refund, analyticsServerEventBatchEventCreateParams.refund) &&
        Objects.equals(this.error, analyticsServerEventBatchEventCreateParams.error);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, occurredAt, name, category, pageViewId, userId, url, pagePattern, ipAddress, userAgent, hasConsent, properties, commerce, refund, error);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AnalyticsServerEventBatchEventCreateParams {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    occurredAt: ").append(toIndentedString(occurredAt)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    category: ").append(toIndentedString(category)).append("\n");
    sb.append("    pageViewId: ").append(toIndentedString(pageViewId)).append("\n");
    sb.append("    userId: ").append(toIndentedString(userId)).append("\n");
    sb.append("    url: ").append(toIndentedString(url)).append("\n");
    sb.append("    pagePattern: ").append(toIndentedString(pagePattern)).append("\n");
    sb.append("    ipAddress: ").append(toIndentedString(ipAddress)).append("\n");
    sb.append("    userAgent: ").append(toIndentedString(userAgent)).append("\n");
    sb.append("    hasConsent: ").append(toIndentedString(hasConsent)).append("\n");
    sb.append("    properties: ").append(toIndentedString(properties)).append("\n");
    sb.append("    commerce: ").append(toIndentedString(commerce)).append("\n");
    sb.append("    refund: ").append(toIndentedString(refund)).append("\n");
    sb.append("    error: ").append(toIndentedString(error)).append("\n");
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

    // add `id` to the URL query string
    if (getId() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sid%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getId()))));
    }

    // add `occurredAt` to the URL query string
    if (getOccurredAt() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%soccurredAt%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getOccurredAt()))));
    }

    // add `name` to the URL query string
    if (getName() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sname%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getName()))));
    }

    // add `category` to the URL query string
    if (getCategory() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%scategory%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getCategory()))));
    }

    // add `pageViewId` to the URL query string
    if (getPageViewId() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%spageViewId%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getPageViewId()))));
    }

    // add `userId` to the URL query string
    if (getUserId() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%suserId%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getUserId()))));
    }

    // add `url` to the URL query string
    if (getUrl() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%surl%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getUrl()))));
    }

    // add `pagePattern` to the URL query string
    if (getPagePattern() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%spagePattern%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getPagePattern()))));
    }

    // add `ipAddress` to the URL query string
    if (getIpAddress() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sipAddress%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getIpAddress()))));
    }

    // add `userAgent` to the URL query string
    if (getUserAgent() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%suserAgent%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getUserAgent()))));
    }

    // add `hasConsent` to the URL query string
    if (getHasConsent() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%shasConsent%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getHasConsent()))));
    }

    // add `properties` to the URL query string
    if (getProperties() != null) {
      for (String _key : getProperties().keySet()) {
        joiner.add(String.format(java.util.Locale.ROOT, "%sproperties%s%s=%s", prefix, suffix,
            "".equals(suffix) ? "" : String.format(java.util.Locale.ROOT, "%s%d%s", containerPrefix, _key, containerSuffix),
            getProperties().get(_key), ApiClient.urlEncode(ApiClient.valueToString(getProperties().get(_key)))));
      }
    }

    // add `commerce` to the URL query string
    if (getCommerce() != null) {
      joiner.add(getCommerce().toUrlQueryString(prefix + "commerce" + suffix));
    }

    // add `refund` to the URL query string
    if (getRefund() != null) {
      joiner.add(getRefund().toUrlQueryString(prefix + "refund" + suffix));
    }

    // add `error` to the URL query string
    if (getError() != null) {
      joiner.add(getError().toUrlQueryString(prefix + "error" + suffix));
    }

    return joiner.toString();
  }
}

