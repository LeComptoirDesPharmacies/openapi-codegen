package invalidPackageName;

import invalidPackageName.AnyAuthenticationCredential;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;
import java.util.Objects;
/**
 * LoginCredential
 */
@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayRestServerCodegen")
@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class LoginCredential implements AnyAuthenticationCredential {
  private String grantType;

  private String login;

  private String password;

  public LoginCredential grantType(String grantType) {
    this.grantType = grantType;
    return this;
  }

   /**
   * Action allowed by the request
   * @return grantType
  **/
    public String getGrantType() {
    return grantType;
  }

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
  **/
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
  **/
    public String getPassword() {
    return password;
  }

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
    return Objects.equals(grantType, loginCredential.grantType) &&
        Objects.equals(login, loginCredential.login) &&
        Objects.equals(password, loginCredential.password);
  }

  @Override
  public int hashCode() {
    return Objects.hash(grantType, login, password);
  }

  @SuppressWarnings("StringBufferReplaceableByString")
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
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

