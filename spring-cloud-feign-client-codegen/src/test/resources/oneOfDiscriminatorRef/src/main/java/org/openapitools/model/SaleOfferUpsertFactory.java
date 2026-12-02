package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import org.springframework.lang.Nullable;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * SaleOfferUpsertFactory
 */

@Generated(value = "fr.lcdp.codegen.SpringCloudFeignClientCodegen", comments = "Generator version: 7.26.0")
public class SaleOfferUpsertFactory implements AnyFactory {

  private String type;

  private @Nullable Integer saleOfferId;

  public SaleOfferUpsertFactory() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public SaleOfferUpsertFactory(String type) {
    this.type = type;
  }

  public SaleOfferUpsertFactory type(String type) {
    this.type = type;
    return this;
  }

  /**
   * Get type
   * @return type
   */
  @NotNull @Pattern(regexp = "^(PRODUCT_UPSERT|SALE_OFFER_UPSERT)$") 
  @Schema(name = "type", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("type")
  public String getType() {
    return type;
  }

  @JsonProperty("type")
  public void setType(String type) {
    this.type = type;
  }

  public SaleOfferUpsertFactory saleOfferId(@Nullable Integer saleOfferId) {
    this.saleOfferId = saleOfferId;
    return this;
  }

  /**
   * Get saleOfferId
   * @return saleOfferId
   */
  
  @Schema(name = "saleOfferId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("saleOfferId")
  public @Nullable Integer getSaleOfferId() {
    return saleOfferId;
  }

  @JsonProperty("saleOfferId")
  public void setSaleOfferId(@Nullable Integer saleOfferId) {
    this.saleOfferId = saleOfferId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SaleOfferUpsertFactory saleOfferUpsertFactory = (SaleOfferUpsertFactory) o;
    return Objects.equals(this.type, saleOfferUpsertFactory.type) &&
        Objects.equals(this.saleOfferId, saleOfferUpsertFactory.saleOfferId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(type, saleOfferId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SaleOfferUpsertFactory {\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    saleOfferId: ").append(toIndentedString(saleOfferId)).append("\n");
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

