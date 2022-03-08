package org.openapitools.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.openapitools.model.ModeB;
import org.openapitools.model.ModeC;
import org.openapitools.jackson.nullable.JsonNullable;
import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * AnyIdentifiedMode
 */

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "distributionType", visible = true)
@JsonSubTypes({
  @JsonSubTypes.Type(value = ModeC.class, name = "A"),
  @JsonSubTypes.Type(value = ModeB.class, name = "B"),
})

public class AnyIdentifiedMode   {
  @JsonProperty("distributionType")
  private String distributionType;

  @JsonProperty("anyPropB")
  private String anyPropB;

  @JsonProperty("anyPropC")
  private String anyPropC;

  public AnyIdentifiedMode distributionType(String distributionType) {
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

  public AnyIdentifiedMode anyPropB(String anyPropB) {
    this.anyPropB = anyPropB;
    return this;
  }

  /**
   * Get anyPropB
   * @return anyPropB
  */
  @ApiModelProperty(required = true, value = "")
  @NotNull


  public String getAnyPropB() {
    return anyPropB;
  }

  public void setAnyPropB(String anyPropB) {
    this.anyPropB = anyPropB;
  }

  public AnyIdentifiedMode anyPropC(String anyPropC) {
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
    AnyIdentifiedMode anyIdentifiedMode = (AnyIdentifiedMode) o;
    return Objects.equals(this.distributionType, anyIdentifiedMode.distributionType) &&
        Objects.equals(this.anyPropB, anyIdentifiedMode.anyPropB) &&
        Objects.equals(this.anyPropC, anyIdentifiedMode.anyPropC);
  }

  @Override
  public int hashCode() {
    return Objects.hash(distributionType, anyPropB, anyPropC);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AnyIdentifiedMode {\n");
    
    sb.append("    distributionType: ").append(toIndentedString(distributionType)).append("\n");
    sb.append("    anyPropB: ").append(toIndentedString(anyPropB)).append("\n");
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

