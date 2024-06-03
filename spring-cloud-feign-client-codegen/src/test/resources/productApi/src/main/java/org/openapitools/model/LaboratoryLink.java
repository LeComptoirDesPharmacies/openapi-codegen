package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.net.URI;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import javax.validation.Valid;
import javax.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import javax.annotation.Generated;

/**
 * LaboratoryLink
 */

@Generated(value = "fr.lcdp.codegen.SpringCloudFeignClientCodegen", comments = "Generator version: 7.6.0")
public class LaboratoryLink {

  private URI href;

  private Long id;

  private String name;

  public LaboratoryLink() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public LaboratoryLink(URI href) {
    this.href = href;
  }

  public LaboratoryLink href(URI href) {
    this.href = href;
    return this;
  }

  /**
   * Any URI that is using http or https protocol
   * @return href
  */
  @NotNull @Valid 
  @Schema(name = "href", description = "Any URI that is using http or https protocol", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("href")
  public URI getHref() {
    return href;
  }

  public void setHref(URI href) {
    this.href = href;
  }

  public LaboratoryLink id(Long id) {
    this.id = id;
    return this;
  }

  /**
   * Identifier of the laboratory
   * @return id
  */
  
  @Schema(name = "id", description = "Identifier of the laboratory", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("id")
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public LaboratoryLink name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Name of the laboratory
   * @return name
  */
  
  @Schema(name = "name", description = "Name of the laboratory", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    LaboratoryLink laboratoryLink = (LaboratoryLink) o;
    return Objects.equals(this.href, laboratoryLink.href) &&
        Objects.equals(this.id, laboratoryLink.id) &&
        Objects.equals(this.name, laboratoryLink.name);
  }

  @Override
  public int hashCode() {
    return Objects.hash(href, id, name);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class LaboratoryLink {\n");
    sb.append("    href: ").append(toIndentedString(href)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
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

