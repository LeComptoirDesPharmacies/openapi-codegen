package invalidPackageName;

import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.Objects;
/**
 * All information about current and available pages
 */

@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class PagingMetadata  {
  @JsonProperty("page")
  private Integer page;

  @JsonProperty("perPage")
  private Integer perPage;

  @JsonProperty("totalVisible")
  private Integer totalVisible;

  @JsonProperty("totalFound")
  private Integer totalFound;

  public PagingMetadata page(Integer page) {
    this.page = page;
    return this;
  }

   /**
   * Current page requested. Start at 0.
   * minimum: 0
   * @return page
  **/
    public Integer getPage() {
    return page;
  }

  public void setPage(Integer page) {
    this.page = page;
  }

  public PagingMetadata perPage(Integer perPage) {
    this.perPage = perPage;
    return this;
  }

   /**
   * Number of item per page
   * minimum: 1
   * @return perPage
  **/
    public Integer getPerPage() {
    return perPage;
  }

  public void setPerPage(Integer perPage) {
    this.perPage = perPage;
  }

  public PagingMetadata totalVisible(Integer totalVisible) {
    this.totalVisible = totalVisible;
    return this;
  }

   /**
   * Total number of item visible by the client in the request
   * minimum: 0
   * @return totalVisible
  **/
    public Integer getTotalVisible() {
    return totalVisible;
  }

  public void setTotalVisible(Integer totalVisible) {
    this.totalVisible = totalVisible;
  }

  public PagingMetadata totalFound(Integer totalFound) {
    this.totalFound = totalFound;
    return this;
  }

   /**
   * Total number of item found in database
   * minimum: 0
   * @return totalFound
  **/
    public Integer getTotalFound() {
    return totalFound;
  }

  public void setTotalFound(Integer totalFound) {
    this.totalFound = totalFound;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PagingMetadata pagingMetadata = (PagingMetadata) o;
    return Objects.equals(page, pagingMetadata.page) &&
        Objects.equals(perPage, pagingMetadata.perPage) &&
        Objects.equals(totalVisible, pagingMetadata.totalVisible) &&
        Objects.equals(totalFound, pagingMetadata.totalFound);
  }

  @Override
  public int hashCode() {
    return Objects.hash(page, perPage, totalVisible, totalFound);
  }

  @SuppressWarnings("StringBufferReplaceableByString")
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PagingMetadata {\n");
    
    sb.append("    page: ").append(toIndentedString(page)).append("\n");
    sb.append("    perPage: ").append(toIndentedString(perPage)).append("\n");
    sb.append("    totalVisible: ").append(toIndentedString(totalVisible)).append("\n");
    sb.append("    totalFound: ").append(toIndentedString(totalFound)).append("\n");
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

