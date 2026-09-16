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
 * RefreshSessionCredential
 */

@Generated(value = "fr.lcdp.codegen.SpringCloudFeignClientCodegen", comments = "Generator version: 7.25.0")
public class RefreshSessionCredential implements AnyAuthenticationCredential {

  private String grantType;

  private String refreshToken;

  public RefreshSessionCredential() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public RefreshSessionCredential(String grantType, String refreshToken) {
    this.grantType = grantType;
    this.refreshToken = refreshToken;
  }

  public RefreshSessionCredential grantType(String grantType) {
    this.grantType = grantType;
    return this;
  }

  /**
   * Action allowed by the request
   * @return grantType
   */
  @NotNull @Pattern(regexp = "^(password|refresh_token)$") 
  @Schema(name = "grantType", description = "Action allowed by the request", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("grantType")
  public String getGrantType() {
    return grantType;
  }

  @JsonProperty("grantType")
  public void setGrantType(String grantType) {
    this.grantType = grantType;
  }

  public RefreshSessionCredential refreshToken(String refreshToken) {
    this.refreshToken = refreshToken;
    return this;
  }

  /**
   * Get refreshToken
   * @return refreshToken
   */
  @NotNull 
  @Schema(name = "refreshToken", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("refreshToken")
  public String getRefreshToken() {
    return refreshToken;
  }

  @JsonProperty("refreshToken")
  public void setRefreshToken(String refreshToken) {
    this.refreshToken = refreshToken;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RefreshSessionCredential refreshSessionCredential = (RefreshSessionCredential) o;
    return Objects.equals(this.grantType, refreshSessionCredential.grantType) &&
        Objects.equals(this.refreshToken, refreshSessionCredential.refreshToken);
  }

  @Override
  public int hashCode() {
    return Objects.hash(grantType, refreshToken);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RefreshSessionCredential {\n");
    sb.append("    grantType: ").append(toIndentedString(grantType)).append("\n");
    sb.append("    refreshToken: ").append(toIndentedString(refreshToken)).append("\n");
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

