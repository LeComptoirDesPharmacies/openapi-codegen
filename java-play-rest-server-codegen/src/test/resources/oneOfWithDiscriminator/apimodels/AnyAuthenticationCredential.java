package apimodels;

import apimodels.LoginCredential;
import apimodels.RefreshSessionCredential;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;
@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayRestServerCodegen", comments = "Generator version: 7.18.0")
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "grantType", visible = true)
@JsonSubTypes({
  @JsonSubTypes.Type(value = LoginCredential.class, name = "password"),
  @JsonSubTypes.Type(value = RefreshSessionCredential.class, name = "refresh_token"),
})

public interface AnyAuthenticationCredential  {
    public String getGrantType();
}

