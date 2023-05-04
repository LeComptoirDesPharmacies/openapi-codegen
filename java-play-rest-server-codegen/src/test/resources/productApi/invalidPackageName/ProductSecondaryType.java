package invalidPackageName;

import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.Objects;
/**
 * ProductSecondaryType
 */

@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class ProductSecondaryType  {
  @JsonProperty("id")
  private String id;

  @JsonProperty("name")
  private String name;

  public ProductSecondaryType id(String id) {
    this.id = id;
    return this;
  }

   /**
   * Id of the product secondary type
   * @return id
  **/
    public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public ProductSecondaryType name(String name) {
    this.name = name;
    return this;
  }

   /**
   * Readable name for display
   * @return name
  **/
    public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ProductSecondaryType productSecondaryType = (ProductSecondaryType) o;
    return Objects.equals(id, productSecondaryType.id) &&
        Objects.equals(name, productSecondaryType.name);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, name);
  }

  @SuppressWarnings("StringBufferReplaceableByString")
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ProductSecondaryType {\n");
    
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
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

