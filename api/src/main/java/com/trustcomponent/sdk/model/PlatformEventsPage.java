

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
import com.trustcomponent.sdk.model.PlatformEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * One page of audit log events
 */
@JsonPropertyOrder({
  PlatformEventsPage.JSON_PROPERTY_FROM,
  PlatformEventsPage.JSON_PROPERTY_TO,
  PlatformEventsPage.JSON_PROPERTY_CONTENT,
  PlatformEventsPage.JSON_PROPERTY_PAGE,
  PlatformEventsPage.JSON_PROPERTY_PAGE_SIZE,
  PlatformEventsPage.JSON_PROPERTY_TOTAL_ELEMENTS,
  PlatformEventsPage.JSON_PROPERTY_NEXT_CURSOR
})

public class PlatformEventsPage {
  public static final String JSON_PROPERTY_FROM = "from";
  
  private String from;

  public static final String JSON_PROPERTY_TO = "to";
  
  private String to;

  public static final String JSON_PROPERTY_CONTENT = "content";
  
  private List<PlatformEvent> content = new ArrayList<>();

  public static final String JSON_PROPERTY_PAGE = "page";
  
  private Integer page;

  public static final String JSON_PROPERTY_PAGE_SIZE = "pageSize";
  
  private Integer pageSize;

  public static final String JSON_PROPERTY_TOTAL_ELEMENTS = "totalElements";
  
  private Long totalElements;

  public static final String JSON_PROPERTY_NEXT_CURSOR = "nextCursor";
  
  private String nextCursor;

  public PlatformEventsPage() { 
  }

  public PlatformEventsPage from(String from) {
    this.from = from;
    return this;
  }

  /**
   * Start of the requested time range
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


  public PlatformEventsPage to(String to) {
    this.to = to;
    return this;
  }

  /**
   * End of the requested time range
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


  public PlatformEventsPage content(List<PlatformEvent> content) {
    this.content = content;
    return this;
  }

  public PlatformEventsPage addContentItem(PlatformEvent contentItem) {
    if (this.content == null) {
      this.content = new ArrayList<>();
    }
    this.content.add(contentItem);
    return this;
  }

  /**
   * Events of this page, newest first
   * @return content
   */
  
  @JsonProperty(value = JSON_PROPERTY_CONTENT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<PlatformEvent> getContent() {
    return content;
  }


  @JsonProperty(value = JSON_PROPERTY_CONTENT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setContent(List<PlatformEvent> content) {
    this.content = content;
  }


  public PlatformEventsPage page(Integer page) {
    this.page = page;
    return this;
  }

  /**
   * Zero-based index of this page
   * @return page
   */
  
  @JsonProperty(value = JSON_PROPERTY_PAGE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Integer getPage() {
    return page;
  }


  @JsonProperty(value = JSON_PROPERTY_PAGE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setPage(Integer page) {
    this.page = page;
  }


  public PlatformEventsPage pageSize(Integer pageSize) {
    this.pageSize = pageSize;
    return this;
  }

  /**
   * Requested number of entries per page
   * @return pageSize
   */
  
  @JsonProperty(value = JSON_PROPERTY_PAGE_SIZE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Integer getPageSize() {
    return pageSize;
  }


  @JsonProperty(value = JSON_PROPERTY_PAGE_SIZE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setPageSize(Integer pageSize) {
    this.pageSize = pageSize;
  }


  public PlatformEventsPage totalElements(Long totalElements) {
    this.totalElements = totalElements;
    return this;
  }

  /**
   * Number of events in the whole time range
   * @return totalElements
   */
  
  @JsonProperty(value = JSON_PROPERTY_TOTAL_ELEMENTS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getTotalElements() {
    return totalElements;
  }


  @JsonProperty(value = JSON_PROPERTY_TOTAL_ELEMENTS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setTotalElements(Long totalElements) {
    this.totalElements = totalElements;
  }


  public PlatformEventsPage nextCursor(String nextCursor) {
    this.nextCursor = nextCursor;
    return this;
  }

  /**
   * Pass as &#x60;cursor&#x60; to read the next page; null when this page is the last one
   * @return nextCursor
   */
  
  @JsonProperty(value = JSON_PROPERTY_NEXT_CURSOR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getNextCursor() {
    return nextCursor;
  }


  @JsonProperty(value = JSON_PROPERTY_NEXT_CURSOR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setNextCursor(String nextCursor) {
    this.nextCursor = nextCursor;
  }


  /**
   * Return true if this PlatformEventsPage object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PlatformEventsPage platformEventsPage = (PlatformEventsPage) o;
    return Objects.equals(this.from, platformEventsPage.from) &&
        Objects.equals(this.to, platformEventsPage.to) &&
        Objects.equals(this.content, platformEventsPage.content) &&
        Objects.equals(this.page, platformEventsPage.page) &&
        Objects.equals(this.pageSize, platformEventsPage.pageSize) &&
        Objects.equals(this.totalElements, platformEventsPage.totalElements) &&
        Objects.equals(this.nextCursor, platformEventsPage.nextCursor);
  }

  @Override
  public int hashCode() {
    return Objects.hash(from, to, content, page, pageSize, totalElements, nextCursor);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PlatformEventsPage {\n");
    sb.append("    from: ").append(toIndentedString(from)).append("\n");
    sb.append("    to: ").append(toIndentedString(to)).append("\n");
    sb.append("    content: ").append(toIndentedString(content)).append("\n");
    sb.append("    page: ").append(toIndentedString(page)).append("\n");
    sb.append("    pageSize: ").append(toIndentedString(pageSize)).append("\n");
    sb.append("    totalElements: ").append(toIndentedString(totalElements)).append("\n");
    sb.append("    nextCursor: ").append(toIndentedString(nextCursor)).append("\n");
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

    // add `content` to the URL query string
    if (getContent() != null) {
      for (int i = 0; i < getContent().size(); i++) {
        if (getContent().get(i) != null) {
          joiner.add(getContent().get(i).toUrlQueryString(String.format(java.util.Locale.ROOT, "%scontent%s%s", prefix, suffix,
          "".equals(suffix) ? "" : String.format(java.util.Locale.ROOT, "%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    // add `page` to the URL query string
    if (getPage() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%spage%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getPage()))));
    }

    // add `pageSize` to the URL query string
    if (getPageSize() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%spageSize%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getPageSize()))));
    }

    // add `totalElements` to the URL query string
    if (getTotalElements() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%stotalElements%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getTotalElements()))));
    }

    // add `nextCursor` to the URL query string
    if (getNextCursor() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%snextCursor%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getNextCursor()))));
    }

    return joiner.toString();
  }
}

