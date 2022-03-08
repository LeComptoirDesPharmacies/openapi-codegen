package org.openapitools.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.openapitools.model.ImageVersions;
import org.openapitools.jackson.nullable.JsonNullable;
import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * Image
 */

public class Image {
  @JsonProperty("id")
  private Long id;

  @JsonProperty("active")
  private Boolean active;

  @JsonProperty("versions")
  private ImageVersions versions;

  public Image id(Long id) {
    this.id = id;
    return this;
  }

  /**
   * Image identifier
   * @return id
  */
  @ApiModelProperty(value = "Image identifier")


  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public Image active(Boolean active) {
    this.active = active;
    return this;
  }

  /**
   * Image is active
   * @return active
  */
  @ApiModelProperty(value = "Image is active")


  public Boolean getActive() {
    return active;
  }

  public void setActive(Boolean active) {
    this.active = active;
  }

  public Image versions(ImageVersions versions) {
    this.versions = versions;
    return this;
  }

  /**
   * Get versions
   * @return versions
  */
  @ApiModelProperty(value = "")

  @Valid

  public ImageVersions getVersions() {
    return versions;
  }

  public void setVersions(ImageVersions versions) {
    this.versions = versions;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Image image = (Image) o;
    return Objects.equals(this.id, image.id) &&
        Objects.equals(this.active, image.active) &&
        Objects.equals(this.versions, image.versions);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, active, versions);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Image {\n");
    
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    active: ").append(toIndentedString(active)).append("\n");
    sb.append("    versions: ").append(toIndentedString(versions)).append("\n");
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
