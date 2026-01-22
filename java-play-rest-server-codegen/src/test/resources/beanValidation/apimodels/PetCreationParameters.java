package apimodels;

import apimodels.ValueCreationParameter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.Objects;
import javax.validation.constraints.*;
import javax.validation.Valid;
/**
 * PetCreationParameters
 */
@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayRestServerCodegen", comments = "Generator version: 7.18.0")
@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class PetCreationParameters   {
  @JsonProperty("name")
  private  @NotNull @Pattern(regexp="^(PRODUCT_UPSERT|SALE_OFFER_UPSERT|OFFER_PLANIFICATION)$") String name;

  @JsonProperty("values")
  private JsonNullable<@Valid List<@Valid ValueCreationParameter>> values = JsonNullable.undefined();

  public PetCreationParameters name(String name) {
    this.name = name;
    return this;
  }

   /**
   * Get name
   * @return name
  **/
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public PetCreationParameters values(List<@Valid ValueCreationParameter> values) {
    this.values = JsonNullable.of(values);
    return this;
  }

  public PetCreationParameters addValuesItem(ValueCreationParameter valuesItem) {
    this.values.get().add(valuesItem);
    return this;
  }

   /**
   * Get values
   * @return values
  **/
  public JsonNullable<List<@Valid ValueCreationParameter>> getValues() {
    return values;
  }

  public void setValues(JsonNullable<List<@Valid ValueCreationParameter>> values) {
    this.values = values;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PetCreationParameters petCreationParameters = (PetCreationParameters) o;
    return Objects.equals(name, petCreationParameters.name) &&
        Objects.equals(values, petCreationParameters.values);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, values);
  }

  @SuppressWarnings("StringBufferReplaceableByString")
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PetCreationParameters {\n");
    
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    values: ").append(toIndentedString(values)).append("\n");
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

