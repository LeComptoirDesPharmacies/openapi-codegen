package invalidPackageName;

import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;
import com.fasterxml.jackson.annotation.JsonCreator;

import play.mvc.PathBindable;

/**
 * Gets or Sets ProductStatus
 */
public enum ProductStatus{
  
  VALIDATED("VALIDATED"),
  
  WAITING_FOR_VALIDATION("WAITING_FOR_VALIDATION"),
  
  ARCHIVED("ARCHIVED"),
  
  UNIT_PRICE_UPDATED("UNIT_PRICE_UPDATED");

  private final String value;

  ProductStatus(String value) {
    this.value = value;
  }

  @Override
  @JsonValue
  public String toString() {
    return String.valueOf(value);
  }

  @JsonCreator
  public static ProductStatus fromValue(String value) {
    for (ProductStatus b : ProductStatus.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }


    public static class EnumWrapper implements PathBindable<EnumWrapper> {

        private ProductStatus value;
        //getter setter

        @Override
        public EnumWrapper bind(String key, String txt) {
            this.value = ProductStatus.valueOf(txt);
            return this;
        }

        public ProductStatus get(){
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
