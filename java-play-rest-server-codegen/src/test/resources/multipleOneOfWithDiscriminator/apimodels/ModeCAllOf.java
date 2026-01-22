package apimodels;

import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.Objects;
import javax.validation.constraints.*;
import javax.validation.Valid;
/**
 * ModeCAllOf
 */
@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayRestServerCodegen")
@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
-
public class ModeCAllOf   {
  @JsonProperty("anyPropB")
  @NotNull


  private String anyPropB;

  public ModeCAllOf anyPropB(String anyPropB) {
    this.anyPropB = anyPropB;
    return this;
  }

   /**
   * Get anyPropB
   * @return anyPropB
  **/
  public String getAnyPropB() {
    return anyPropB;
  }

  public void setAnyPropB(String anyPropB) {
    this.anyPropB = anyPropB;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ModeCAllOf modeCAllOf = (ModeCAllOf) o;
    return Objects.equals(anyPropB, modeCAllOf.anyPropB);
  }

  @Override
  public int hashCode() {
    return Objects.hash(anyPropB);
  }

  @SuppressWarnings("StringBufferReplaceableByString")
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ModeCAllOf {\n");
    
    sb.append("    anyPropB: ").append(toIndentedString(anyPropB)).append("\n");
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

