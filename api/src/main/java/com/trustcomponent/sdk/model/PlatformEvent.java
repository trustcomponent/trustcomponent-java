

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
import com.trustcomponent.sdk.model.PlatformEventActor;
import com.trustcomponent.sdk.model.PlatformEventChange;
import com.trustcomponent.sdk.model.PlatformEventOrigin;
import com.trustcomponent.sdk.model.PlatformEventRef;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * One audit log event - who changed which resource, and how
 */
@JsonPropertyOrder({
  PlatformEvent.JSON_PROPERTY_ID,
  PlatformEvent.JSON_PROPERTY_SCHEMA_VERSION,
  PlatformEvent.JSON_PROPERTY_OCCURRED_AT,
  PlatformEvent.JSON_PROPERTY_TYPE,
  PlatformEvent.JSON_PROPERTY_ACTION,
  PlatformEvent.JSON_PROPERTY_SUBJECT,
  PlatformEvent.JSON_PROPERTY_SCOPES,
  PlatformEvent.JSON_PROPERTY_ORIGIN,
  PlatformEvent.JSON_PROPERTY_ACTOR,
  PlatformEvent.JSON_PROPERTY_CHANGES,
  PlatformEvent.JSON_PROPERTY_DETAILS
})

public class PlatformEvent {
  public static final String JSON_PROPERTY_ID = "id";
  
  private UUID id;

  public static final String JSON_PROPERTY_SCHEMA_VERSION = "schemaVersion";
  
  private Integer schemaVersion;

  public static final String JSON_PROPERTY_OCCURRED_AT = "occurredAt";
  
  private String occurredAt;

  public static final String JSON_PROPERTY_TYPE = "type";
  
  private String type;

  public static final String JSON_PROPERTY_ACTION = "action";
  
  private String action;

  public static final String JSON_PROPERTY_SUBJECT = "subject";
  
  private PlatformEventRef subject;

  public static final String JSON_PROPERTY_SCOPES = "scopes";
  
  private List<PlatformEventRef> scopes = new ArrayList<>();

  public static final String JSON_PROPERTY_ORIGIN = "origin";
  
  private PlatformEventOrigin origin;

  public static final String JSON_PROPERTY_ACTOR = "actor";
  
  private PlatformEventActor actor;

  public static final String JSON_PROPERTY_CHANGES = "changes";
  
  private List<PlatformEventChange> changes = new ArrayList<>();

  public static final String JSON_PROPERTY_DETAILS = "details";
  
  private Map<String, String> details = new HashMap<>();

  public PlatformEvent() { 
  }

  public PlatformEvent id(UUID id) {
    this.id = id;
    return this;
  }

  /**
   * Id of the event
   * @return id
   */
  
  @JsonProperty(value = JSON_PROPERTY_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getId() {
    return id;
  }


  @JsonProperty(value = JSON_PROPERTY_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setId(UUID id) {
    this.id = id;
  }


  public PlatformEvent schemaVersion(Integer schemaVersion) {
    this.schemaVersion = schemaVersion;
    return this;
  }

  /**
   * Version of the event structure. 1 for events recorded before API keys, automations and anonymous callers were told apart, 2 since then
   * @return schemaVersion
   */
  
  @JsonProperty(value = JSON_PROPERTY_SCHEMA_VERSION, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Integer getSchemaVersion() {
    return schemaVersion;
  }


  @JsonProperty(value = JSON_PROPERTY_SCHEMA_VERSION, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setSchemaVersion(Integer schemaVersion) {
    this.schemaVersion = schemaVersion;
  }


  public PlatformEvent occurredAt(String occurredAt) {
    this.occurredAt = occurredAt;
    return this;
  }

  /**
   * When the change happened, ISO 8601 in UTC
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


  public PlatformEvent type(String type) {
    this.type = type;
    return this;
  }

  /**
   * Kind of the subject followed by the action
   * @return type
   */
  
  @JsonProperty(value = JSON_PROPERTY_TYPE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getType() {
    return type;
  }


  @JsonProperty(value = JSON_PROPERTY_TYPE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setType(String type) {
    this.type = type;
  }


  public PlatformEvent action(String action) {
    this.action = action;
    return this;
  }

  /**
   * What happened to the subject
   * @return action
   */
  
  @JsonProperty(value = JSON_PROPERTY_ACTION, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getAction() {
    return action;
  }


  @JsonProperty(value = JSON_PROPERTY_ACTION, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setAction(String action) {
    this.action = action;
  }


  public PlatformEvent subject(PlatformEventRef subject) {
    this.subject = subject;
    return this;
  }

  /**
   * Get subject
   * @return subject
   */
  
  @JsonProperty(value = JSON_PROPERTY_SUBJECT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public PlatformEventRef getSubject() {
    return subject;
  }


  @JsonProperty(value = JSON_PROPERTY_SUBJECT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setSubject(PlatformEventRef subject) {
    this.subject = subject;
  }


  public PlatformEvent scopes(List<PlatformEventRef> scopes) {
    this.scopes = scopes;
    return this;
  }

  public PlatformEvent addScopesItem(PlatformEventRef scopesItem) {
    if (this.scopes == null) {
      this.scopes = new ArrayList<>();
    }
    this.scopes.add(scopesItem);
    return this;
  }

  /**
   * Resources the subject belongs to, for example the project of a module
   * @return scopes
   */
  
  @JsonProperty(value = JSON_PROPERTY_SCOPES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<PlatformEventRef> getScopes() {
    return scopes;
  }


  @JsonProperty(value = JSON_PROPERTY_SCOPES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setScopes(List<PlatformEventRef> scopes) {
    this.scopes = scopes;
  }


  public PlatformEvent origin(PlatformEventOrigin origin) {
    this.origin = origin;
    return this;
  }

  /**
   * Get origin
   * @return origin
   */
  
  @JsonProperty(value = JSON_PROPERTY_ORIGIN, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public PlatformEventOrigin getOrigin() {
    return origin;
  }


  @JsonProperty(value = JSON_PROPERTY_ORIGIN, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setOrigin(PlatformEventOrigin origin) {
    this.origin = origin;
  }


  public PlatformEvent actor(PlatformEventActor actor) {
    this.actor = actor;
    return this;
  }

  /**
   * Get actor
   * @return actor
   */
  
  @JsonProperty(value = JSON_PROPERTY_ACTOR, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public PlatformEventActor getActor() {
    return actor;
  }


  @JsonProperty(value = JSON_PROPERTY_ACTOR, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setActor(PlatformEventActor actor) {
    this.actor = actor;
  }


  public PlatformEvent changes(List<PlatformEventChange> changes) {
    this.changes = changes;
    return this;
  }

  public PlatformEvent addChangesItem(PlatformEventChange changesItem) {
    if (this.changes == null) {
      this.changes = new ArrayList<>();
    }
    this.changes.add(changesItem);
    return this;
  }

  /**
   * Fields the action changed
   * @return changes
   */
  
  @JsonProperty(value = JSON_PROPERTY_CHANGES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<PlatformEventChange> getChanges() {
    return changes;
  }


  @JsonProperty(value = JSON_PROPERTY_CHANGES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setChanges(List<PlatformEventChange> changes) {
    this.changes = changes;
  }


  public PlatformEvent details(Map<String, String> details) {
    this.details = details;
    return this;
  }

  public PlatformEvent putDetailsItem(String key, String detailsItem) {
    if (this.details == null) {
      this.details = new HashMap<>();
    }
    this.details.put(key, detailsItem);
    return this;
  }

  /**
   * Facts about the action that are not a change of the subject, for example the sign-in method or the format of an export
   * @return details
   */
  
  @JsonProperty(value = JSON_PROPERTY_DETAILS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Map<String, String> getDetails() {
    return details;
  }


  @JsonProperty(value = JSON_PROPERTY_DETAILS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setDetails(Map<String, String> details) {
    this.details = details;
  }


  /**
   * Return true if this PlatformEvent object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PlatformEvent platformEvent = (PlatformEvent) o;
    return Objects.equals(this.id, platformEvent.id) &&
        Objects.equals(this.schemaVersion, platformEvent.schemaVersion) &&
        Objects.equals(this.occurredAt, platformEvent.occurredAt) &&
        Objects.equals(this.type, platformEvent.type) &&
        Objects.equals(this.action, platformEvent.action) &&
        Objects.equals(this.subject, platformEvent.subject) &&
        Objects.equals(this.scopes, platformEvent.scopes) &&
        Objects.equals(this.origin, platformEvent.origin) &&
        Objects.equals(this.actor, platformEvent.actor) &&
        Objects.equals(this.changes, platformEvent.changes) &&
        Objects.equals(this.details, platformEvent.details);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, schemaVersion, occurredAt, type, action, subject, scopes, origin, actor, changes, details);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PlatformEvent {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    schemaVersion: ").append(toIndentedString(schemaVersion)).append("\n");
    sb.append("    occurredAt: ").append(toIndentedString(occurredAt)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    action: ").append(toIndentedString(action)).append("\n");
    sb.append("    subject: ").append(toIndentedString(subject)).append("\n");
    sb.append("    scopes: ").append(toIndentedString(scopes)).append("\n");
    sb.append("    origin: ").append(toIndentedString(origin)).append("\n");
    sb.append("    actor: ").append(toIndentedString(actor)).append("\n");
    sb.append("    changes: ").append(toIndentedString(changes)).append("\n");
    sb.append("    details: ").append(toIndentedString(details)).append("\n");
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

    // add `schemaVersion` to the URL query string
    if (getSchemaVersion() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sschemaVersion%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getSchemaVersion()))));
    }

    // add `occurredAt` to the URL query string
    if (getOccurredAt() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%soccurredAt%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getOccurredAt()))));
    }

    // add `type` to the URL query string
    if (getType() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%stype%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getType()))));
    }

    // add `action` to the URL query string
    if (getAction() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%saction%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getAction()))));
    }

    // add `subject` to the URL query string
    if (getSubject() != null) {
      joiner.add(getSubject().toUrlQueryString(prefix + "subject" + suffix));
    }

    // add `scopes` to the URL query string
    if (getScopes() != null) {
      for (int i = 0; i < getScopes().size(); i++) {
        if (getScopes().get(i) != null) {
          joiner.add(getScopes().get(i).toUrlQueryString(String.format(java.util.Locale.ROOT, "%sscopes%s%s", prefix, suffix,
          "".equals(suffix) ? "" : String.format(java.util.Locale.ROOT, "%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    // add `origin` to the URL query string
    if (getOrigin() != null) {
      joiner.add(getOrigin().toUrlQueryString(prefix + "origin" + suffix));
    }

    // add `actor` to the URL query string
    if (getActor() != null) {
      joiner.add(getActor().toUrlQueryString(prefix + "actor" + suffix));
    }

    // add `changes` to the URL query string
    if (getChanges() != null) {
      for (int i = 0; i < getChanges().size(); i++) {
        if (getChanges().get(i) != null) {
          joiner.add(getChanges().get(i).toUrlQueryString(String.format(java.util.Locale.ROOT, "%schanges%s%s", prefix, suffix,
          "".equals(suffix) ? "" : String.format(java.util.Locale.ROOT, "%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    // add `details` to the URL query string
    if (getDetails() != null) {
      for (String _key : getDetails().keySet()) {
        joiner.add(String.format(java.util.Locale.ROOT, "%sdetails%s%s=%s", prefix, suffix,
            "".equals(suffix) ? "" : String.format(java.util.Locale.ROOT, "%s%d%s", containerPrefix, _key, containerSuffix),
            getDetails().get(_key), ApiClient.urlEncode(ApiClient.valueToString(getDetails().get(_key)))));
      }
    }

    return joiner.toString();
  }
}

