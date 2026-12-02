package apimodels;

import apimodels.Factory;
import apimodels.AnyFactory;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.Objects;
import javax.validation.constraints.*;
import javax.validation.Valid;
/**
 * SaleOfferUpsertFactory
 */
@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayRestServerCodegen", comments = "Generator version: 7.26.0")
@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class SaleOfferUpsertFactory extends Factory implements AnyFactory {
  @JsonProperty("saleOfferId")
  private  Integer saleOfferId;

  public SaleOfferUpsertFactory saleOfferId(Integer saleOfferId) {
    this.saleOfferId = saleOfferId;
    return this;
  }

   /**
   * Get saleOfferId
   * @return saleOfferId
  **/
  public Integer getSaleOfferId() {
    return saleOfferId;
  }

  public void setSaleOfferId(Integer saleOfferId) {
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
    return Objects.equals(saleOfferId, saleOfferUpsertFactory.saleOfferId) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(saleOfferId, super.hashCode());
  }

  @SuppressWarnings("StringBufferReplaceableByString")
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SaleOfferUpsertFactory {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    saleOfferId: ").append(toIndentedString(saleOfferId)).append("\n");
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

