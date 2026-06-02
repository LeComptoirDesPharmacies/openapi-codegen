package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.openapitools.model.NotificationSending;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * Notification
 */

@Generated(value = "fr.lcdp.codegen.SpringCloudFeignClientCodegen", comments = "Generator version: 7.22.0")
public class Notification {

  /**
   * Notification type
   */
  public enum NameEnum {
    ORDER_CREATED_SELLER("ORDER_CREATED_SELLER"),
    
    ORDER_CREATED_BUYER("ORDER_CREATED_BUYER"),
    
    ORDER_ACCEPTED("ORDER_ACCEPTED"),
    
    ORDER_SENT_BUYER("ORDER_SENT_BUYER"),
    
    ORDER_RECEIVED("ORDER_RECEIVED"),
    
    ORDER_ARCHIVED_BUYER("ORDER_ARCHIVED_BUYER"),
    
    ORDER_VALIDATED_SELLER("ORDER_VALIDATED_SELLER"),
    
    ORDER_VALIDATED_BUYER("ORDER_VALIDATED_BUYER"),
    
    ORDER_CANCELED_BUYER("ORDER_CANCELED_BUYER"),
    
    AD_ARCHIVED("AD_ARCHIVED"),
    
    AD_ARCHIVED_BY_ADMIN("AD_ARCHIVED_BY_ADMIN"),
    
    AD_VALIDATED("AD_VALIDATED"),
    
    AD_EXPIRED("AD_EXPIRED"),
    
    AD_MANIFESTATION_INTERET("AD_MANIFESTATION_INTERET"),
    
    AD_SOLD_OUT("AD_SOLD_OUT"),
    
    AD_PRICE_UPDATE_REFUSED("AD_PRICE_UPDATE_REFUSED"),
    
    AD_PRICE_UPDATE_ACCEPTED("AD_PRICE_UPDATE_ACCEPTED"),
    
    AD_WISHLIST_LINE("AD_WISHLIST_LINE"),
    
    ORDER_ACCEPTATION_DELAY("ORDER_ACCEPTATION_DELAY"),
    
    ORDER_SENDING_DELAY("ORDER_SENDING_DELAY"),
    
    CLIENT_SUBSCRIPTION_STEP_4_VALIDATED("CLIENT_SUBSCRIPTION_STEP_4_VALIDATED"),
    
    CLIENT_SUBSCRIPTION_VALIDATED("CLIENT_SUBSCRIPTION_VALIDATED"),
    
    CLIENT_TEST_ACCOUNT_EXPIRED("CLIENT_TEST_ACCOUNT_EXPIRED"),
    
    CLIENT_KYC_LIMITED("CLIENT_KYC_LIMITED"),
    
    CLIENT_CREDIT_CARD_EXPIRATION("CLIENT_CREDIT_CARD_EXPIRATION"),
    
    CLIENT_FIRST_SALE("CLIENT_FIRST_SALE"),
    
    CLIENT_FIRST_BUY("CLIENT_FIRST_BUY"),
    
    CLIENT_FIRST_AD("CLIENT_FIRST_AD"),
    
    DAILY_MAIL("DAILY_MAIL"),
    
    AD_DAILY_MAIL("AD_DAILY_MAIL"),
    
    ORDER_DAILY_MAIL("ORDER_DAILY_MAIL"),
    
    ORDER_TWICE_DAILY_MAIL("ORDER_TWICE_DAILY_MAIL"),
    
    CLIENT_HAS_A_REQUEST("CLIENT_HAS_A_REQUEST"),
    
    DOCUMENT_EXPIRE("DOCUMENT_EXPIRE"),
    
    GLOBAL_COMMISSION_INVOICE("GLOBAL_COMMISSION_INVOICE"),
    
    PHARMAIDE_FIRST_SUBSCRIPTION("PHARMAIDE_FIRST_SUBSCRIPTION"),
    
    PHARMAIDE_TEST_TEST_EXPIRATION("PHARMAIDE_TEST_TEST_EXPIRATION"),
    
    PHARMAIDE_SB_TEST_EXPIRATION("PHARMAIDE_SB_TEST_EXPIRATION");

    private final String value;

    NameEnum(String value) {
      this.value = value;
    }

    @JsonValue
    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static NameEnum fromValue(String value) {
      for (NameEnum b : NameEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  private @Nullable NameEnum name;

  private @Nullable String readableName;

  private @Nullable String subject;

  private @Nullable String content;

  @Valid
  private List<@Valid NotificationSending> notificationSendings = new ArrayList<>();

  public Notification name(@Nullable NameEnum name) {
    this.name = name;
    return this;
  }

  /**
   * Notification type
   * @return name
   */
  
  @Schema(name = "name", description = "Notification type", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("name")
  public @Nullable NameEnum getName() {
    return name;
  }

  @JsonProperty("name")
  public void setName(@Nullable NameEnum name) {
    this.name = name;
  }

  public Notification readableName(@Nullable String readableName) {
    this.readableName = readableName;
    return this;
  }

  /**
   * Human readable name
   * @return readableName
   */
  
  @Schema(name = "readableName", description = "Human readable name", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("readableName")
  public @Nullable String getReadableName() {
    return readableName;
  }

  @JsonProperty("readableName")
  public void setReadableName(@Nullable String readableName) {
    this.readableName = readableName;
  }

  public Notification subject(@Nullable String subject) {
    this.subject = subject;
    return this;
  }

  /**
   * 
   * @return subject
   */
  
  @Schema(name = "subject", description = "", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("subject")
  public @Nullable String getSubject() {
    return subject;
  }

  @JsonProperty("subject")
  public void setSubject(@Nullable String subject) {
    this.subject = subject;
  }

  public Notification content(@Nullable String content) {
    this.content = content;
    return this;
  }

  /**
   * 
   * @return content
   */
  
  @Schema(name = "content", description = "", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("content")
  public @Nullable String getContent() {
    return content;
  }

  @JsonProperty("content")
  public void setContent(@Nullable String content) {
    this.content = content;
  }

  public Notification notificationSendings(List<@Valid NotificationSending> notificationSendings) {
    this.notificationSendings = notificationSendings;
    return this;
  }

  public Notification addNotificationSendingsItem(NotificationSending notificationSendingsItem) {
    if (this.notificationSendings == null) {
      this.notificationSendings = new ArrayList<>();
    }
    this.notificationSendings.add(notificationSendingsItem);
    return this;
  }

  /**
   * Get notificationSendings
   * @return notificationSendings
   */
  @Valid 
  @Schema(name = "notificationSendings", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("notificationSendings")
  public List<@Valid NotificationSending> getNotificationSendings() {
    return notificationSendings;
  }

  @JsonProperty("notificationSendings")
  public void setNotificationSendings(List<@Valid NotificationSending> notificationSendings) {
    this.notificationSendings = notificationSendings;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Notification notification = (Notification) o;
    return Objects.equals(this.name, notification.name) &&
        Objects.equals(this.readableName, notification.readableName) &&
        Objects.equals(this.subject, notification.subject) &&
        Objects.equals(this.content, notification.content) &&
        Objects.equals(this.notificationSendings, notification.notificationSendings);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, readableName, subject, content, notificationSendings);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Notification {\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    readableName: ").append(toIndentedString(readableName)).append("\n");
    sb.append("    subject: ").append(toIndentedString(subject)).append("\n");
    sb.append("    content: ").append(toIndentedString(content)).append("\n");
    sb.append("    notificationSendings: ").append(toIndentedString(notificationSendings)).append("\n");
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

