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
 * ProductProscriptionCreationParameters
 */

@Generated(value = "fr.lcdp.codegen.SpringCloudFeignClientCodegen", comments = "Generator version: 7.6.0")
public class ProductProscriptionCreationParameters {

  private String batch;

  public ProductProscriptionCreationParameters batch(String batch) {
    this.batch = batch;
    return this;
  }

  /**
   * The batch value
   * @return batch
  */
  
  @Schema(name = "batch", description = "The batch value", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("batch")
  public String getBatch() {
    return batch;
  }

  public void setBatch(String batch) {
    this.batch = batch;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ProductProscriptionCreationParameters productProscriptionCreationParameters = (ProductProscriptionCreationParameters) o;
    return Objects.equals(this.batch, productProscriptionCreationParameters.batch);
  }

  @Override
  public int hashCode() {
    return Objects.hash(batch);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ProductProscriptionCreationParameters {\n");
    sb.append("    batch: ").append(toIndentedString(batch)).append("\n");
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

