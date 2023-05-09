package invalidPackageName;

import invalidPackageName.AnyAuthenticationCredential;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;
import java.util.Objects;
/**
 * RefreshSessionCredential
 */
@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayRestServerCodegen")
@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class RefreshSessionCredential implements AnyAuthenticationCredential {
  private String grantType;

  private String refreshToken;

  public RefreshSessionCredential grantType(String grantType) {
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

  public RefreshSessionCredential refreshToken(String refreshToken) {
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
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RefreshSessionCredential refreshSessionCredential = (RefreshSessionCredential) o;
    return Objects.equals(grantType, refreshSessionCredential.grantType) &&
        Objects.equals(refreshToken, refreshSessionCredential.refreshToken);
  }

  @Override
  public int hashCode() {
    return Objects.hash(grantType, refreshToken);
  }

  @SuppressWarnings("StringBufferReplaceableByString")
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RefreshSessionCredential {\n");
    
    sb.append("    grantType: ").append(toIndentedString(grantType)).append("\n");
    sb.append("    refreshToken: ").append(toIndentedString(refreshToken)).append("\n");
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

