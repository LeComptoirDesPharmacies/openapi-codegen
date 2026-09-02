package apimodels;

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
import javax.validation.Valid;
/**
 * ModeC
 */
@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayRestServerCodegen", comments = "Generator version: 7.25.0")
@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class ModeC  implements AnyIdentifiedMode {
  @JsonProperty("distributionType")
  private  @NotNull @Pattern(regexp="^(A|B|C)$") String distributionType;

  @JsonProperty("anyPropB")
  private  @NotNull String anyPropB;

  public ModeC distributionType(String distributionType) {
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

  public ModeC anyPropB(String anyPropB) {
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
    ModeC modeC = (ModeC) o;
    return Objects.equals(distributionType, modeC.distributionType) &&
        Objects.equals(anyPropB, modeC.anyPropB);
  }

  @Override
  public int hashCode() {
    return Objects.hash(distributionType, anyPropB);
  }

  @SuppressWarnings("StringBufferReplaceableByString")
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ModeC {\n");
    
    sb.append("    distributionType: ").append(toIndentedString(distributionType)).append("\n");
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

