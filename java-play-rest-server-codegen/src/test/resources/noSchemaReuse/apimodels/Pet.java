package apimodels;

import apimodels.PetFirstSchema;
import apimodels.PetSecondSchema;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.Objects;
import javax.validation.constraints.*;
/**
 * Pet
 */
@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayRestServerCodegen", comments = "Generator version: 7.18.0")
@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class Pet   {
  @JsonProperty("id")
    @NotNull
                          
              private     JsonNullable<Long>
 id;

  @JsonProperty("firstSchema")
                          
                  private     JsonNullable<@Valid PetFirstSchema>
 firstSchema;

  @JsonProperty("secondSchema")
                          
                  private     JsonNullable<@Valid PetSecondSchema>
 secondSchema;

  public Pet id(Long id) {
    this.id = id;
    return this;
  }

   /**
   * Get id
   * @return id
  **/
  @NotNull

  public     JsonNullable<Long>
 getId() {
    return id;
  }

  public void setId(    JsonNullable<Long>
 id) {
    this.id = id;
  }

  public Pet firstSchema(PetFirstSchema firstSchema) {
    this.firstSchema = firstSchema;
    return this;
  }

   /**
   * Get firstSchema
   * @return firstSchema
  **/
  
  public     JsonNullable<@Valid PetFirstSchema>
 getFirstSchema() {
    return firstSchema;
  }

  public void setFirstSchema(    JsonNullable<@Valid PetFirstSchema>
 firstSchema) {
    this.firstSchema = firstSchema;
  }

  public Pet secondSchema(PetSecondSchema secondSchema) {
    this.secondSchema = secondSchema;
    return this;
  }

   /**
   * Get secondSchema
   * @return secondSchema
  **/
  
  public     JsonNullable<@Valid PetSecondSchema>
 getSecondSchema() {
    return secondSchema;
  }

  public void setSecondSchema(    JsonNullable<@Valid PetSecondSchema>
 secondSchema) {
    this.secondSchema = secondSchema;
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
        Objects.equals(firstSchema, pet.firstSchema) &&
        Objects.equals(secondSchema, pet.secondSchema);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, firstSchema, secondSchema);
  }

  @SuppressWarnings("StringBufferReplaceableByString")
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Pet {\n");
    
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    firstSchema: ").append(toIndentedString(firstSchema)).append("\n");
    sb.append("    secondSchema: ").append(toIndentedString(secondSchema)).append("\n");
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

