package apimodels;

import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.Objects;
import javax.validation.constraints.*;
/**
 * Credential
 */
@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayRestServerCodegen", comments = "Generator version: 7.18.0")
@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class Credential   {
  @JsonProperty("login")
                          
              private     JsonNullable<String>
 login;

  @JsonProperty("password")
                          
              private     JsonNullable<String>
 password;

  public Credential login(String login) {
    this.login = login;
    return this;
  }

   /**
   * User e-mail
   * @return login
  **/
  
  public     JsonNullable<String>
 getLogin() {
    return login;
  }

  public void setLogin(    JsonNullable<String>
 login) {
    this.login = login;
  }

  public Credential password(String password) {
    this.password = password;
    return this;
  }

   /**
   * User password
   * @return password
  **/
  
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
    Credential credential = (Credential) o;
    return Objects.equals(login, credential.login) &&
        Objects.equals(password, credential.password);
  }

  @Override
  public int hashCode() {
    return Objects.hash(login, password);
  }

  @SuppressWarnings("StringBufferReplaceableByString")
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Credential {\n");
    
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

