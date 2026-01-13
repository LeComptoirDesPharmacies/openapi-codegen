package apimodels;

import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.Objects;
import javax.validation.constraints.*;
/**
 * Mode
 */
@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayRestServerCodegen", comments = "Generator version: 7.18.0")
@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class Mode   {
  @JsonProperty("distributionType")
    @NotNull
      @Pattern(regexp="^(A|B|C)$")
                      
              private     JsonNullable<String>
 distributionType;

  public Mode distributionType(String distributionType) {
    this.distributionType = distributionType;
    return this;
  }

   /**
   * Type of distribution
   * @return distributionType
  **/
  @NotNull
@Pattern(regexp="^(A|B|C)$")

  public     JsonNullable<String>
 getDistributionType() {
    return distributionType;
  }

  public void setDistributionType(    JsonNullable<String>
 distributionType) {
    this.distributionType = distributionType;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Mode mode = (Mode) o;
    return Objects.equals(distributionType, mode.distributionType);
  }

  @Override
  public int hashCode() {
    return Objects.hash(distributionType);
  }

  @SuppressWarnings("StringBufferReplaceableByString")
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Mode {\n");
    
    sb.append("    distributionType: ").append(toIndentedString(distributionType)).append("\n");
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

