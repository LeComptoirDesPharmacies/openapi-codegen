package apimodels;

import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;
import com.fasterxml.jackson.annotation.JsonCreator;

import play.mvc.PathBindable;

/**
 * Gets or Sets IdvDocumentType
 */
public enum IdvDocumentType {
  
  IDENTITY("IDENTITY"),
  
  OTHER("OTHER");

  private final String value;

  IdvDocumentType(String value) {
    this.value = value;
  }

  @Override
  @JsonValue
  public String toString() {
    return String.valueOf(value);
  }

  @JsonCreator
  public static IdvDocumentType fromValue(String value) {
    for (IdvDocumentType b : IdvDocumentType.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }


  public static class EnumWrapper implements PathBindable<EnumWrapper> {

        private IdvDocumentType value;
        //getter setter

        @Override
        public EnumWrapper bind(String key, String txt) {
            this.value = IdvDocumentType.valueOf(txt);
            return this;
        }

        public IdvDocumentType get(){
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
