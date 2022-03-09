package org.openapitools.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.openapitools.model.Mode;
import org.openapitools.model.ModeAAllOf;
import org.openapitools.model.AnyMode;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import org.openapitools.jackson.nullable.JsonNullable;
import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * ModeA
 */

public class ModeA extends Mode implements AnyMode  {
  @JsonProperty("anyPropA")
  private String anyPropA;

  @JsonProperty("distributionType")
  private String distributionType;

  public ModeA anyPropA(String anyPropA) {
    this.anyPropA = anyPropA;
    return this;
  }

  /**
   * Get anyPropA
   * @return anyPropA
  */
  @ApiModelProperty(required = true, value = "")
  @NotNull


  public String getAnyPropA() {
    return anyPropA;
  }

  public void setAnyPropA(String anyPropA) {
    this.anyPropA = anyPropA;
  }

  public ModeA distributionType(String distributionType) {
    this.distributionType = distributionType;
    return this;
  }

  /**
   * Type of distribution
   * @return distributionType
  */
  @ApiModelProperty(required = true, value = "Type of distribution")
  @NotNull

@Pattern(regexp="^(A|B|C)$") 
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
    ModeA modeA = (ModeA) o;
    return Objects.equals(this.anyPropA, modeA.anyPropA) &&
        Objects.equals(this.distributionType, modeA.distributionType) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(anyPropA, distributionType, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ModeA {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    anyPropA: ").append(toIndentedString(anyPropA)).append("\n");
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
