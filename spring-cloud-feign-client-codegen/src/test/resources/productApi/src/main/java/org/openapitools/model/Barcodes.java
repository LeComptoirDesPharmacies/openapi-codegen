package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.util.Arrays;
import org.openapitools.jackson.nullable.JsonNullable;
import org.springframework.lang.Nullable;
import java.util.NoSuchElementException;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * Barcodes
 */

@Generated(value = "fr.lcdp.codegen.SpringCloudFeignClientCodegen", comments = "Generator version: 7.25.0")
public class Barcodes {

  private JsonNullable<String> cip = JsonNullable.<String>undefined();

  private JsonNullable<String> cip13 = JsonNullable.<String>undefined();

  private JsonNullable<String> ean = JsonNullable.<String>undefined();

  public Barcodes cip(String cip) {
    this.cip = JsonNullable.of(cip);
    return this;
  }

  /**
   * Get cip
   * @return cip
   */
  
  @Schema(name = "cip", requiredMode = Schema.RequiredMode.NOT_REQUIRED, nullable = true)
  @JsonProperty("cip")
  public JsonNullable<String> getCip() {
    return cip;
  }

  public void setCip(JsonNullable<String> cip) {
    this.cip = cip;
  }

  public Barcodes cip13(String cip13) {
    this.cip13 = JsonNullable.of(cip13);
    return this;
  }

  /**
   * Get cip13
   * @return cip13
   */
  
  @Schema(name = "cip13", requiredMode = Schema.RequiredMode.NOT_REQUIRED, nullable = true)
  @JsonProperty("cip13")
  public JsonNullable<String> getCip13() {
    return cip13;
  }

  public void setCip13(JsonNullable<String> cip13) {
    this.cip13 = cip13;
  }

  public Barcodes ean(String ean) {
    this.ean = JsonNullable.of(ean);
    return this;
  }

  /**
   * Get ean
   * @return ean
   */
  
  @Schema(name = "ean", requiredMode = Schema.RequiredMode.NOT_REQUIRED, nullable = true)
  @JsonProperty("ean")
  public JsonNullable<String> getEan() {
    return ean;
  }

  public void setEan(JsonNullable<String> ean) {
    this.ean = ean;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Barcodes barcodes = (Barcodes) o;
    return equalsNullable(this.cip, barcodes.cip) &&
        equalsNullable(this.cip13, barcodes.cip13) &&
        equalsNullable(this.ean, barcodes.ean);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(hashCodeNullable(cip), hashCodeNullable(cip13), hashCodeNullable(ean));
  }

  private static <T> int hashCodeNullable(JsonNullable<T> a) {
    if (a == null) {
      return 1;
    }
    return a.isPresent() ? Arrays.deepHashCode(new Object[]{a.get()}) : 31;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Barcodes {\n");
    sb.append("    cip: ").append(toIndentedString(cip)).append("\n");
    sb.append("    cip13: ").append(toIndentedString(cip13)).append("\n");
    sb.append("    ean: ").append(toIndentedString(ean)).append("\n");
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

