package apimodels;

import apimodels.AuthenticationCredential;
import apimodels.AnyAuthenticationCredential;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.Objects;
import javax.validation.constraints.*;
/**
 * LoginCredential
 */
@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayRestServerCodegen", comments = "Generator version: 7.18.0")
@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class LoginCredential extends AuthenticationCredential implements AnyAuthenticationCredential {
  @JsonProperty("login")
    @NotNull
                          
              private     JsonNullable<String>
 login;

  @JsonProperty("password")
    @NotNull
                          
              private     JsonNullable<String>
 password;

  public LoginCredential login(String login) {
    this.login = login;
    return this;
  }

   /**
   * User e-mail
   * @return login
  **/
  @NotNull

  public     JsonNullable<String>
 getLogin() {
    return login;
  }

  public void setLogin(    JsonNullable<String>
 login) {
    this.login = login;
  }

  public LoginCredential password(String password) {
    this.password = password;
    return this;
  }

   /**
   * User password
   * @return password
  **/
  @NotNull

  public     JsonNullable<String>
 getPassword() {
    return password;
  }

  public void setPassword(    JsonNullable<String>
 password) {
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
    return Objects.equals(login, loginCredential.login) &&
        Objects.equals(password, loginCredential.password) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(login, password, super.hashCode());
  }

  @SuppressWarnings("StringBufferReplaceableByString")
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class LoginCredential {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    login: ").append(toIndentedString(login)).append("\n");
    sb.append("    password: ").append(toIndentedString(password)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

