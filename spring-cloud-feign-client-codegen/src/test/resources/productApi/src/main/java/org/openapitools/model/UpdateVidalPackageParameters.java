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
 * UpdateVidalPackageParameters
 */

public class UpdateVidalPackageParameters {
  @JsonProperty("vidalPackageId")
  private Long vidalPackageId;

  public UpdateVidalPackageParameters vidalPackageId(Long vidalPackageId) {
    this.vidalPackageId = vidalPackageId;
    return this;
  }

  /**
   * Vidal package to set
   * @return vidalPackageId
  */
  @ApiModelProperty(value = "Vidal package to set")


  public Long getVidalPackageId() {
    return vidalPackageId;
  }

  public void setVidalPackageId(Long vidalPackageId) {
    this.vidalPackageId = vidalPackageId;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UpdateVidalPackageParameters updateVidalPackageParameters = (UpdateVidalPackageParameters) o;
    return Objects.equals(this.vidalPackageId, updateVidalPackageParameters.vidalPackageId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(vidalPackageId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UpdateVidalPackageParameters {\n");
    
    sb.append("    vidalPackageId: ").append(toIndentedString(vidalPackageId)).append("\n");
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
