package apimodels;

import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;
import com.fasterxml.jackson.annotation.JsonCreator;

import play.mvc.PathBindable;

/**
 * Gets or Sets PaymentType
 */
public enum PaymentType {
  
  CARD("CARD"),
  
  TRANSFER("TRANSFER");

  private final String value;

  PaymentType(String value) {
    this.value = value;
  }

  @Override
  @JsonValue
  public String toString() {
    return String.valueOf(value);
  }

  @JsonCreator
  public static PaymentType fromValue(String value) {
    for (PaymentType b : PaymentType.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }


  public static class EnumWrapper implements PathBindable<EnumWrapper> {

        private PaymentType value;
        //getter setter

        @Override
        public EnumWrapper bind(String key, String txt) {
            this.value = PaymentType.valueOf(txt);
            return this;
        }

        public PaymentType get(){
            return value;
        }

        @Override
        public String unbind(String key) {
            return this.value.name();
        }

        @Override
        public String javascriptUnbind() {
            return this.value.name();
        }
    }
}
