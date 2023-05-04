package invalidPackageName;

import java.net.URI;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.Objects;
/**
 * A base type of objects representing links to resources.
 */

@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class HttpLink  {
  @JsonProperty("href")
  private URI href;

  public HttpLink href(URI href) {
    this.href = href;
    return this;
  }

   /**
   * Any URI that is using http or https protocol
   * @return href
  **/
    public URI getHref() {
    return href;
  }

  public void setHref(URI href) {
    this.href = href;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    HttpLink httpLink = (HttpLink) o;
    return Objects.equals(href, httpLink.href);
  }

  @Override
  public int hashCode() {
    return Objects.hash(href);
  }

  @SuppressWarnings("StringBufferReplaceableByString")
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class HttpLink {\n");
    
    sb.append("    href: ").append(toIndentedString(href)).append("\n");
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

