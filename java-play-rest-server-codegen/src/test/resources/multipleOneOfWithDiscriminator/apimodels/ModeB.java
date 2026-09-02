package apimodels;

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
import javax.validation.Valid;
/**
 * ModeB
 */
@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayRestServerCodegen", comments = "Generator version: 7.25.0")
@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class ModeB  implements AnyIdentifiedMode, AnyMode {
  @JsonProperty("distributionType")
  private  @NotNull @Pattern(regexp="^(A|B|C)$") String distributionType;

  @JsonProperty("anyPropC")
  private  @NotNull String anyPropC;

  public ModeB distributionType(String distributionType) {
    this.distributionType = distributionType;
    return this;
  }

   /**
   * Type of distribution
   * @return distributionType
  **/
  public String getDistributionType() {
    return distributionType;
  }

  public void setDistributionType(String distributionType) {
    this.distributionType = distributionType;
  }

  public ModeB anyPropC(String anyPropC) {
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
    ModeB modeB = (ModeB) o;
    return Objects.equals(distributionType, modeB.distributionType) &&
        Objects.equals(anyPropC, modeB.anyPropC);
  }

  @Override
  public int hashCode() {
    return Objects.hash(distributionType, anyPropC);
  }

  @SuppressWarnings("StringBufferReplaceableByString")
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ModeB {\n");
    
    sb.append("    distributionType: ").append(toIndentedString(distributionType)).append("\n");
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

