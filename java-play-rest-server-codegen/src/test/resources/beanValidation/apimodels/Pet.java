package apimodels;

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
 * Pet
 */
@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayRestServerCodegen", comments = "Generator version: 7.18.0")
@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class Pet   {
  @JsonProperty("id")
  private  @NotNull Long id;

  @JsonProperty("name")
  private  @Pattern(regexp="^(PRODUCT_UPSERT|SALE_OFFER_UPSERT|OFFER_PLANIFICATION)$") String name;

  @JsonProperty("values")
  private JsonNullable<@Valid List<@Min(1) @Max(10)Integer>> values = JsonNullable.undefined();

  public Pet id(Long id) {
    this.id = id;
    return this;
  }

   /**
   * Get id
   * @return id
  **/
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public Pet name(String name) {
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

  public Pet values(List<@Min(1) @Max(10)Integer> values) {
    this.values = JsonNullable.of(values);
    return this;
  }

  public Pet addValuesItem(Integer valuesItem) {
    this.values.get().add(valuesItem);
    return this;
  }

   /**
   * Get values
   * @return values
  **/
  public JsonNullable<List<@Min(1) @Max(10)Integer>> getValues() {
    return values;
  }

  public void setValues(JsonNullable<List<@Min(1) @Max(10)Integer>> values) {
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
    Pet pet = (Pet) o;
    return Objects.equals(id, pet.id) &&
        Objects.equals(name, pet.name) &&
        Objects.equals(values, pet.values);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, name, values);
  }

  @SuppressWarnings("StringBufferReplaceableByString")
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Pet {\n");
    
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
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

