package apimodels;

import apimodels.Mode;
import apimodels.AnyIdentifiedMode;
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
 * ModeB
 */
@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayRestServerCodegen", comments = "Generator version: 7.18.0")
@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class ModeB extends Mode implements AnyIdentifiedMode, AnyMode {
  @JsonProperty("anyPropC")
    @NotNull
                          
              private     JsonNullable<String>
 anyPropC;

  public ModeB anyPropC(String anyPropC) {
    this.anyPropC = anyPropC;
    return this;
  }

   /**
   * Get anyPropC
   * @return anyPropC
  **/
  @NotNull

  public     JsonNullable<String>
 getAnyPropC() {
    return anyPropC;
  }

  public void setAnyPropC(    JsonNullable<String>
 anyPropC) {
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
    ModeB modeB = (ModeB) o;
    return Objects.equals(anyPropC, modeB.anyPropC) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(anyPropC, super.hashCode());
  }

  @SuppressWarnings("StringBufferReplaceableByString")
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ModeB {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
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

