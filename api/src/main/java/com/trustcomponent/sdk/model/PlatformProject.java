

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
import com.trustcomponent.sdk.model.PlatformProjectModuleEnum;
import com.trustcomponent.sdk.model.PlatformProjectRoleEnum;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


import com.trustcomponent.sdk.client.ApiClient;
/**
 * A project the API key reaches
 */
@JsonPropertyOrder({
  PlatformProject.JSON_PROPERTY_ID,
  PlatformProject.JSON_PROPERTY_NAME,
  PlatformProject.JSON_PROPERTY_MODULES,
  PlatformProject.JSON_PROPERTY_ROLES
})

public class PlatformProject {
  public static final String JSON_PROPERTY_ID = "id";
  
  private UUID id;

  public static final String JSON_PROPERTY_NAME = "name";
  
  private String name;

  public static final String JSON_PROPERTY_MODULES = "modules";
  
  private List<PlatformProjectModuleEnum> modules = new ArrayList<>();

  public static final String JSON_PROPERTY_ROLES = "roles";
  
  private List<PlatformProjectRoleEnum> roles = new ArrayList<>();

  public PlatformProject() { 
  }

  public PlatformProject id(UUID id) {
    this.id = id;
    return this;
  }

  /**
   * Id of the project, used in the paths &#x60;/projects/{projectId}/…&#x60;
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


  public PlatformProject name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Name of the project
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


  public PlatformProject modules(List<PlatformProjectModuleEnum> modules) {
    this.modules = modules;
    return this;
  }

  public PlatformProject addModulesItem(PlatformProjectModuleEnum modulesItem) {
    if (this.modules == null) {
      this.modules = new ArrayList<>();
    }
    this.modules.add(modulesItem);
    return this;
  }

  /**
   * Modules the project uses
   * @return modules
   */
  
  @JsonProperty(value = JSON_PROPERTY_MODULES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<PlatformProjectModuleEnum> getModules() {
    return modules;
  }


  @JsonProperty(value = JSON_PROPERTY_MODULES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setModules(List<PlatformProjectModuleEnum> modules) {
    this.modules = modules;
  }


  public PlatformProject roles(List<PlatformProjectRoleEnum> roles) {
    this.roles = roles;
    return this;
  }

  public PlatformProject addRolesItem(PlatformProjectRoleEnum rolesItem) {
    if (this.roles == null) {
      this.roles = new ArrayList<>();
    }
    this.roles.add(rolesItem);
    return this;
  }

  /**
   * Roles the API key holds on this project
   * @return roles
   */
  
  @JsonProperty(value = JSON_PROPERTY_ROLES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<PlatformProjectRoleEnum> getRoles() {
    return roles;
  }


  @JsonProperty(value = JSON_PROPERTY_ROLES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setRoles(List<PlatformProjectRoleEnum> roles) {
    this.roles = roles;
  }


  /**
   * Return true if this PlatformProject object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PlatformProject platformProject = (PlatformProject) o;
    return Objects.equals(this.id, platformProject.id) &&
        Objects.equals(this.name, platformProject.name) &&
        Objects.equals(this.modules, platformProject.modules) &&
        Objects.equals(this.roles, platformProject.roles);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, name, modules, roles);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PlatformProject {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    modules: ").append(toIndentedString(modules)).append("\n");
    sb.append("    roles: ").append(toIndentedString(roles)).append("\n");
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

    // add `name` to the URL query string
    if (getName() != null) {
      joiner.add(String.format(java.util.Locale.ROOT, "%sname%s=%s", prefix, suffix, ApiClient.urlEncode(ApiClient.valueToString(getName()))));
    }

    // add `modules` to the URL query string
    if (getModules() != null) {
      for (int i = 0; i < getModules().size(); i++) {
        if (getModules().get(i) != null) {
          joiner.add(String.format(java.util.Locale.ROOT, "%smodules%s%s=%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format(java.util.Locale.ROOT, "%s%d%s", containerPrefix, i, containerSuffix),
              ApiClient.urlEncode(ApiClient.valueToString(getModules().get(i)))));
        }
      }
    }

    // add `roles` to the URL query string
    if (getRoles() != null) {
      for (int i = 0; i < getRoles().size(); i++) {
        if (getRoles().get(i) != null) {
          joiner.add(String.format(java.util.Locale.ROOT, "%sroles%s%s=%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format(java.util.Locale.ROOT, "%s%d%s", containerPrefix, i, containerSuffix),
              ApiClient.urlEncode(ApiClient.valueToString(getRoles().get(i)))));
        }
      }
    }

    return joiner.toString();
  }
}

