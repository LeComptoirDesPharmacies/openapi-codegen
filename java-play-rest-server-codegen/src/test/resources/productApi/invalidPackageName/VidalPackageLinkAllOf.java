package invalidPackageName;

import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.Objects;
/**
 * VidalPackageLinkAllOf
 */

@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class VidalPackageLinkAllOf  {
  @JsonProperty("id")
  private Long id;

  public VidalPackageLinkAllOf id(Long id) {
    this.id = id;
    return this;
  }

   /**
   * Identifier of the vidal package
   * @return id
  **/
    public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    VidalPackageLinkAllOf vidalPackageLinkAllOf = (VidalPackageLinkAllOf) o;
    return Objects.equals(id, vidalPackageLinkAllOf.id);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id);
  }

  @SuppressWarnings("StringBufferReplaceableByString")
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class VidalPackageLinkAllOf {\n");
    
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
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

