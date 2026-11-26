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
 * Order
 */

@Generated(value = "fr.lcdp.codegen.SpringCloudFeignClientCodegen", comments = "Generator version: 7.26.0")
public class Order {

  private @Nullable String reference;

  private @Nullable Double totalIncludingTaxes;

  public Order reference(@Nullable String reference) {
    this.reference = reference;
    return this;
  }

  /**
   * Get reference
   * @return reference
   */
  
  @Schema(name = "reference", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("reference")
  public @Nullable String getReference() {
    return reference;
  }

  @JsonProperty("reference")
  public void setReference(@Nullable String reference) {
    this.reference = reference;
  }

  public Order totalIncludingTaxes(@Nullable Double totalIncludingTaxes) {
    this.totalIncludingTaxes = totalIncludingTaxes;
    return this;
  }

  /**
   * Get totalIncludingTaxes
   * @return totalIncludingTaxes
   */
  
  @Schema(name = "totalIncludingTaxes", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("totalIncludingTaxes")
  public @Nullable Double getTotalIncludingTaxes() {
    return totalIncludingTaxes;
  }

  @JsonProperty("totalIncludingTaxes")
  public void setTotalIncludingTaxes(@Nullable Double totalIncludingTaxes) {
    this.totalIncludingTaxes = totalIncludingTaxes;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Order order = (Order) o;
    return Objects.equals(this.reference, order.reference) &&
        Objects.equals(this.totalIncludingTaxes, order.totalIncludingTaxes);
  }

  @Override
  public int hashCode() {
    return Objects.hash(reference, totalIncludingTaxes);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Order {\n");
    sb.append("    reference: ").append(toIndentedString(reference)).append("\n");
    sb.append("    totalIncludingTaxes: ").append(toIndentedString(totalIncludingTaxes)).append("\n");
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

