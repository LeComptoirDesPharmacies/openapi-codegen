package invalidPackageName;

import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;
import com.fasterxml.jackson.annotation.JsonCreator;

import play.mvc.PathBindable;

/**
 * Is this sale offer enabled or not
 */
public enum SaleOfferStatus{
  
  WAITING_FOR_PRODUCT("WAITING_FOR_PRODUCT"),
  
  ENABLED("ENABLED"),
  
  DISABLED("DISABLED"),
  
  REFUSED("REFUSED"),
  
  ARCHIVED("ARCHIVED"),
  
  HOLIDAY("HOLIDAY"),
  
  ASKING_FOR_INVOICE("ASKING_FOR_INVOICE");

  private final String value;

  SaleOfferStatus(String value) {
    this.value = value;
  }

  @Override
  @JsonValue
  public String toString() {
    return String.valueOf(value);
  }

  @JsonCreator
  public static SaleOfferStatus fromValue(String value) {
    for (SaleOfferStatus b : SaleOfferStatus.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }


    public static class EnumWrapper implements PathBindable<EnumWrapper> {

        private SaleOfferStatus value;
        //getter setter

        @Override
        public EnumWrapper bind(String key, String txt) {
            this.value = SaleOfferStatus.valueOf(txt);
            return this;
        }

        public SaleOfferStatus get(){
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
