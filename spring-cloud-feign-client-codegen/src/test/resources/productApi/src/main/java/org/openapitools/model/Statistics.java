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
 * Statistics
 */

@Generated(value = "fr.lcdp.codegen.SpringCloudFeignClientCodegen", comments = "Generator version: 7.25.0")
public class Statistics {

  private @Nullable Integer waitingSaleOfferCount;

  public Statistics waitingSaleOfferCount(@Nullable Integer waitingSaleOfferCount) {
    this.waitingSaleOfferCount = waitingSaleOfferCount;
    return this;
  }

  /**
   * Get waitingSaleOfferCount
   * @return waitingSaleOfferCount
   */
  
  @Schema(name = "waitingSaleOfferCount", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("waitingSaleOfferCount")
  public @Nullable Integer getWaitingSaleOfferCount() {
    return waitingSaleOfferCount;
  }

  @JsonProperty("waitingSaleOfferCount")
  public void setWaitingSaleOfferCount(@Nullable Integer waitingSaleOfferCount) {
    this.waitingSaleOfferCount = waitingSaleOfferCount;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Statistics statistics = (Statistics) o;
    return Objects.equals(this.waitingSaleOfferCount, statistics.waitingSaleOfferCount);
  }

  @Override
  public int hashCode() {
    return Objects.hash(waitingSaleOfferCount);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Statistics {\n");
    sb.append("    waitingSaleOfferCount: ").append(toIndentedString(waitingSaleOfferCount)).append("\n");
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

