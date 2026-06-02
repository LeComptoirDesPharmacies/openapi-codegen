package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import org.openapitools.model.LOrder;
import org.openapitools.model.Notification;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * LOrderNotificationSending
 */

@Generated(value = "fr.lcdp.codegen.SpringCloudFeignClientCodegen", comments = "Generator version: 7.22.0")
public class LOrderNotificationSending {

  private @Nullable Notification notification;

  private @Nullable LOrder ad;

  public LOrderNotificationSending notification(@Nullable Notification notification) {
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
  public @Nullable Notification getNotification() {
    return notification;
  }

  @JsonProperty("notification")
  public void setNotification(@Nullable Notification notification) {
    this.notification = notification;
  }

  public LOrderNotificationSending ad(@Nullable LOrder ad) {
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
  public @Nullable LOrder getAd() {
    return ad;
  }

  @JsonProperty("ad")
  public void setAd(@Nullable LOrder ad) {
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
  private String toIndentedString(@Nullable Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }
}

