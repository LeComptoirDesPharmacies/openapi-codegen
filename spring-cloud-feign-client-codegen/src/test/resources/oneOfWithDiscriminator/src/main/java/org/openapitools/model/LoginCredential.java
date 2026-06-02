package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import org.springframework.lang.Nullable;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * LoginCredential
 */

@Generated(value = "fr.lcdp.codegen.SpringCloudFeignClientCodegen", comments = "Generator version: 7.22.0")
public class LoginCredential implements AnyAuthenticationCredential {

  private String grantType;

  private String login;

  private String password;

  public LoginCredential() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public LoginCredential(String grantType, String login, String password) {
    this.grantType = grantType;
    this.login = login;
    this.password = password;
  }

  public LoginCredential grantType(String grantType) {
    this.grantType = grantType;
    return this;
  }

  /**
   * Action allowed by the request
   * @return grantType
   */
  @NotNull @Pattern(regexp = "^(password|refresh_token)$") 
  @Schema(name = "grantType", description = "Action allowed by the request", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("grantType")
  public String getGrantType() {
    return grantType;
  }

  @JsonProperty("grantType")
  public void setGrantType(String grantType) {
    this.grantType = grantType;
  }

  public LoginCredential login(String login) {
    this.login = login;
    return this;
  }

  /**
   * User e-mail
   * @return login
   */
  @NotNull 
  @Schema(name = "login", description = "User e-mail", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("login")
  public String getLogin() {
    return login;
  }

  @JsonProperty("login")
  public void setLogin(String login) {
    this.login = login;
  }

  public LoginCredential password(String password) {
    this.password = password;
    return this;
  }

  /**
   * User password
   * @return password
   */
  @NotNull 
  @Schema(name = "password", description = "User password", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("password")
  public String getPassword() {
    return password;
  }

  @JsonProperty("password")
  public void setPassword(String password) {
    this.password = password;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    LoginCredential loginCredential = (LoginCredential) o;
    return Objects.equals(this.grantType, loginCredential.grantType) &&
        Objects.equals(this.login, loginCredential.login) &&
        Objects.equals(this.password, loginCredential.password);
  }

  @Override
  public int hashCode() {
    return Objects.hash(grantType, login, password);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class LoginCredential {\n");
    sb.append("    grantType: ").append(toIndentedString(grantType)).append("\n");
    sb.append("    login: ").append(toIndentedString(login)).append("\n");
    sb.append("    password: ").append(toIndentedString(password)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(@Nullable Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }
}

