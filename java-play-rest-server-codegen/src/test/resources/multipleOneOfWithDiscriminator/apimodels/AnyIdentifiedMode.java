package apimodels;

import apimodels.ModeB;
import apimodels.ModeC;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;
@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayRestServerCodegen", comments = "Generator version: 7.25.0")
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "distributionType", visible = true)
@JsonSubTypes({
  @JsonSubTypes.Type(value = ModeC.class, name = "A"),
  @JsonSubTypes.Type(value = ModeB.class, name = "B"),
})

public interface AnyIdentifiedMode  {
    public String getDistributionType();
}

