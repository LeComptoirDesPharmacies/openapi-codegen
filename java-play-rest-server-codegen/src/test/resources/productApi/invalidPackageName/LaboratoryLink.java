package invalidPackageName;

import invalidPackageName.HttpLink;
import invalidPackageName.LaboratoryLinkAllOf;
import java.net.URI;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.Objects;
/**
 * LaboratoryLink
 */

@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class LaboratoryLink extends HttpLink {
  @JsonProperty("id")
  private Long id;

  @JsonProperty("name")
  private String name;

  public LaboratoryLink id(Long id) {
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

  public LaboratoryLink name(String name) {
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
    LaboratoryLink laboratoryLink = (LaboratoryLink) o;
    return Objects.equals(id, laboratoryLink.id) &&
        Objects.equals(name, laboratoryLink.name) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, name, super.hashCode());
  }

  @SuppressWarnings("StringBufferReplaceableByString")
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class LaboratoryLink {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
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

