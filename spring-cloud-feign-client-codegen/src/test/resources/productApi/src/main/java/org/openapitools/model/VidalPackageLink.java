package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.net.URI;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * VidalPackageLink
 */

@Generated(value = "fr.lcdp.codegen.SpringCloudFeignClientCodegen", comments = "Generator version: 7.25.0")
public class VidalPackageLink {

  private URI href;

  private @Nullable Long id;

  public VidalPackageLink() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public VidalPackageLink(URI href) {
    this.href = href;
  }

  public VidalPackageLink href(URI href) {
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

  @JsonProperty("href")
  public void setHref(URI href) {
    this.href = href;
  }

  public VidalPackageLink id(@Nullable Long id) {
    this.id = id;
    return this;
  }

  /**
   * Identifier of the vidal package
   * @return id
   */
  
  @Schema(name = "id", description = "Identifier of the vidal package", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("id")
  public @Nullable Long getId() {
    return id;
  }

  @JsonProperty("id")
  public void setId(@Nullable Long id) {
    this.id = id;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    VidalPackageLink vidalPackageLink = (VidalPackageLink) o;
    return Objects.equals(this.href, vidalPackageLink.href) &&
        Objects.equals(this.id, vidalPackageLink.id);
  }

  @Override
  public int hashCode() {
    return Objects.hash(href, id);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class VidalPackageLink {\n");
    sb.append("    href: ").append(toIndentedString(href)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(@Nullable Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }
}

