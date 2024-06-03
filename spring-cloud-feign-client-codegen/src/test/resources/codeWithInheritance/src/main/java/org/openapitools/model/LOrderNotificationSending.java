package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import org.openapitools.model.LOrder;
import org.openapitools.model.Notification;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import javax.validation.Valid;
import javax.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import javax.annotation.Generated;

/**
 * LOrderNotificationSending
 */

@Generated(value = "fr.lcdp.codegen.SpringCloudFeignClientCodegen", comments = "Generator version: 7.6.0")
public class LOrderNotificationSending {

  private Notification notification;

  private LOrder ad;

  public LOrderNotificationSending notification(Notification notification) {
    this.notification = notification;
    return this;
  }

  /**
   * Get notification
   * @return notification
  */
  @Valid 
  @Schema(name = "notification", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("notification")
  public Notification getNotification() {
    return notification;
  }

  public void setNotification(Notification notification) {
    this.notification = notification;
  }

  public LOrderNotificationSending ad(LOrder ad) {
    this.ad = ad;
    return this;
  }

  /**
   * Get ad
   * @return ad
  */
  @Valid 
  @Schema(name = "ad", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("ad")
  public LOrder getAd() {
    return ad;
  }

  public void setAd(LOrder ad) {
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
    return Objects.equals(this.notification, lorderNotificationSending.notification) &&
        Objects.equals(this.ad, lorderNotificationSending.ad);
  }

  @Override
  public int hashCode() {
    return Objects.hash(notification, ad);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class LOrderNotificationSending {\n");
    sb.append("    notification: ").append(toIndentedString(notification)).append("\n");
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

