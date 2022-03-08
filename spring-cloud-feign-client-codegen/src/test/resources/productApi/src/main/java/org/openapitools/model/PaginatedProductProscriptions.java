package org.openapitools.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.util.ArrayList;
import java.util.List;
import org.openapitools.model.PaginatedObject;
import org.openapitools.model.PaginatedProductProscriptionsAllOf;
import org.openapitools.model.PagingMetadata;
import org.openapitools.model.ProductProscription;
import org.openapitools.jackson.nullable.JsonNullable;
import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * PaginatedProductProscriptions
 */

public class PaginatedProductProscriptions extends PaginatedObject {
  @JsonProperty("records")
  @Valid
  private List<ProductProscription> records = new ArrayList<>();

  public PaginatedProductProscriptions records(List<ProductProscription> records) {
    this.records = records;
    return this;
  }

  public PaginatedProductProscriptions addRecordsItem(ProductProscription recordsItem) {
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

  public List<ProductProscription> getRecords() {
    return records;
  }

  public void setRecords(List<ProductProscription> records) {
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
    PaginatedProductProscriptions paginatedProductProscriptions = (PaginatedProductProscriptions) o;
    return Objects.equals(this.records, paginatedProductProscriptions.records) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(records, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PaginatedProductProscriptions {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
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
