package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import javax.validation.Valid;
import javax.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import javax.annotation.Generated;

/**
 * Mode
 */

@Generated(value = "fr.lcdp.codegen.SpringCloudFeignClientCodegen", comments = "Generator version: 7.6.0")
public class Mode {

  private String distributionType;

  public Mode() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public Mode(String distributionType) {
    this.distributionType = distributionType;
  }

  public Mode distributionType(String distributionType) {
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

  public void setDistributionType(String distributionType) {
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
    return Objects.equals(this.distributionType, mode.distributionType);
  }

  @Override
  public int hashCode() {
    return Objects.hash(distributionType);
  }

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

