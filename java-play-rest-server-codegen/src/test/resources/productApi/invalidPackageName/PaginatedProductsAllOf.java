package invalidPackageName;

import invalidPackageName.Product;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.Objects;
/**
 * PaginatedProductsAllOf
 */

@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class PaginatedProductsAllOf  {
  @JsonProperty("records")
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
    PaginatedProductsAllOf paginatedProductsAllOf = (PaginatedProductsAllOf) o;
    return Objects.equals(records, paginatedProductsAllOf.records);
  }

  @Override
  public int hashCode() {
    return Objects.hash(records);
  }

  @SuppressWarnings("StringBufferReplaceableByString")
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

