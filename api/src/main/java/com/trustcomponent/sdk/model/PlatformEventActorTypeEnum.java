

package com.trustcomponent.sdk.model;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.StringJoiner;
import java.util.Objects;
import java.util.Map;
import java.util.HashMap;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * USER for a signed-in person, API_KEY for an API key, AUTOMATION for a scheduled or triggered process of TrustComponent, ANONYMOUS for a caller that is not signed in (for example a failed sign-in), SYSTEM when no actor could be determined
 */
public enum PlatformEventActorTypeEnum {
  
  USER("USER"),
  
  API_KEY("API_KEY"),
  
  AUTOMATION("AUTOMATION"),
  
  ANONYMOUS("ANONYMOUS"),
  
  SYSTEM("SYSTEM");

  private String value;

  PlatformEventActorTypeEnum(String value) {
    this.value = value;
  }

  @JsonValue
  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  @JsonCreator
  public static PlatformEventActorTypeEnum fromValue(String value) {
    for (PlatformEventActorTypeEnum b : PlatformEventActorTypeEnum.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }

  /**
   * Convert the instance into URL query string.
   *
   * @param prefix prefix of the query string
   * @return URL query string
   */
  public String toUrlQueryString(String prefix) {
    if (prefix == null) {
      prefix = "";
    }

    return String.format(java.util.Locale.ROOT, "%s=%s", prefix, this.toString());
  }

}

