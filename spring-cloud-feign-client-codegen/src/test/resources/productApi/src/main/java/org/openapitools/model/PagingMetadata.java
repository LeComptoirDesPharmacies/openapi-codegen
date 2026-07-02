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
 * All information about current and available pages
 */

@Schema(name = "PagingMetadata", description = "All information about current and available pages")
@Generated(value = "fr.lcdp.codegen.SpringCloudFeignClientCodegen", comments = "Generator version: 7.22.0")
public class PagingMetadata {

  private Integer page;

  private Integer perPage;

  private Integer totalVisible;

  private Integer totalFound;

  public PagingMetadata() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public PagingMetadata(Integer page, Integer perPage, Integer totalVisible, Integer totalFound) {
    this.page = page;
    this.perPage = perPage;
    this.totalVisible = totalVisible;
    this.totalFound = totalFound;
  }

  public PagingMetadata page(Integer page) {
    this.page = page;
    return this;
  }

  /**
   * Current page requested. Start at 0.
   * minimum: 0
   * @return page
   */
  @NotNull @Min(value = 0) 
  @Schema(name = "page", description = "Current page requested. Start at 0.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("page")
  public Integer getPage() {
    return page;
  }

  @JsonProperty("page")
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
   */
  @NotNull @Min(value = 1) 
  @Schema(name = "perPage", description = "Number of item per page", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("perPage")
  public Integer getPerPage() {
    return perPage;
  }

  @JsonProperty("perPage")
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
   */
  @NotNull @Min(value = 0) 
  @Schema(name = "totalVisible", description = "Total number of item visible by the client in the request", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("totalVisible")
  public Integer getTotalVisible() {
    return totalVisible;
  }

  @JsonProperty("totalVisible")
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
   */
  @NotNull @Min(value = 0) 
  @Schema(name = "totalFound", description = "Total number of item found in database", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("totalFound")
  public Integer getTotalFound() {
    return totalFound;
  }

  @JsonProperty("totalFound")
  public void setTotalFound(Integer totalFound) {
    this.totalFound = totalFound;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PagingMetadata pagingMetadata = (PagingMetadata) o;
    return Objects.equals(this.page, pagingMetadata.page) &&
        Objects.equals(this.perPage, pagingMetadata.perPage) &&
        Objects.equals(this.totalVisible, pagingMetadata.totalVisible) &&
        Objects.equals(this.totalFound, pagingMetadata.totalFound);
  }

  @Override
  public int hashCode() {
    return Objects.hash(page, perPage, totalVisible, totalFound);
  }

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
  private String toIndentedString(@Nullable Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }
}

