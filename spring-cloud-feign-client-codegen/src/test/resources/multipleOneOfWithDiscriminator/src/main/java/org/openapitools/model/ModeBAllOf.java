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
 * ModeBAllOf
 */

public class ModeBAllOf {
  @JsonProperty("anyPropC")
  private String anyPropC;

  public ModeBAllOf anyPropC(String anyPropC) {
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
    ModeBAllOf modeBAllOf = (ModeBAllOf) o;
    return Objects.equals(this.anyPropC, modeBAllOf.anyPropC);
  }

  @Override
  public int hashCode() {
    return Objects.hash(anyPropC);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ModeBAllOf {\n");
    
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
