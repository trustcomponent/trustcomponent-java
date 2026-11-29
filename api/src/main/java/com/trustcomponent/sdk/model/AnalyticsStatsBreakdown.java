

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
import com.trustcomponent.sdk.model.AnalyticsStatsBreakdownRow;
import com.trustcomponent.sdk.model.AnalyticsStatsDimensionEnum;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * Key figures split by one dimension
 */
@JsonPropertyOrder({
  AnalyticsStatsBreakdown.JSON_PROPERTY_FROM,
  AnalyticsStatsBreakdown.JSON_PROPERTY_TO,
  AnalyticsStatsBreakdown.JSON_PROPERTY_DIMENSION,
  AnalyticsStatsBreakdown.JSON_PROPERTY_ROWS,
  AnalyticsStatsBreakdown.JSON_PROPERTY_PAGE,
  AnalyticsStatsBreakdown.JSON_PROPERTY_PAGE_SIZE,
  AnalyticsStatsBreakdown.JSON_PROPERTY_TOTAL_ELEMENTS
})

public class AnalyticsStatsBreakdown {
  public static final String JSON_PROPERTY_FROM = "from";
  
  private String from;

  public static final String JSON_PROPERTY_TO = "to";
  
  private String to;

  public static final String JSON_PROPERTY_DIMENSION = "dimension";
  
  private AnalyticsStatsDimensionEnum dimension;

  public static final String JSON_PROPERTY_ROWS = "rows";
  
  private List<AnalyticsStatsBreakdownRow> rows = new ArrayList<>();

  public static final String JSON_PROPERTY_PAGE = "page";
  
  private Integer page;

  public static final String JSON_PROPERTY_PAGE_SIZE = "pageSize";
  
  private Integer pageSize;

  public static final String JSON_PROPERTY_TOTAL_ELEMENTS = "totalElements";
  
  private Long totalElements;

  public AnalyticsStatsBreakdown() { 
  }

  public AnalyticsStatsBreakdown from(String from) {
    this.from = from;
    return this;
  }

  /**
   * Start of the range that was used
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


  public AnalyticsStatsBreakdown to(String to) {
    this.to = to;
    return this;
  }

  /**
   * End of the range that was used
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


  public AnalyticsStatsBreakdown dimension(AnalyticsStatsDimensionEnum dimension) {
    this.dimension = dimension;
    return this;
  }

  /**
   * Get dimension
   * @return dimension
   */
  
  @JsonProperty(value = JSON_PROPERTY_DIMENSION, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public AnalyticsStatsDimensionEnum getDimension() {
    return dimension;
  }


  @JsonProperty(value = JSON_PROPERTY_DIMENSION, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setDimension(AnalyticsStatsDimensionEnum dimension) {
    this.dimension = dimension;
  }


  public AnalyticsStatsBreakdown rows(List<AnalyticsStatsBreakdownRow> rows) {
    this.rows = rows;
    return this;
  }

  public AnalyticsStatsBreakdown addRowsItem(AnalyticsStatsBreakdownRow rowsItem) {
    if (this.rows == null) {
      this.rows = new ArrayList<>();
    }
    this.rows.add(rowsItem);
    return this;
  }

  /**
   * One row per value of the dimension, largest first
   * @return rows
   */
  
  @JsonProperty(value = JSON_PROPERTY_ROWS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<AnalyticsStatsBreakdownRow> getRows() {
    return rows;
  }


  @JsonProperty(value = JSON_PROPERTY_ROWS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setRows(List<AnalyticsStatsBreakdownRow> rows) {
    this.rows = rows;
  }


  public AnalyticsStatsBreakdown page(Integer page) {
    this.page = page;
    return this;
  }

  /**
   * Zero-based page index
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


  public AnalyticsStatsBreakdown pageSize(Integer pageSize) {
    this.pageSize = pageSize;
    return this;
  }

  /**
   * Number of rows per page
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


  public AnalyticsStatsBreakdown totalElements(Long totalElements) {
    this.totalElements = totalElements;
    return this;
  }

  /**
   * Number of values of the dimension in the range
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


  /**
   * Return true if this AnalyticsStatsBreakdown object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AnalyticsStatsBreakdown analyticsStatsBreakdown = (AnalyticsStatsBreakdown) o;
    return Objects.equals(this.from, analyticsStatsBreakdown.from) &&
        Objects.equals(this.to, analyticsStatsBreakdown.to) &&
        Objects.equals(this.dimension, analyticsStatsBreakdown.dimension) &&
        Objects.equals(this.rows, analyticsStatsBreakdown.rows) &&
        Objects.equals(this.page, analyticsStatsBreakdown.page) &&
        Objects.equals(this.pageSize, analyticsStatsBreakdown.pageSize) &&
        Objects.equals(this.totalElements, analyticsStatsBreakdown.totalElements);
  }

  @Override
  public int hashCode() {
    return Objects.hash(from, to, dimension, rows, page, pageSize, totalElements);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AnalyticsStatsBreakdown {\n");
    sb.append("    from: ").append(toIndentedString(from)).append("\n");
    sb.append("    to: ").append(toIndentedString(to)).append("\n");
    sb.append("    dimension: ").append(toIndentedString(dimension)).append("\n");
    sb.append("    rows: ").append(toIndentedString(rows)).append("\n");
    sb.append("    page: ").append(toIndentedString(page)).append("\n");
    sb.append("    pageSize: ").append(toIndentedString(pageSize)).append("\n");
    sb.append("    totalElements: ").append(toIndentedString(totalElements)).append("\n");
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

    // add `dimension` to the URL query string
    if (getDimension() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sdimension%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getDimension()))));
    }

    // add `rows` to the URL query string
    if (getRows() != null) {
      for (int i = 0; i < getRows().size(); i++) {
        if (getRows().get(i) != null) {
          joiner.add(getRows().get(i).toUrlQueryString(String.format(java.util.Locale.ROOT, "%srows%s%s", prefix, suffix,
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

    return joiner.toString();
  }
}

