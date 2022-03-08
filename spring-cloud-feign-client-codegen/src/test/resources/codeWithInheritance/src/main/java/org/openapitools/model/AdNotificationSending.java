package org.openapitools.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.openapitools.model.Ad;
import org.openapitools.model.AdNotificationSendingAllOf;
import org.openapitools.model.Notification;
import org.openapitools.model.NotificationSending;
import org.openapitools.jackson.nullable.JsonNullable;
import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * AdNotificationSending
 */

public class AdNotificationSending extends NotificationSending {
  @JsonProperty("ad")
  private Ad ad;

  public AdNotificationSending ad(Ad ad) {
    this.ad = ad;
    return this;
  }

  /**
   * Get ad
   * @return ad
  */
  @ApiModelProperty(value = "")

  @Valid

  public Ad getAd() {
    return ad;
  }

  public void setAd(Ad ad) {
    this.ad = ad;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AdNotificationSending adNotificationSending = (AdNotificationSending) o;
    return Objects.equals(this.ad, adNotificationSending.ad) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(ad, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AdNotificationSending {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    ad: ").append(toIndentedString(ad)).append("\n");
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
