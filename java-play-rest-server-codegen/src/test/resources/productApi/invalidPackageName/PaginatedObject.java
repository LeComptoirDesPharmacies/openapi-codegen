package invalidPackageName;

import invalidPackageName.PagingMetadata;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.Objects;
/**
 * An object which is not complete (only a specific page is available)
 */

@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class PaginatedObject  {
  @JsonProperty("metadata")
  private PagingMetadata metadata;

  public PaginatedObject metadata(PagingMetadata metadata) {
    this.metadata = metadata;
    return this;
  }

   /**
   * Get metadata
   * @return metadata
  **/
    public PagingMetadata getMetadata() {
    return metadata;
  }

  public void setMetadata(PagingMetadata metadata) {
    this.metadata = metadata;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PaginatedObject paginatedObject = (PaginatedObject) o;
    return Objects.equals(metadata, paginatedObject.metadata);
  }

  @Override
  public int hashCode() {
    return Objects.hash(metadata);
  }

  @SuppressWarnings("StringBufferReplaceableByString")
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PaginatedObject {\n");
    
    sb.append("    metadata: ").append(toIndentedString(metadata)).append("\n");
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

