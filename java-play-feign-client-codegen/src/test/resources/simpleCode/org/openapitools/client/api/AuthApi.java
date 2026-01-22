package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;
import org.openapitools.client.model.ApiResponse;

import org.openapitools.client.model.Credential;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.net.URI;
import feign.*;
import utils.RestContext;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen", comments = "Generator version: 7.18.0")
@RestContext(serviceName = "LCDP REST API", prefix = "/v1")
public interface AuthApi extends ApiClient.Api {


  /**
   * Create a new session
   * 
   * @param credential Credentials to use in order to create the session (required)
   * @return String
   */
  @RequestLine("POST /session")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  String login(@javax.annotation.Nonnull Credential credential});

  @RequestLine("POST /session")
  @Headers({
  "Authorization: {authorization}",
    "Content-Type: application/json",
    "Accept: application/json",
  })
  String login(@javax.annotation.Nonnull Credential credential},  @Param("authorization") String authorization);


  /**
   * Create a new session
   * Similar to <code>login</code> but it also returns the http response headers .
   * 
   * @param credential Credentials to use in order to create the session (required)
   * @return A ApiResponse that wraps the response boyd and the http headers.
   */
  @RequestLine("POST /session")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  ApiResponse<String> loginWithHttpInfo(@javax.annotation.Nonnull Credential credential});

  @RequestLine("POST /session")
  @Headers({
      "Authorization: {authorization}",
    "Content-Type: application/json",
    "Accept: application/json",
  })
  ApiResponse<String> loginWithHttpInfo(@javax.annotation.Nonnull Credential credential},  @Param("authorization") String authorization);



  /**
   * Delete an existing session
   * 
   * @param sessionId Session id to delete (required)
   * @param authorization  (optional)
   */
  @RequestLine("DELETE /session/{sessionId}")
  @Headers({
    "Accept: application/json",
    "authorization: {authorization}"
  })
  void logout(@Param("sessionId") @javax.annotation.Nonnull Long sessionId}, @Param("authorization") @javax.annotation.Nullable String authorization});

  @RequestLine("DELETE /session/{sessionId}")
  @Headers({
  "Authorization: {authorization}",
    "Accept: application/json",
    "authorization: {authorization}"
  })
  void logout(@Param("sessionId") @javax.annotation.Nonnull Long sessionId}, @Param("authorization") @javax.annotation.Nullable String authorization},  @Param("authorization") String authorization);


  /**
   * Delete an existing session
   * Similar to <code>logout</code> but it also returns the http response headers .
   * 
   * @param sessionId Session id to delete (required)
   * @param authorization  (optional)
   */
  @RequestLine("DELETE /session/{sessionId}")
  @Headers({
    "Accept: application/json",
    "authorization: {authorization}"
  })
  ApiResponse<Void> logoutWithHttpInfo(@Param("sessionId") @javax.annotation.Nonnull Long sessionId}, @Param("authorization") @javax.annotation.Nullable String authorization});

  @RequestLine("DELETE /session/{sessionId}")
  @Headers({
      "Authorization: {authorization}",
    "Accept: application/json",
    "authorization: {authorization}"
  })
  ApiResponse<Void> logoutWithHttpInfo(@Param("sessionId") @javax.annotation.Nonnull Long sessionId}, @Param("authorization") @javax.annotation.Nullable String authorization},  @Param("authorization") String authorization);


}
