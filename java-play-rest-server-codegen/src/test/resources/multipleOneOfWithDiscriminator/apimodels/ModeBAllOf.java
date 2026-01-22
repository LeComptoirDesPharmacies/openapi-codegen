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
 * ModeBAllOf
 */
@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayRestServerCodegen")
@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
-
public class ModeBAllOf   {
  @JsonProperty("anyPropC")
  @NotNull


  private String anyPropC;

  public ModeBAllOf anyPropC(String anyPropC) {
    this.anyPropC = anyPropC;
    return this;
  }

   /**
   * Get anyPropC
   * @return anyPropC
  **/
  public String getAnyPropC() {
    return anyPropC;
  }

  public void setAnyPropC(String anyPropC) {
    this.anyPropC = anyPropC;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ModeBAllOf modeBAllOf = (ModeBAllOf) o;
    return Objects.equals(anyPropC, modeBAllOf.anyPropC);
  }

  @Override
  public int hashCode() {
    return Objects.hash(anyPropC);
  }

  @SuppressWarnings("StringBufferReplaceableByString")
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ModeBAllOf {\n");
    
    sb.append("    anyPropC: ").append(toIndentedString(anyPropC)).append("\n");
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

