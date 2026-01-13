package apimodels;

import apimodels.Mode;
import apimodels.AnyIdentifiedMode;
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
 * ModeC
 */
@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayRestServerCodegen", comments = "Generator version: 7.18.0")
@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class ModeC extends Mode implements AnyIdentifiedMode {
  @JsonProperty("anyPropB")
    @NotNull
                          
              private     JsonNullable<String>
 anyPropB;

  public ModeC anyPropB(String anyPropB) {
    this.anyPropB = anyPropB;
    return this;
  }

   /**
   * Get anyPropB
   * @return anyPropB
  **/
  @NotNull

  public     JsonNullable<String>
 getAnyPropB() {
    return anyPropB;
  }

  public void setAnyPropB(    JsonNullable<String>
 anyPropB) {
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
    ModeC modeC = (ModeC) o;
    return Objects.equals(anyPropB, modeC.anyPropB) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(anyPropB, super.hashCode());
  }

  @SuppressWarnings("StringBufferReplaceableByString")
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ModeC {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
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

