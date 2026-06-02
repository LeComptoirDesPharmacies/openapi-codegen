package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * UpdateVidalPackageParameters
 */

@Generated(value = "fr.lcdp.codegen.SpringCloudFeignClientCodegen", comments = "Generator version: 7.22.0")
public class UpdateVidalPackageParameters {

  private @Nullable Long vidalPackageId;

  public UpdateVidalPackageParameters vidalPackageId(@Nullable Long vidalPackageId) {
    this.vidalPackageId = vidalPackageId;
    return this;
  }

  /**
   * Vidal package to set
   * @return vidalPackageId
   */
  
  @Schema(name = "vidalPackageId", description = "Vidal package to set", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("vidalPackageId")
  public @Nullable Long getVidalPackageId() {
    return vidalPackageId;
  }

  @JsonProperty("vidalPackageId")
  public void setVidalPackageId(@Nullable Long vidalPackageId) {
    this.vidalPackageId = vidalPackageId;
  }

  @Override
  public boolean equals(Object o) {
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
  private String toIndentedString(@Nullable Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }
}

