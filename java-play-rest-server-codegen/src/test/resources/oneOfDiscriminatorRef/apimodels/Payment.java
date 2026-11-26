package apimodels;

import apimodels.PaymentType;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.Objects;
import javax.validation.constraints.*;
import javax.validation.Valid;
/**
 * Payment
 */
@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayRestServerCodegen", comments = "Generator version: 7.26.0")
@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class Payment   {
  @JsonProperty("type")
  private  @NotNull @Valid PaymentType type;

  public Payment type(PaymentType type) {
    this.type = type;
    return this;
  }

   /**
   * Get type
   * @return type
  **/
  public PaymentType getType() {
    return type;
  }

  public void setType(PaymentType type) {
    this.type = type;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Payment payment = (Payment) o;
    return Objects.equals(type, payment.type);
  }

  @Override
  public int hashCode() {
    return Objects.hash(type);
  }

  @SuppressWarnings("StringBufferReplaceableByString")
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Payment {\n");
    
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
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

