package invalidPackageName;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.Objects;
/**
 * ImageCreationParameters
 */

@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class ImageCreationParameters  {
  @JsonProperty("images")
  private List<InputStream> images = null;

  public ImageCreationParameters images(List<InputStream> images) {
    this.images = images;
    return this;
  }

  public ImageCreationParameters addImagesItem(InputStream imagesItem) {
    if (this.images == null) {
      this.images = new ArrayList<>();
    }
    this.images.add(imagesItem);
    return this;
  }

   /**
   * File to upload related to image type (Max 10 Mo)
   * @return images
  **/
    public List<InputStream> getImages() {
    return images;
  }

  public void setImages(List<InputStream> images) {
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
    return Objects.equals(images, imageCreationParameters.images);
  }

  @Override
  public int hashCode() {
    return Objects.hash(images);
  }

  @SuppressWarnings("StringBufferReplaceableByString")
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

