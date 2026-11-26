package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import org.springframework.lang.Nullable;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * ModeB
 */

@Generated(value = "fr.lcdp.codegen.SpringCloudFeignClientCodegen", comments = "Generator version: 7.26.0")
public class ModeB implements AnyIdentifiedMode, AnyMode {

  private String distributionType;

  private String anyPropC;

  public ModeB() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public ModeB(String distributionType, String anyPropC) {
    this.distributionType = distributionType;
    this.anyPropC = anyPropC;
  }

  public ModeB distributionType(String distributionType) {
    this.distributionType = distributionType;
    return this;
  }

  /**
   * Type of distribution
   * @return distributionType
   */
  @NotNull @Pattern(regexp = "^(A|B|C)$") 
  @Schema(name = "distributionType", description = "Type of distribution", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("distributionType")
  public String getDistributionType() {
    return distributionType;
  }

  @JsonProperty("distributionType")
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
   */
  @NotNull 
  @Schema(name = "anyPropC", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("anyPropC")
  public String getAnyPropC() {
    return anyPropC;
  }

  @JsonProperty("anyPropC")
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
    return Objects.equals(this.distributionType, modeB.distributionType) &&
        Objects.equals(this.anyPropC, modeB.anyPropC);
  }

  @Override
  public int hashCode() {
    return Objects.hash(distributionType, anyPropC);
  }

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
  private String toIndentedString(@Nullable Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }
}

