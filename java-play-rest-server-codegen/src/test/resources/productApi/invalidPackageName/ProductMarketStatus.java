package invalidPackageName;

import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;
import com.fasterxml.jackson.annotation.JsonCreator;

import play.mvc.PathBindable;

/**
 * Gets or Sets ProductMarketStatus
 */
public enum ProductMarketStatus{
  
  AVAILABLE("AVAILABLE"),
  
  DELETED("DELETED"),
  
  PHARMACO("PHARMACO"),
  
  NEW("NEW"),
  
  DELETED_ONEYEAR("DELETED_ONEYEAR"),
  
  PHARMACO_ONEYEAR("PHARMACO_ONEYEAR");

  private final String value;

  ProductMarketStatus(String value) {
    this.value = value;
  }

  @Override
  @JsonValue
  public String toString() {
    return String.valueOf(value);
  }

  @JsonCreator
  public static ProductMarketStatus fromValue(String value) {
    for (ProductMarketStatus b : ProductMarketStatus.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }


    public static class EnumWrapper implements PathBindable<EnumWrapper> {

        private ProductMarketStatus value;
        //getter setter

        @Override
        public EnumWrapper bind(String key, String txt) {
            this.value = ProductMarketStatus.valueOf(txt);
            return this;
        }

        public ProductMarketStatus get(){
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
