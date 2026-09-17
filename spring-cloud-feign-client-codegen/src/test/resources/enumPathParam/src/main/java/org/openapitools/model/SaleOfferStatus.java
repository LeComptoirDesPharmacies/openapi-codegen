package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonValue;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Is this sale offer enabled or not
 */

@Generated(value = "fr.lcdp.codegen.SpringCloudFeignClientCodegen", comments = "Generator version: 7.25.0")
public enum SaleOfferStatus {
  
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

  @JsonValue
  public String getValue() {
    return value;
  }

  @Override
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
}

