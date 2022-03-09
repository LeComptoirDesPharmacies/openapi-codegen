package org.openapitools.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.openapitools.model.LoginCredential;
import org.openapitools.model.RefreshSessionCredential;
import org.openapitools.jackson.nullable.JsonNullable;
import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * AnyAuthenticationCredential
 */

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "grantType", visible = true)
@JsonSubTypes({
  @JsonSubTypes.Type(value = LoginCredential.class, name = "password"),
  @JsonSubTypes.Type(value = RefreshSessionCredential.class, name = "refresh_token"),
})

public class AnyAuthenticationCredential   {
  @JsonProperty("grantType")
  private String grantType;

  @JsonProperty("login")
  private String login;

  @JsonProperty("password")
  private String password;

  @JsonProperty("refreshToken")
  private String refreshToken;

  public AnyAuthenticationCredential grantType(String grantType) {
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

  public AnyAuthenticationCredential login(String login) {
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

  public AnyAuthenticationCredential password(String password) {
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

  public AnyAuthenticationCredential refreshToken(String refreshToken) {
    this.refreshToken = refreshToken;
    return this;
  }

  /**
   * Get refreshToken
   * @return refreshToken
  */
  @ApiModelProperty(required = true, value = "")
  @NotNull


  public String getRefreshToken() {
    return refreshToken;
  }

  public void setRefreshToken(String refreshToken) {
    this.refreshToken = refreshToken;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AnyAuthenticationCredential anyAuthenticationCredential = (AnyAuthenticationCredential) o;
    return Objects.equals(this.grantType, anyAuthenticationCredential.grantType) &&
        Objects.equals(this.login, anyAuthenticationCredential.login) &&
        Objects.equals(this.password, anyAuthenticationCredential.password) &&
        Objects.equals(this.refreshToken, anyAuthenticationCredential.refreshToken);
  }

  @Override
  public int hashCode() {
    return Objects.hash(grantType, login, password, refreshToken);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AnyAuthenticationCredential {\n");
    
    sb.append("    grantType: ").append(toIndentedString(grantType)).append("\n");
    sb.append("    login: ").append(toIndentedString(login)).append("\n");
    sb.append("    password: ").append(toIndentedString(password)).append("\n");
    sb.append("    refreshToken: ").append(toIndentedString(refreshToken)).append("\n");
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

