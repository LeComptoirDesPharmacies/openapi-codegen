package org.openapitools.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.openapitools.jackson.nullable.JsonNullable;
import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * LoginCredentialAllOf
 */

public class LoginCredentialAllOf {
  @JsonProperty("login")
  private String login;

  @JsonProperty("password")
  private String password;

  public LoginCredentialAllOf login(String login) {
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

  public LoginCredentialAllOf password(String password) {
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


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    LoginCredentialAllOf loginCredentialAllOf = (LoginCredentialAllOf) o;
    return Objects.equals(this.login, loginCredentialAllOf.login) &&
        Objects.equals(this.password, loginCredentialAllOf.password);
  }

  @Override
  public int hashCode() {
    return Objects.hash(login, password);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class LoginCredentialAllOf {\n");
    
    sb.append("    login: ").append(toIndentedString(login)).append("\n");
    sb.append("    password: ").append(toIndentedString(password)).append("\n");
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
