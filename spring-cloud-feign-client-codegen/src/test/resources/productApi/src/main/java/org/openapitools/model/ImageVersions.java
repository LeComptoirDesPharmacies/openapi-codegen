package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.net.URI;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * ImageVersions
 */

@Generated(value = "fr.lcdp.codegen.SpringCloudFeignClientCodegen", comments = "Generator version: 7.22.0")
public class ImageVersions {

  private @Nullable URI xsmall;

  private @Nullable URI small;

  private @Nullable URI medium;

  private @Nullable URI large;

  private @Nullable URI xlarge;

  private @Nullable URI original;

  public ImageVersions xsmall(@Nullable URI xsmall) {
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
  public @Nullable URI getXsmall() {
    return xsmall;
  }

  @JsonProperty("xsmall")
  public void setXsmall(@Nullable URI xsmall) {
    this.xsmall = xsmall;
  }

  public ImageVersions small(@Nullable URI small) {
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
  public @Nullable URI getSmall() {
    return small;
  }

  @JsonProperty("small")
  public void setSmall(@Nullable URI small) {
    this.small = small;
  }

  public ImageVersions medium(@Nullable URI medium) {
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
  public @Nullable URI getMedium() {
    return medium;
  }

  @JsonProperty("medium")
  public void setMedium(@Nullable URI medium) {
    this.medium = medium;
  }

  public ImageVersions large(@Nullable URI large) {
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
  public @Nullable URI getLarge() {
    return large;
  }

  @JsonProperty("large")
  public void setLarge(@Nullable URI large) {
    this.large = large;
  }

  public ImageVersions xlarge(@Nullable URI xlarge) {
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
  public @Nullable URI getXlarge() {
    return xlarge;
  }

  @JsonProperty("xlarge")
  public void setXlarge(@Nullable URI xlarge) {
    this.xlarge = xlarge;
  }

  public ImageVersions original(@Nullable URI original) {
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
  public @Nullable URI getOriginal() {
    return original;
  }

  @JsonProperty("original")
  public void setOriginal(@Nullable URI original) {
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
  private String toIndentedString(@Nullable Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }
}

