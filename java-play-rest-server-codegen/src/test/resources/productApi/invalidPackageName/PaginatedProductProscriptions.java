package invalidPackageName;

import invalidPackageName.PaginatedObject;
import invalidPackageName.PaginatedProductProscriptionsAllOf;
import invalidPackageName.PagingMetadata;
import invalidPackageName.ProductProscription;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.Objects;
/**
 * PaginatedProductProscriptions
 */

@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class PaginatedProductProscriptions extends PaginatedObject {
  @JsonProperty("records")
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
  **/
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
    return Objects.equals(records, paginatedProductProscriptions.records) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(records, super.hashCode());
  }

  @SuppressWarnings("StringBufferReplaceableByString")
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

