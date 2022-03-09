package org.openapitools.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.openapitools.model.LoginCredential;
import org.openapitools.model.RefreshSessionCredential;
import org.openapitools.jackson.nullable.JsonNullable;
import javax.validation.Valid;
import javax.validation.constraints.*;


@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "grantType", visible = true)
@JsonSubTypes({
  @JsonSubTypes.Type(value = LoginCredential.class, name = "password"),
  @JsonSubTypes.Type(value = RefreshSessionCredential.class, name = "refresh_token"),
})

public interface AnyAuthenticationCredential  {
    public String getGrantType();
}
