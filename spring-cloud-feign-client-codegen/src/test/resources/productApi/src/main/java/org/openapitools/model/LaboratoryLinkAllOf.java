package org.openapitools.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.openapitools.jackson.nullable.JsonNullable;
import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * LaboratoryLinkAllOf
 */

public class LaboratoryLinkAllOf {
  @JsonProperty("id")
  private Long id;

  @JsonProperty("name")
  private String name;

  public LaboratoryLinkAllOf id(Long id) {
    this.id = id;
    return this;
  }

  /**
   * Identifier of the laboratory
   * @return id
  */
  @ApiModelProperty(value = "Identifier of the laboratory")


  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public LaboratoryLinkAllOf name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Name of the laboratory
   * @return name
  */
  @ApiModelProperty(value = "Name of the laboratory")


  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    LaboratoryLinkAllOf laboratoryLinkAllOf = (LaboratoryLinkAllOf) o;
    return Objects.equals(this.id, laboratoryLinkAllOf.id) &&
        Objects.equals(this.name, laboratoryLinkAllOf.name);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, name);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class LaboratoryLinkAllOf {\n");
    
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(java.lang.Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}
