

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
import com.trustcomponent.sdk.model.AnalyticsServerEventBatchEventCommerceProductCreateParams;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * Sent with the &#x60;purchase&#x60; event; it replaces a browser purchase with the same order id and keeps the browser&#39;s product lines when it sends none itself, a second server purchase with the same order id is dropped
 */
@JsonPropertyOrder({
  AnalyticsServerEventBatchEventCommerceCreateParams.JSON_PROPERTY_ORDER_ID,
  AnalyticsServerEventBatchEventCommerceCreateParams.JSON_PROPERTY_AMOUNT_MINOR,
  AnalyticsServerEventBatchEventCommerceCreateParams.JSON_PROPERTY_TAX_MINOR,
  AnalyticsServerEventBatchEventCommerceCreateParams.JSON_PROPERTY_SHIPPING_MINOR,
  AnalyticsServerEventBatchEventCommerceCreateParams.JSON_PROPERTY_DISCOUNT_MINOR,
  AnalyticsServerEventBatchEventCommerceCreateParams.JSON_PROPERTY_COUPON,
  AnalyticsServerEventBatchEventCommerceCreateParams.JSON_PROPERTY_CURRENCY,
  AnalyticsServerEventBatchEventCommerceCreateParams.JSON_PROPERTY_ITEM_COUNT,
  AnalyticsServerEventBatchEventCommerceCreateParams.JSON_PROPERTY_PRODUCTS
})

public class AnalyticsServerEventBatchEventCommerceCreateParams {
  public static final String JSON_PROPERTY_ORDER_ID = "orderId";
  
  private String orderId;

  public static final String JSON_PROPERTY_AMOUNT_MINOR = "amountMinor";
  
  private Long amountMinor;

  public static final String JSON_PROPERTY_TAX_MINOR = "taxMinor";
  
  private Long taxMinor;

  public static final String JSON_PROPERTY_SHIPPING_MINOR = "shippingMinor";
  
  private Long shippingMinor;

  public static final String JSON_PROPERTY_DISCOUNT_MINOR = "discountMinor";
  
  private Long discountMinor;

  public static final String JSON_PROPERTY_COUPON = "coupon";
  
  private String coupon;

  public static final String JSON_PROPERTY_CURRENCY = "currency";
  
  private String currency;

  public static final String JSON_PROPERTY_ITEM_COUNT = "itemCount";
  
  private Integer itemCount;

  public static final String JSON_PROPERTY_PRODUCTS = "products";
  
  private List<AnalyticsServerEventBatchEventCommerceProductCreateParams> products = new ArrayList<>();

  public AnalyticsServerEventBatchEventCommerceCreateParams() { 
  }

  public AnalyticsServerEventBatchEventCommerceCreateParams orderId(String orderId) {
    this.orderId = orderId;
    return this;
  }

  /**
   * Order id of the shop, unique per website
   * @return orderId
   */
  
  @JsonProperty(value = JSON_PROPERTY_ORDER_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getOrderId() {
    return orderId;
  }


  @JsonProperty(value = JSON_PROPERTY_ORDER_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setOrderId(String orderId) {
    this.orderId = orderId;
  }


  public AnalyticsServerEventBatchEventCommerceCreateParams amountMinor(Long amountMinor) {
    this.amountMinor = amountMinor;
    return this;
  }

  /**
   * Order total the customer paid, in the minor unit of the currency (cents for EUR), including tax and shipping, after discounts. 0 to 1000000000000; an event outside this range is dropped as malformed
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


  public AnalyticsServerEventBatchEventCommerceCreateParams taxMinor(Long taxMinor) {
    this.taxMinor = taxMinor;
    return this;
  }

  /**
   * Tax contained in amountMinor, as the shop booked it, in the minor unit of the currency. 0 to 1000000000000; an event outside this range is dropped as malformed. Stored with the order as reported; amountMinor stays the total paid and is never derived from it
   * @return taxMinor
   */
  
  @JsonProperty(value = JSON_PROPERTY_TAX_MINOR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getTaxMinor() {
    return taxMinor;
  }


  @JsonProperty(value = JSON_PROPERTY_TAX_MINOR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTaxMinor(Long taxMinor) {
    this.taxMinor = taxMinor;
  }


  public AnalyticsServerEventBatchEventCommerceCreateParams shippingMinor(Long shippingMinor) {
    this.shippingMinor = shippingMinor;
    return this;
  }

  /**
   * Shipping cost contained in amountMinor, as the shop booked it, in the minor unit of the currency. 0 to 1000000000000; an event outside this range is dropped as malformed
   * @return shippingMinor
   */
  
  @JsonProperty(value = JSON_PROPERTY_SHIPPING_MINOR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getShippingMinor() {
    return shippingMinor;
  }


  @JsonProperty(value = JSON_PROPERTY_SHIPPING_MINOR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setShippingMinor(Long shippingMinor) {
    this.shippingMinor = shippingMinor;
  }


  public AnalyticsServerEventBatchEventCommerceCreateParams discountMinor(Long discountMinor) {
    this.discountMinor = discountMinor;
    return this;
  }

  /**
   * Discount already taken off amountMinor, as a positive number in the minor unit of the currency. 0 to 1000000000000; an event outside this range is dropped as malformed
   * @return discountMinor
   */
  
  @JsonProperty(value = JSON_PROPERTY_DISCOUNT_MINOR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getDiscountMinor() {
    return discountMinor;
  }


  @JsonProperty(value = JSON_PROPERTY_DISCOUNT_MINOR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setDiscountMinor(Long discountMinor) {
    this.discountMinor = discountMinor;
  }


  public AnalyticsServerEventBatchEventCommerceCreateParams coupon(String coupon) {
    this.coupon = coupon;
    return this;
  }

  /**
   * Coupon or voucher code the customer redeemed with the order
   * @return coupon
   */
  
  @JsonProperty(value = JSON_PROPERTY_COUPON, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getCoupon() {
    return coupon;
  }


  @JsonProperty(value = JSON_PROPERTY_COUPON, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setCoupon(String coupon) {
    this.coupon = coupon;
  }


  public AnalyticsServerEventBatchEventCommerceCreateParams currency(String currency) {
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


  public AnalyticsServerEventBatchEventCommerceCreateParams itemCount(Integer itemCount) {
    this.itemCount = itemCount;
    return this;
  }

  /**
   * Number of items in the order; the sum of the product quantities when left out and products are sent
   * minimum: 0
   * @return itemCount
   */
  
  @JsonProperty(value = JSON_PROPERTY_ITEM_COUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Integer getItemCount() {
    return itemCount;
  }


  @JsonProperty(value = JSON_PROPERTY_ITEM_COUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setItemCount(Integer itemCount) {
    this.itemCount = itemCount;
  }


  public AnalyticsServerEventBatchEventCommerceCreateParams products(List<AnalyticsServerEventBatchEventCommerceProductCreateParams> products) {
    this.products = products;
    return this;
  }

  public AnalyticsServerEventBatchEventCommerceCreateParams addProductsItem(AnalyticsServerEventBatchEventCommerceProductCreateParams productsItem) {
    if (this.products == null) {
      this.products = new ArrayList<>();
    }
    this.products.add(productsItem);
    return this;
  }

  /**
   * Lines of the order, for revenue per product
   * @return products
   */
  
  @JsonProperty(value = JSON_PROPERTY_PRODUCTS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<AnalyticsServerEventBatchEventCommerceProductCreateParams> getProducts() {
    return products;
  }


  @JsonProperty(value = JSON_PROPERTY_PRODUCTS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setProducts(List<AnalyticsServerEventBatchEventCommerceProductCreateParams> products) {
    this.products = products;
  }


  /**
   * Return true if this AnalyticsServerEventBatchEventCommerceCreateParams object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AnalyticsServerEventBatchEventCommerceCreateParams analyticsServerEventBatchEventCommerceCreateParams = (AnalyticsServerEventBatchEventCommerceCreateParams) o;
    return Objects.equals(this.orderId, analyticsServerEventBatchEventCommerceCreateParams.orderId) &&
        Objects.equals(this.amountMinor, analyticsServerEventBatchEventCommerceCreateParams.amountMinor) &&
        Objects.equals(this.taxMinor, analyticsServerEventBatchEventCommerceCreateParams.taxMinor) &&
        Objects.equals(this.shippingMinor, analyticsServerEventBatchEventCommerceCreateParams.shippingMinor) &&
        Objects.equals(this.discountMinor, analyticsServerEventBatchEventCommerceCreateParams.discountMinor) &&
        Objects.equals(this.coupon, analyticsServerEventBatchEventCommerceCreateParams.coupon) &&
        Objects.equals(this.currency, analyticsServerEventBatchEventCommerceCreateParams.currency) &&
        Objects.equals(this.itemCount, analyticsServerEventBatchEventCommerceCreateParams.itemCount) &&
        Objects.equals(this.products, analyticsServerEventBatchEventCommerceCreateParams.products);
  }

  @Override
  public int hashCode() {
    return Objects.hash(orderId, amountMinor, taxMinor, shippingMinor, discountMinor, coupon, currency, itemCount, products);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AnalyticsServerEventBatchEventCommerceCreateParams {\n");
    sb.append("    orderId: ").append(toIndentedString(orderId)).append("\n");
    sb.append("    amountMinor: ").append(toIndentedString(amountMinor)).append("\n");
    sb.append("    taxMinor: ").append(toIndentedString(taxMinor)).append("\n");
    sb.append("    shippingMinor: ").append(toIndentedString(shippingMinor)).append("\n");
    sb.append("    discountMinor: ").append(toIndentedString(discountMinor)).append("\n");
    sb.append("    coupon: ").append(toIndentedString(coupon)).append("\n");
    sb.append("    currency: ").append(toIndentedString(currency)).append("\n");
    sb.append("    itemCount: ").append(toIndentedString(itemCount)).append("\n");
    sb.append("    products: ").append(toIndentedString(products)).append("\n");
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

    // add `orderId` to the URL query string
    if (getOrderId() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sorderId%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getOrderId()))));
    }

    // add `amountMinor` to the URL query string
    if (getAmountMinor() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%samountMinor%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getAmountMinor()))));
    }

    // add `taxMinor` to the URL query string
    if (getTaxMinor() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%staxMinor%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getTaxMinor()))));
    }

    // add `shippingMinor` to the URL query string
    if (getShippingMinor() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sshippingMinor%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getShippingMinor()))));
    }

    // add `discountMinor` to the URL query string
    if (getDiscountMinor() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sdiscountMinor%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getDiscountMinor()))));
    }

    // add `coupon` to the URL query string
    if (getCoupon() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%scoupon%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getCoupon()))));
    }

    // add `currency` to the URL query string
    if (getCurrency() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%scurrency%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getCurrency()))));
    }

    // add `itemCount` to the URL query string
    if (getItemCount() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sitemCount%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getItemCount()))));
    }

    // add `products` to the URL query string
    if (getProducts() != null) {
      for (int i = 0; i < getProducts().size(); i++) {
        if (getProducts().get(i) != null) {
          joiner.add(getProducts().get(i).toUrlQueryString(String.format(java.util.Locale.ROOT, "%sproducts%s%s", prefix, suffix,
          "".equals(suffix) ? "" : String.format(java.util.Locale.ROOT, "%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    return joiner.toString();
  }
}

