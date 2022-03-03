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
 * ModeCAllOf
 */

public class ModeCAllOf {
  @JsonProperty("anyPropB")
  private String anyPropB;

  public ModeCAllOf anyPropB(String anyPropB) {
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


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ModeCAllOf modeCAllOf = (ModeCAllOf) o;
    return Objects.equals(this.anyPropB, modeCAllOf.anyPropB);
  }

  @Override
  public int hashCode() {
    return Objects.hash(anyPropB);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ModeCAllOf {\n");
    
    sb.append("    anyPropB: ").append(toIndentedString(anyPropB)).append("\n");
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
