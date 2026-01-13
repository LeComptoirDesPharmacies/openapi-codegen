package apimodels;

import apimodels.LOrder;
import apimodels.Notification;
import apimodels.NotificationSending;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.Objects;
import javax.validation.constraints.*;
/**
 * LOrderNotificationSending
 */
@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayRestServerCodegen", comments = "Generator version: 7.18.0")
@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class LOrderNotificationSending extends NotificationSending  {
  @JsonProperty("ad")
                          
                  private     JsonNullable<@Valid LOrder>
 ad;

  public LOrderNotificationSending ad(LOrder ad) {
    this.ad = ad;
    return this;
  }

   /**
   * Get ad
   * @return ad
  **/
  
  public     JsonNullable<@Valid LOrder>
 getAd() {
    return ad;
  }

  public void setAd(    JsonNullable<@Valid LOrder>
 ad) {
    this.ad = ad;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    LOrderNotificationSending lorderNotificationSending = (LOrderNotificationSending) o;
    return Objects.equals(ad, lorderNotificationSending.ad) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(ad, super.hashCode());
  }

  @SuppressWarnings("StringBufferReplaceableByString")
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class LOrderNotificationSending {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    ad: ").append(toIndentedString(ad)).append("\n");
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

