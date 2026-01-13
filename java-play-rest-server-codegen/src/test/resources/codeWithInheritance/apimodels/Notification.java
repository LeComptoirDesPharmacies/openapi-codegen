package apimodels;

import apimodels.NotificationSending;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.Objects;
import javax.validation.constraints.*;
/**
 * Notification
 */
@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayRestServerCodegen", comments = "Generator version: 7.18.0")
@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class Notification   {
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

    @Override
    @JsonValue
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
  @JsonProperty("name")
                          
              private     JsonNullable<NameEnum>
 name;

  @JsonProperty("readableName")
                          
              private     JsonNullable<String>
 readableName;

  @JsonProperty("subject")
                          
              private     JsonNullable<String>
 subject;

  @JsonProperty("content")
                          
              private     JsonNullable<String>
 content;

  @JsonProperty("notificationSendings")
                          
              private     JsonNullable<List<@Valid NotificationSending>>
 notificationSendings = null;

  public Notification name(NameEnum name) {
    this.name = name;
    return this;
  }

   /**
   * Notification type
   * @return name
  **/
  
  public     JsonNullable<NameEnum>
 getName() {
    return name;
  }

  public void setName(    JsonNullable<NameEnum>
 name) {
    this.name = name;
  }

  public Notification readableName(String readableName) {
    this.readableName = readableName;
    return this;
  }

   /**
   * Human readable name
   * @return readableName
  **/
  
  public     JsonNullable<String>
 getReadableName() {
    return readableName;
  }

  public void setReadableName(    JsonNullable<String>
 readableName) {
    this.readableName = readableName;
  }

  public Notification subject(String subject) {
    this.subject = subject;
    return this;
  }

   /**
   * 
   * @return subject
  **/
  
  public     JsonNullable<String>
 getSubject() {
    return subject;
  }

  public void setSubject(    JsonNullable<String>
 subject) {
    this.subject = subject;
  }

  public Notification content(String content) {
    this.content = content;
    return this;
  }

   /**
   * 
   * @return content
  **/
  
  public     JsonNullable<String>
 getContent() {
    return content;
  }

  public void setContent(    JsonNullable<String>
 content) {
    this.content = content;
  }

  public Notification notificationSendings(List<@Valid NotificationSending> notificationSendings) {
    this.notificationSendings = notificationSendings;
    return this;
  }

  public Notification addnotificationSendingsItem(NotificationSending notificationSendingsItem) {
    if (this.notificationSendings == null) {
      this.notificationSendings = new ArrayList<>();
    }
    this.notificationSendings.add(notificationSendingsItem);
    return this;
  }

   /**
   * Get notificationSendings
   * @return notificationSendings
  **/
  
  public     JsonNullable<List<@Valid NotificationSending>>
 getNotificationSendings() {
    return notificationSendings;
  }

  public void setNotificationSendings(    JsonNullable<List<@Valid NotificationSending>>
 notificationSendings) {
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
    return Objects.equals(name, notification.name) &&
        Objects.equals(readableName, notification.readableName) &&
        Objects.equals(subject, notification.subject) &&
        Objects.equals(content, notification.content) &&
        Objects.equals(notificationSendings, notification.notificationSendings);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, readableName, subject, content, notificationSendings);
  }

  @SuppressWarnings("StringBufferReplaceableByString")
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
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

