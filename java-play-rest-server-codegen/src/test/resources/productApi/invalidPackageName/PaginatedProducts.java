package invalidPackageName;

import invalidPackageName.PaginatedObject;
import invalidPackageName.PaginatedProductsAllOf;
import invalidPackageName.PagingMetadata;
import invalidPackageName.Product;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.Objects;
/**
 * PaginatedProducts
 */

@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class PaginatedProducts extends PaginatedObject {
  @JsonProperty("records")
  private List<Product> records = new ArrayList<>();

  public PaginatedProducts records(List<Product> records) {
    this.records = records;
    return this;
  }

  public PaginatedProducts addRecordsItem(Product recordsItem) {
    this.records.add(recordsItem);
    return this;
  }

   /**
   * Get records
   * @return records
  **/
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
    PaginatedProducts paginatedProducts = (PaginatedProducts) o;
    return Objects.equals(records, paginatedProducts.records) &&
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
    sb.append("class PaginatedProducts {\n");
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

