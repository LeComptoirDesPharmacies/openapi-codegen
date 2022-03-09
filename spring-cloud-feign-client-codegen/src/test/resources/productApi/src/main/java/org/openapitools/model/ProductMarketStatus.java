package org.openapitools.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonValue;
import org.openapitools.jackson.nullable.JsonNullable;
import javax.validation.Valid;
import javax.validation.constraints.*;

import com.fasterxml.jackson.annotation.JsonCreator;

/**
 * Gets or Sets ProductMarketStatus
 */
public enum ProductMarketStatus {
  
  AVAILABLE("AVAILABLE"),
  
  DELETED("DELETED"),
  
  PHARMACO("PHARMACO"),
  
  NEW("NEW"),
  
  DELETED_ONEYEAR("DELETED_ONEYEAR"),
  
  PHARMACO_ONEYEAR("PHARMACO_ONEYEAR");

  private String value;

  ProductMarketStatus(String value) {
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
  public static ProductMarketStatus fromValue(String value) {
    for (ProductMarketStatus b : ProductMarketStatus.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }
}

