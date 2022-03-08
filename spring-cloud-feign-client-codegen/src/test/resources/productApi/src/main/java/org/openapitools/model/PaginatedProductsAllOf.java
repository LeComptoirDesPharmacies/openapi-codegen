package org.openapitools.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.util.ArrayList;
import java.util.List;
import org.openapitools.model.Product;
import org.openapitools.jackson.nullable.JsonNullable;
import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * PaginatedProductsAllOf
 */

public class PaginatedProductsAllOf {
  @JsonProperty("records")
  @Valid
  private List<Product> records = new ArrayList<>();

  public PaginatedProductsAllOf records(List<Product> records) {
    this.records = records;
    return this;
  }

  public PaginatedProductsAllOf addRecordsItem(Product recordsItem) {
    this.records.add(recordsItem);
    return this;
  }

  /**
   * Get records
   * @return records
  */
  @ApiModelProperty(required = true, value = "")
  @NotNull

  @Valid

  public List<Product> getRecords() {
    return records;
  }

  public void setRecords(List<Product> records) {
    this.records = records;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PaginatedProductsAllOf paginatedProductsAllOf = (PaginatedProductsAllOf) o;
    return Objects.equals(this.records, paginatedProductsAllOf.records);
  }

  @Override
  public int hashCode() {
    return Objects.hash(records);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PaginatedProductsAllOf {\n");
    
    sb.append("    records: ").append(toIndentedString(records)).append("\n");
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
