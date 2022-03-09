package org.openapitools.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonValue;
import org.openapitools.jackson.nullable.JsonNullable;
import javax.validation.Valid;
import javax.validation.constraints.*;

import com.fasterxml.jackson.annotation.JsonCreator;

/**
 * Gets or Sets ProductStatus
 */
public enum ProductStatus {
  
  VALIDATED("VALIDATED"),
  
  WAITING_FOR_VALIDATION("WAITING_FOR_VALIDATION"),
  
  ARCHIVED("ARCHIVED"),
  
  UNIT_PRICE_UPDATED("UNIT_PRICE_UPDATED");

  private String value;

  ProductStatus(String value) {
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
  public static ProductStatus fromValue(String value) {
    for (ProductStatus b : ProductStatus.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }
}

