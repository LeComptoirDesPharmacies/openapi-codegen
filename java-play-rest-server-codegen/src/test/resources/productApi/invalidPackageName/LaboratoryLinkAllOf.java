package invalidPackageName;

import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.Objects;
/**
 * LaboratoryLinkAllOf
 */

@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class LaboratoryLinkAllOf  {
  @JsonProperty("id")
  private Long id;

  @JsonProperty("name")
  private String name;

  public LaboratoryLinkAllOf id(Long id) {
    this.id = id;
    return this;
  }

   /**
   * Identifier of the laboratory
   * @return id
  **/
    public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public LaboratoryLinkAllOf name(String name) {
    this.name = name;
    return this;
  }

   /**
   * Name of the laboratory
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
    LaboratoryLinkAllOf laboratoryLinkAllOf = (LaboratoryLinkAllOf) o;
    return Objects.equals(id, laboratoryLinkAllOf.id) &&
        Objects.equals(name, laboratoryLinkAllOf.name);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, name);
  }

  @SuppressWarnings("StringBufferReplaceableByString")
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class LaboratoryLinkAllOf {\n");
    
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

