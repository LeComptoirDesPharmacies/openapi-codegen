package invalidPackageName;

import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;
import com.fasterxml.jackson.annotation.JsonCreator;

import play.mvc.PathBindable;

/**
 * Gets or Sets ProductDispensationPlace
 */
public enum ProductDispensationPlace{
  
  PHARMACY("PHARMACY"),
  
  HOSPITAL("HOSPITAL");

  private final String value;

  ProductDispensationPlace(String value) {
    this.value = value;
  }

  @Override
  @JsonValue
  public String toString() {
    return String.valueOf(value);
  }

  @JsonCreator
  public static ProductDispensationPlace fromValue(String value) {
    for (ProductDispensationPlace b : ProductDispensationPlace.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }


    public static class EnumWrapper implements PathBindable<EnumWrapper> {

        private ProductDispensationPlace value;
        //getter setter

        @Override
        public EnumWrapper bind(String key, String txt) {
            this.value = ProductDispensationPlace.valueOf(txt);
            return this;
        }

        public ProductDispensationPlace get(){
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
