package invalidPackageName;

import invalidPackageName.Mode;
import invalidPackageName.ModeBAllOf;
import invalidPackageName.AnyIdentifiedMode;
import invalidPackageName.AnyMode;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.Objects;
/**
 * ModeB
 */

@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class ModeB extends Mode implements AnyIdentifiedMode, AnyMode  {
  @JsonProperty("anyPropC")
  private String anyPropC;

  @JsonProperty("distributionType")
  private String distributionType;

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


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ModeB modeB = (ModeB) o;
    return Objects.equals(anyPropC, modeB.anyPropC) &&
        Objects.equals(distributionType, modeB.distributionType) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(anyPropC, distributionType, super.hashCode());
  }

  @SuppressWarnings("StringBufferReplaceableByString")
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ModeB {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    anyPropC: ").append(toIndentedString(anyPropC)).append("\n");
    sb.append("    distributionType: ").append(toIndentedString(distributionType)).append("\n");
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

