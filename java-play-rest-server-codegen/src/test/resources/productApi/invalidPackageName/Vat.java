package invalidPackageName;

import java.math.BigDecimal;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.Objects;
/**
 * Vat
 */

@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class Vat  {
  @JsonProperty("id")
  private String id;

  @JsonProperty("name")
  private String name;

  @JsonProperty("value")
  private BigDecimal value;

  public Vat id(String id) {
    this.id = id;
    return this;
  }

   /**
   * Vat Id
   * @return id
  **/
    public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public Vat name(String name) {
    this.name = name;
    return this;
  }

   /**
   * Vat name
   * @return name
  **/
    public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public Vat value(BigDecimal value) {
    this.value = value;
    return this;
  }

   /**
   * Vat value
   * @return value
  **/
    public BigDecimal getValue() {
    return value;
  }

  public void setValue(BigDecimal value) {
    this.value = value;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Vat vat = (Vat) o;
    return Objects.equals(id, vat.id) &&
        Objects.equals(name, vat.name) &&
        Objects.equals(value, vat.value);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, name, value);
  }

  @SuppressWarnings("StringBufferReplaceableByString")
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Vat {\n");
    
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    value: ").append(toIndentedString(value)).append("\n");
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

