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
 * ModeA
 */

@Generated(value = "fr.lcdp.codegen.SpringCloudFeignClientCodegen", comments = "Generator version: 7.22.0")
public class ModeA implements AnyMode {

  private String distributionType;

  private String anyPropA;

  public ModeA() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public ModeA(String distributionType, String anyPropA) {
    this.distributionType = distributionType;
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

  public ModeA anyPropA(String anyPropA) {
    this.anyPropA = anyPropA;
    return this;
  }

  /**
   * Get anyPropA
   * @return anyPropA
   */
  @NotNull 
  @Schema(name = "anyPropA", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("anyPropA")
  public String getAnyPropA() {
    return anyPropA;
  }

  @JsonProperty("anyPropA")
  public void setAnyPropA(String anyPropA) {
    this.anyPropA = anyPropA;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ModeA modeA = (ModeA) o;
    return Objects.equals(this.distributionType, modeA.distributionType) &&
        Objects.equals(this.anyPropA, modeA.anyPropA);
  }

  @Override
  public int hashCode() {
    return Objects.hash(distributionType, anyPropA);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ModeA {\n");
    sb.append("    distributionType: ").append(toIndentedString(distributionType)).append("\n");
    sb.append("    anyPropA: ").append(toIndentedString(anyPropA)).append("\n");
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

