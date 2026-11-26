package apimodels;

import apimodels.ProductUpsertFactory;
import apimodels.SaleOfferUpsertFactory;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;
@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayRestServerCodegen", comments = "Generator version: 7.26.0")
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "type", visible = true)
@JsonSubTypes({
  @JsonSubTypes.Type(value = ProductUpsertFactory.class, name = "PRODUCT_UPSERT"),
  @JsonSubTypes.Type(value = SaleOfferUpsertFactory.class, name = "SALE_OFFER_UPSERT"),
})

public interface AnyFactory  {
    public String getType();
}

