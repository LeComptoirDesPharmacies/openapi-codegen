package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.net.URI;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import javax.validation.Valid;
import javax.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import javax.annotation.Generated;

/**
 * ImageVersions
 */

@Generated(value = "fr.lcdp.codegen.SpringCloudFeignClientCodegen", comments = "Generator version: 7.6.0")
public class ImageVersions {

  private URI xsmall;

  private URI small;

  private URI medium;

  private URI large;

  private URI xlarge;

  private URI original;

  public ImageVersions xsmall(URI xsmall) {
    this.xsmall = xsmall;
    return this;
  }

  /**
   * URI to S3 file (width 100px, height computed with original image aspect ratio)
   * @return xsmall
  */
  @Valid 
  @Schema(name = "xsmall", description = "URI to S3 file (width 100px, height computed with original image aspect ratio)", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("xsmall")
  public URI getXsmall() {
    return xsmall;
  }

  public void setXsmall(URI xsmall) {
    this.xsmall = xsmall;
  }

  public ImageVersions small(URI small) {
    this.small = small;
    return this;
  }

  /**
   * URI to S3 file (width 350px, height computed with original image aspect ratio)
   * @return small
  */
  @Valid 
  @Schema(name = "small", description = "URI to S3 file (width 350px, height computed with original image aspect ratio)", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("small")
  public URI getSmall() {
    return small;
  }

  public void setSmall(URI small) {
    this.small = small;
  }

  public ImageVersions medium(URI medium) {
    this.medium = medium;
    return this;
  }

  /**
   * URI to S3 file (width 1024px, height computed with original image aspect ratio)
   * @return medium
  */
  @Valid 
  @Schema(name = "medium", description = "URI to S3 file (width 1024px, height computed with original image aspect ratio)", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("medium")
  public URI getMedium() {
    return medium;
  }

  public void setMedium(URI medium) {
    this.medium = medium;
  }

  public ImageVersions large(URI large) {
    this.large = large;
    return this;
  }

  /**
   * URI to S3 file (width 1920px, height computed with original image aspect ratio)
   * @return large
  */
  @Valid 
  @Schema(name = "large", description = "URI to S3 file (width 1920px, height computed with original image aspect ratio)", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("large")
  public URI getLarge() {
    return large;
  }

  public void setLarge(URI large) {
    this.large = large;
  }

  public ImageVersions xlarge(URI xlarge) {
    this.xlarge = xlarge;
    return this;
  }

  /**
   * URI to S3 file (width 3840px, height computed with original image aspect ratio)
   * @return xlarge
  */
  @Valid 
  @Schema(name = "xlarge", description = "URI to S3 file (width 3840px, height computed with original image aspect ratio)", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("xlarge")
  public URI getXlarge() {
    return xlarge;
  }

  public void setXlarge(URI xlarge) {
    this.xlarge = xlarge;
  }

  public ImageVersions original(URI original) {
    this.original = original;
    return this;
  }

  /**
   * URI to S3 file (Original size)
   * @return original
  */
  @Valid 
  @Schema(name = "original", description = "URI to S3 file (Original size)", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("original")
  public URI getOriginal() {
    return original;
  }

  public void setOriginal(URI original) {
    this.original = original;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ImageVersions imageVersions = (ImageVersions) o;
    return Objects.equals(this.xsmall, imageVersions.xsmall) &&
        Objects.equals(this.small, imageVersions.small) &&
        Objects.equals(this.medium, imageVersions.medium) &&
        Objects.equals(this.large, imageVersions.large) &&
        Objects.equals(this.xlarge, imageVersions.xlarge) &&
        Objects.equals(this.original, imageVersions.original);
  }

  @Override
  public int hashCode() {
    return Objects.hash(xsmall, small, medium, large, xlarge, original);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ImageVersions {\n");
    sb.append("    xsmall: ").append(toIndentedString(xsmall)).append("\n");
    sb.append("    small: ").append(toIndentedString(small)).append("\n");
    sb.append("    medium: ").append(toIndentedString(medium)).append("\n");
    sb.append("    large: ").append(toIndentedString(large)).append("\n");
    sb.append("    xlarge: ").append(toIndentedString(xlarge)).append("\n");
    sb.append("    original: ").append(toIndentedString(original)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

