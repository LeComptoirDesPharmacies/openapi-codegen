package invalidPackageName;

import invalidPackageName.Mode;
import invalidPackageName.ModeCAllOf;
import invalidPackageName.AnyIdentifiedMode;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.Objects;
/**
 * ModeC
 */

@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class ModeC extends Mode implements AnyIdentifiedMode  {
  @JsonProperty("anyPropB")
  private String anyPropB;

  @JsonProperty("distributionType")
  private String distributionType;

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


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ModeC modeC = (ModeC) o;
    return Objects.equals(anyPropB, modeC.anyPropB) &&
        Objects.equals(distributionType, modeC.distributionType) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(anyPropB, distributionType, super.hashCode());
  }

  @SuppressWarnings("StringBufferReplaceableByString")
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ModeC {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    anyPropB: ").append(toIndentedString(anyPropB)).append("\n");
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

