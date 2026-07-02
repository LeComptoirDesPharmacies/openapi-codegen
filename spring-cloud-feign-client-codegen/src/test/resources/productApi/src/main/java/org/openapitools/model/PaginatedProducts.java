package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.openapitools.model.PagingMetadata;
import org.openapitools.model.Product;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * PaginatedProducts
 */

@Generated(value = "fr.lcdp.codegen.SpringCloudFeignClientCodegen", comments = "Generator version: 7.22.0")
public class PaginatedProducts {

  private PagingMetadata metadata;

  @Valid
  private List<@Valid Product> records = new ArrayList<>();

  public PaginatedProducts() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public PaginatedProducts(PagingMetadata metadata, List<@Valid Product> records) {
    this.metadata = metadata;
    this.records = records;
  }

  public PaginatedProducts metadata(PagingMetadata metadata) {
    this.metadata = metadata;
    return this;
  }

  /**
   * Get metadata
   * @return metadata
   */
  @NotNull @Valid 
  @Schema(name = "metadata", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("metadata")
  public PagingMetadata getMetadata() {
    return metadata;
  }

  @JsonProperty("metadata")
  public void setMetadata(PagingMetadata metadata) {
    this.metadata = metadata;
  }

  public PaginatedProducts records(List<@Valid Product> records) {
    this.records = records;
    return this;
  }

  public PaginatedProducts addRecordsItem(Product recordsItem) {
    if (this.records == null) {
      this.records = new ArrayList<>();
    }
    this.records.add(recordsItem);
    return this;
  }

  /**
   * Get records
   * @return records
   */
  @NotNull @Valid 
  @Schema(name = "records", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("records")
  public List<@Valid Product> getRecords() {
    return records;
  }

  @JsonProperty("records")
  public void setRecords(List<@Valid Product> records) {
    this.records = records;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PaginatedProducts paginatedProducts = (PaginatedProducts) o;
    return Objects.equals(this.metadata, paginatedProducts.metadata) &&
        Objects.equals(this.records, paginatedProducts.records);
  }

  @Override
  public int hashCode() {
    return Objects.hash(metadata, records);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PaginatedProducts {\n");
    sb.append("    metadata: ").append(toIndentedString(metadata)).append("\n");
    sb.append("    records: ").append(toIndentedString(records)).append("\n");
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

