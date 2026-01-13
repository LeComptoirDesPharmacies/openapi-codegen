package apimodels;

import apimodels.Mode;
import apimodels.AnyMode;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.Objects;
import javax.validation.constraints.*;
/**
 * ModeA
 */
@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayRestServerCodegen", comments = "Generator version: 7.18.0")
@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class ModeA extends Mode implements AnyMode {
  @JsonProperty("anyPropA")
    @NotNull
                          
              private     JsonNullable<String>
 anyPropA;

  public ModeA anyPropA(String anyPropA) {
    this.anyPropA = anyPropA;
    return this;
  }

   /**
   * Get anyPropA
   * @return anyPropA
  **/
  @NotNull

  public     JsonNullable<String>
 getAnyPropA() {
    return anyPropA;
  }

  public void setAnyPropA(    JsonNullable<String>
 anyPropA) {
    this.anyPropA = anyPropA;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ModeA modeA = (ModeA) o;
    return Objects.equals(anyPropA, modeA.anyPropA) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(anyPropA, super.hashCode());
  }

  @SuppressWarnings("StringBufferReplaceableByString")
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ModeA {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    anyPropA: ").append(toIndentedString(anyPropA)).append("\n");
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

