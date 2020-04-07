package org.openapitools.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.openapitools.model.AuthenticationCredential;
import org.openapitools.model.LoginCredentialAllOf;
import org.openapitools.model.AnyAuthenticationCredential;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import org.openapitools.jackson.nullable.JsonNullable;
import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * LoginCredential
 */

public class LoginCredential extends AuthenticationCredential implements AnyAuthenticationCredential  {
  @JsonProperty("login")
  private String login;

  @JsonProperty("password")
  private String password;

  @JsonProperty("grantType")
  private String grantType;

  public LoginCredential login(String login) {
    this.login = login;
    return this;
  }

  /**
   * User e-mail
   * @return login
  */
  @ApiModelProperty(required = true, value = "User e-mail")
  @NotNull


  public String getLogin() {
    return login;
  }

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
  @ApiModelProperty(required = true, value = "User password")
  @NotNull


  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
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
  @ApiModelProperty(required = true, value = "Action allowed by the request")
  @NotNull

@Pattern(regexp="^(password|refresh_token)$") 
  public String getGrantType() {
    return grantType;
  }

  public void setGrantType(String grantType) {
    this.grantType = grantType;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    LoginCredential loginCredential = (LoginCredential) o;
    return Objects.equals(this.login, loginCredential.login) &&
        Objects.equals(this.password, loginCredential.password) &&
        Objects.equals(this.grantType, loginCredential.grantType) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(login, password, grantType, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class LoginCredential {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    login: ").append(toIndentedString(login)).append("\n");
    sb.append("    password: ").append(toIndentedString(password)).append("\n");
    sb.append("    grantType: ").append(toIndentedString(grantType)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(java.lang.Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}
