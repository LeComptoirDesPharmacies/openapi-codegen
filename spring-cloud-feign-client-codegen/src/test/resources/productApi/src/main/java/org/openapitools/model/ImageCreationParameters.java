package org.openapitools.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.util.ArrayList;
import java.util.List;
import org.springframework.core.io.Resource;
import org.openapitools.jackson.nullable.JsonNullable;
import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * ImageCreationParameters
 */

public class ImageCreationParameters {
  @JsonProperty("images")
  @Valid
  private List<Resource> images = null;

  public ImageCreationParameters images(List<Resource> images) {
    this.images = images;
    return this;
  }

  public ImageCreationParameters addImagesItem(Resource imagesItem) {
    if (this.images == null) {
      this.images = new ArrayList<>();
    }
    this.images.add(imagesItem);
    return this;
  }

  /**
   * File to upload related to image type (Max 10 Mo)
   * @return images
  */
  @ApiModelProperty(value = "File to upload related to image type (Max 10 Mo)")

  @Valid
@Size(min=1) 
  public List<Resource> getImages() {
    return images;
  }

  public void setImages(List<Resource> images) {
    this.images = images;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ImageCreationParameters imageCreationParameters = (ImageCreationParameters) o;
    return Objects.equals(this.images, imageCreationParameters.images);
  }

  @Override
  public int hashCode() {
    return Objects.hash(images);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ImageCreationParameters {\n");
    
    sb.append("    images: ").append(toIndentedString(images)).append("\n");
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
