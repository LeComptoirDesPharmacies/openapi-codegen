package org.openapitools.model;

import java.util.Objects;
import io.swagger.annotations.ApiModel;
import com.fasterxml.jackson.annotation.JsonValue;
import org.openapitools.jackson.nullable.JsonNullable;
import javax.validation.Valid;
import javax.validation.constraints.*;

import com.fasterxml.jackson.annotation.JsonCreator;

/**
 * Is this sale offer enabled or not
 */
public enum SaleOfferStatus {
  
  WAITING_FOR_PRODUCT("WAITING_FOR_PRODUCT"),
  
  ENABLED("ENABLED"),
  
  DISABLED("DISABLED"),
  
  REFUSED("REFUSED"),
  
  ARCHIVED("ARCHIVED"),
  
  HOLIDAY("HOLIDAY"),
  
  ASKING_FOR_INVOICE("ASKING_FOR_INVOICE");

  private String value;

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

