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
 * ImportReport
 */

@Generated(value = "fr.lcdp.codegen.SpringCloudFeignClientCodegen", comments = "Generator version: 7.25.0")
public class ImportReport {

  private @Nullable Integer imported;

  private @Nullable Integer failed;

  public ImportReport imported(@Nullable Integer imported) {
    this.imported = imported;
    return this;
  }

  /**
   * Get imported
   * @return imported
   */
  
  @Schema(name = "imported", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("imported")
  public @Nullable Integer getImported() {
    return imported;
  }

  @JsonProperty("imported")
  public void setImported(@Nullable Integer imported) {
    this.imported = imported;
  }

  public ImportReport failed(@Nullable Integer failed) {
    this.failed = failed;
    return this;
  }

  /**
   * Get failed
   * @return failed
   */
  
  @Schema(name = "failed", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("failed")
  public @Nullable Integer getFailed() {
    return failed;
  }

  @JsonProperty("failed")
  public void setFailed(@Nullable Integer failed) {
    this.failed = failed;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ImportReport importReport = (ImportReport) o;
    return Objects.equals(this.imported, importReport.imported) &&
        Objects.equals(this.failed, importReport.failed);
  }

  @Override
  public int hashCode() {
    return Objects.hash(imported, failed);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ImportReport {\n");
    sb.append("    imported: ").append(toIndentedString(imported)).append("\n");
    sb.append("    failed: ").append(toIndentedString(failed)).append("\n");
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

