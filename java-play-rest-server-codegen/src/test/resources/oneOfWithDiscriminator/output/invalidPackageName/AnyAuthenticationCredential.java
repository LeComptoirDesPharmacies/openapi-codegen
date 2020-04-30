package invalidPackageName;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import invalidPackageName.LoginCredential;
import invalidPackageName.RefreshSessionCredential;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;
import java.util.Objects;
/**
 * AnyAuthenticationCredential
 */


@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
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
  **/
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
  **/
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
  **/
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
  **/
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
    return Objects.equals(grantType, anyAuthenticationCredential.grantType) &&
        Objects.equals(login, anyAuthenticationCredential.login) &&
        Objects.equals(password, anyAuthenticationCredential.password) &&
        Objects.equals(refreshToken, anyAuthenticationCredential.refreshToken);
  }

  @Override
  public int hashCode() {
    return Objects.hash(grantType, login, password, refreshToken);
  }

  @SuppressWarnings("StringBufferReplaceableByString")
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

