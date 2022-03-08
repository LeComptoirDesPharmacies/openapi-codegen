package org.openapitools.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.openapitools.jackson.nullable.JsonNullable;
import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * Statistics
 */

public class Statistics {
  @JsonProperty("waitingSaleOfferCount")
  private Integer waitingSaleOfferCount;

  public Statistics waitingSaleOfferCount(Integer waitingSaleOfferCount) {
    this.waitingSaleOfferCount = waitingSaleOfferCount;
    return this;
  }

  /**
   * Get waitingSaleOfferCount
   * @return waitingSaleOfferCount
  */
  @ApiModelProperty(value = "")


  public Integer getWaitingSaleOfferCount() {
    return waitingSaleOfferCount;
  }

  public void setWaitingSaleOfferCount(Integer waitingSaleOfferCount) {
    this.waitingSaleOfferCount = waitingSaleOfferCount;
  }


  @Override
  public boolean equals(java.lang.Object o) {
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
  private String toIndentedString(java.lang.Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}
