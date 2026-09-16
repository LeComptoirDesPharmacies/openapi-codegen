package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import org.openapitools.model.Ad;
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
 * AdNotificationSending
 */

@Generated(value = "fr.lcdp.codegen.SpringCloudFeignClientCodegen", comments = "Generator version: 7.25.0")
public class AdNotificationSending {

  private @Nullable Notification notification;

  private @Nullable Ad ad;

  public AdNotificationSending notification(@Nullable Notification notification) {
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

  public AdNotificationSending ad(@Nullable Ad ad) {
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
  public @Nullable Ad getAd() {
    return ad;
  }

  @JsonProperty("ad")
  public void setAd(@Nullable Ad ad) {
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
    AdNotificationSending adNotificationSending = (AdNotificationSending) o;
    return Objects.equals(this.notification, adNotificationSending.notification) &&
        Objects.equals(this.ad, adNotificationSending.ad);
  }

  @Override
  public int hashCode() {
    return Objects.hash(notification, ad);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AdNotificationSending {\n");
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

