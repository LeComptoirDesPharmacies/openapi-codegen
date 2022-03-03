package org.openapitools.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.openapitools.model.ModeA;
import org.openapitools.model.ModeB;
import org.openapitools.jackson.nullable.JsonNullable;
import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * AnyMode
 */

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "distributionType", visible = true)
@JsonSubTypes({
  @JsonSubTypes.Type(value = ModeA.class, name = "A"),
  @JsonSubTypes.Type(value = ModeB.class, name = "B"),
})

public class AnyMode   {
  @JsonProperty("distributionType")
  private String distributionType;

  @JsonProperty("anyPropA")
  private String anyPropA;

  @JsonProperty("anyPropC")
  private String anyPropC;

  public AnyMode distributionType(String distributionType) {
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

  public AnyMode anyPropA(String anyPropA) {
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

  public AnyMode anyPropC(String anyPropC) {
    this.anyPropC = anyPropC;
    return this;
  }

  /**
   * Get anyPropC
   * @return anyPropC
  */
  @ApiModelProperty(required = true, value = "")
  @NotNull


  public String getAnyPropC() {
    return anyPropC;
  }

  public void setAnyPropC(String anyPropC) {
    this.anyPropC = anyPropC;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AnyMode anyMode = (AnyMode) o;
    return Objects.equals(this.distributionType, anyMode.distributionType) &&
        Objects.equals(this.anyPropA, anyMode.anyPropA) &&
        Objects.equals(this.anyPropC, anyMode.anyPropC);
  }

  @Override
  public int hashCode() {
    return Objects.hash(distributionType, anyPropA, anyPropC);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AnyMode {\n");
    
    sb.append("    distributionType: ").append(toIndentedString(distributionType)).append("\n");
    sb.append("    anyPropA: ").append(toIndentedString(anyPropA)).append("\n");
    sb.append("    anyPropC: ").append(toIndentedString(anyPropC)).append("\n");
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

