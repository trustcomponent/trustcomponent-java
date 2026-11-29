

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
 * One line of an order
 */
@JsonPropertyOrder({
  AnalyticsServerEventBatchEventCommerceProductCreateParams.JSON_PROPERTY_PRODUCT_ID,
  AnalyticsServerEventBatchEventCommerceProductCreateParams.JSON_PROPERTY_NAME,
  AnalyticsServerEventBatchEventCommerceProductCreateParams.JSON_PROPERTY_CATEGORY,
  AnalyticsServerEventBatchEventCommerceProductCreateParams.JSON_PROPERTY_QUANTITY,
  AnalyticsServerEventBatchEventCommerceProductCreateParams.JSON_PROPERTY_UNIT_PRICE_MINOR
})

public class AnalyticsServerEventBatchEventCommerceProductCreateParams {
  public static final String JSON_PROPERTY_PRODUCT_ID = "productId";
  
  private String productId;

  public static final String JSON_PROPERTY_NAME = "name";
  
  private String name;

  public static final String JSON_PROPERTY_CATEGORY = "category";
  
  private String category;

  public static final String JSON_PROPERTY_QUANTITY = "quantity";
  
  private Integer quantity;

  public static final String JSON_PROPERTY_UNIT_PRICE_MINOR = "unitPriceMinor";
  
  private Long unitPriceMinor;

  public AnalyticsServerEventBatchEventCommerceProductCreateParams() { 
  }

  public AnalyticsServerEventBatchEventCommerceProductCreateParams productId(String productId) {
    this.productId = productId;
    return this;
  }

  /**
   * Product id or SKU of the shop
   * @return productId
   */
  
  @JsonProperty(value = JSON_PROPERTY_PRODUCT_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getProductId() {
    return productId;
  }


  @JsonProperty(value = JSON_PROPERTY_PRODUCT_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setProductId(String productId) {
    this.productId = productId;
  }


  public AnalyticsServerEventBatchEventCommerceProductCreateParams name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Product name as the shop shows it
   * @return name
   */
  
  @JsonProperty(value = JSON_PROPERTY_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getName() {
    return name;
  }


  @JsonProperty(value = JSON_PROPERTY_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setName(String name) {
    this.name = name;
  }


  public AnalyticsServerEventBatchEventCommerceProductCreateParams category(String category) {
    this.category = category;
    return this;
  }

  /**
   * Product category
   * @return category
   */
  
  @JsonProperty(value = JSON_PROPERTY_CATEGORY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getCategory() {
    return category;
  }


  @JsonProperty(value = JSON_PROPERTY_CATEGORY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setCategory(String category) {
    this.category = category;
  }


  public AnalyticsServerEventBatchEventCommerceProductCreateParams quantity(Integer quantity) {
    this.quantity = quantity;
    return this;
  }

  /**
   * Number of units, 1 when left out, at most 1000000
   * minimum: 1
   * @return quantity
   */
  
  @JsonProperty(value = JSON_PROPERTY_QUANTITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Integer getQuantity() {
    return quantity;
  }


  @JsonProperty(value = JSON_PROPERTY_QUANTITY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setQuantity(Integer quantity) {
    this.quantity = quantity;
  }


  public AnalyticsServerEventBatchEventCommerceProductCreateParams unitPriceMinor(Long unitPriceMinor) {
    this.unitPriceMinor = unitPriceMinor;
    return this;
  }

  /**
   * Price of one unit in the minor unit of the order currency, at most 1000000000000
   * minimum: 0
   * @return unitPriceMinor
   */
  
  @JsonProperty(value = JSON_PROPERTY_UNIT_PRICE_MINOR, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getUnitPriceMinor() {
    return unitPriceMinor;
  }


  @JsonProperty(value = JSON_PROPERTY_UNIT_PRICE_MINOR, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setUnitPriceMinor(Long unitPriceMinor) {
    this.unitPriceMinor = unitPriceMinor;
  }


  /**
   * Return true if this AnalyticsServerEventBatchEventCommerceProductCreateParams object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AnalyticsServerEventBatchEventCommerceProductCreateParams analyticsServerEventBatchEventCommerceProductCreateParams = (AnalyticsServerEventBatchEventCommerceProductCreateParams) o;
    return Objects.equals(this.productId, analyticsServerEventBatchEventCommerceProductCreateParams.productId) &&
        Objects.equals(this.name, analyticsServerEventBatchEventCommerceProductCreateParams.name) &&
        Objects.equals(this.category, analyticsServerEventBatchEventCommerceProductCreateParams.category) &&
        Objects.equals(this.quantity, analyticsServerEventBatchEventCommerceProductCreateParams.quantity) &&
        Objects.equals(this.unitPriceMinor, analyticsServerEventBatchEventCommerceProductCreateParams.unitPriceMinor);
  }

  @Override
  public int hashCode() {
    return Objects.hash(productId, name, category, quantity, unitPriceMinor);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AnalyticsServerEventBatchEventCommerceProductCreateParams {\n");
    sb.append("    productId: ").append(toIndentedString(productId)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    category: ").append(toIndentedString(category)).append("\n");
    sb.append("    quantity: ").append(toIndentedString(quantity)).append("\n");
    sb.append("    unitPriceMinor: ").append(toIndentedString(unitPriceMinor)).append("\n");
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

    // add `productId` to the URL query string
    if (getProductId() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sproductId%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getProductId()))));
    }

    // add `name` to the URL query string
    if (getName() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sname%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getName()))));
    }

    // add `category` to the URL query string
    if (getCategory() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%scategory%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getCategory()))));
    }

    // add `quantity` to the URL query string
    if (getQuantity() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%squantity%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getQuantity()))));
    }

    // add `unitPriceMinor` to the URL query string
    if (getUnitPriceMinor() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sunitPriceMinor%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getUnitPriceMinor()))));
    }

    return joiner.toString();
  }
}

