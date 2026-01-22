package apimodels;

import apimodels.LOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.Objects;
import javax.validation.constraints.*;
import javax.validation.Valid;
/**
 * LOrderNotificationSendingAllOf
 */
@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayRestServerCodegen")
@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
-
public class LOrderNotificationSendingAllOf   {
  @JsonProperty("ad")
  
@Valid

  private LOrder ad;

  public LOrderNotificationSendingAllOf ad(LOrder ad) {
    this.ad = ad;
    return this;
  }

   /**
   * Get ad
   * @return ad
  **/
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
    LOrderNotificationSendingAllOf lorderNotificationSendingAllOf = (LOrderNotificationSendingAllOf) o;
    return Objects.equals(ad, lorderNotificationSendingAllOf.ad);
  }

  @Override
  public int hashCode() {
    return Objects.hash(ad);
  }

  @SuppressWarnings("StringBufferReplaceableByString")
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class LOrderNotificationSendingAllOf {\n");
    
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

