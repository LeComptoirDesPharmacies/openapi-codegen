package org.openapitools.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.openapitools.jackson.nullable.JsonNullable;
import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * ModeAAllOf
 */

public class ModeAAllOf {
  @JsonProperty("anyPropA")
  private String anyPropA;

  public ModeAAllOf anyPropA(String anyPropA) {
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


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ModeAAllOf modeAAllOf = (ModeAAllOf) o;
    return Objects.equals(this.anyPropA, modeAAllOf.anyPropA);
  }

  @Override
  public int hashCode() {
    return Objects.hash(anyPropA);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ModeAAllOf {\n");
    
    sb.append("    anyPropA: ").append(toIndentedString(anyPropA)).append("\n");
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
