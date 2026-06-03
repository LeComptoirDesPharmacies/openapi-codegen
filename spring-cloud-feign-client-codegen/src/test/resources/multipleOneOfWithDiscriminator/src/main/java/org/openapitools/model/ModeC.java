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
 * ModeC
 */

@Generated(value = "fr.lcdp.codegen.SpringCloudFeignClientCodegen", comments = "Generator version: 7.22.0")
public class ModeC implements AnyIdentifiedMode {

  private String distributionType;

  private String anyPropB;

  public ModeC() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public ModeC(String distributionType, String anyPropB) {
    this.distributionType = distributionType;
    this.anyPropB = anyPropB;
  }

  public ModeC distributionType(String distributionType) {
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

  public ModeC anyPropB(String anyPropB) {
    this.anyPropB = anyPropB;
    return this;
  }

  /**
   * Get anyPropB
   * @return anyPropB
   */
  @NotNull 
  @Schema(name = "anyPropB", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("anyPropB")
  public String getAnyPropB() {
    return anyPropB;
  }

  @JsonProperty("anyPropB")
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
    return Objects.equals(this.distributionType, modeC.distributionType) &&
        Objects.equals(this.anyPropB, modeC.anyPropB);
  }

  @Override
  public int hashCode() {
    return Objects.hash(distributionType, anyPropB);
  }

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
  private String toIndentedString(@Nullable Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }
}

