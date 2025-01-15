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
import org.springframework.web.bind.annotation.RequestHeader;
import utils.RestContext;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen")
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
  String login(Credential credential);

  @RequestLine("POST /session")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  String login(Credential credential,  @Param("Authorization") String authorization);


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
  ApiResponse<String> loginWithHttpInfo(Credential credential);

  @RequestLine("POST /session")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  ApiResponse<String> loginWithHttpInfo(Credential credential,  @Param("Authorization") String authorization);


  /**
   * Create a new session
   * 
   * @param credential Credentials to use in order to create the session (required)
   * @return String
   */
  @RequestLine("POST")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  String login(URI baseUri, Credential credential);

  @RequestLine("POST")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  String login(URI baseUri, Credential credential, @Param("Authorization") String authorization);

  /**
   * Create a new session
   * 
   * @param credential Credentials to use in order to create the session (required)
   * @return String
   */
  @RequestLine("POST")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  ApiResponse<String> loginWithHttpInfo(URI baseUri, Credential credential);

  @RequestLine("POST")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  ApiResponse<String> loginWithHttpInfo(URI baseUri, Credential credential, @Param("Authorization") String authorization);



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
  void logout(@Param("sessionId") Long sessionId, @Param("authorization") String authorization);

  @RequestLine("DELETE /session/{sessionId}")
  @Headers({
    "Accept: application/json",
      "Authorization: {Authorization}"
    "authorization: {authorization}"
  })
  void logout(@Param("sessionId") Long sessionId, @Param("authorization") String authorization,  @Param("Authorization") String authorization);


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
  ApiResponse<Void> logoutWithHttpInfo(@Param("sessionId") Long sessionId, @Param("authorization") String authorization);

  @RequestLine("DELETE /session/{sessionId}")
  @Headers({
    "Accept: application/json",
          "Authorization: {Authorization}"
    "authorization: {authorization}"
  })
  ApiResponse<Void> logoutWithHttpInfo(@Param("sessionId") Long sessionId, @Param("authorization") String authorization,  @Param("Authorization") String authorization);


  /**
   * Delete an existing session
   * 
   * @param sessionId Session id to delete (required)
   * @param authorization  (optional)
   */
  @RequestLine("DELETE")
  @Headers({
    "Accept: application/json",
    "authorization: {authorization}"
  })
  void logout(URI baseUri, Long sessionId, String authorization);

  @RequestLine("DELETE")
  @Headers({
    "Accept: application/json",
          "Authorization: {Authorization}"
    "authorization: {authorization}"
  })
  void logout(URI baseUri, Long sessionId, String authorization, @Param("Authorization") String authorization);

  /**
   * Delete an existing session
   * 
   * @param sessionId Session id to delete (required)
   * @param authorization  (optional)
   */
  @RequestLine("DELETE")
  @Headers({
    "Accept: application/json",
    "authorization: {authorization}"
  })
  ApiResponse<Void> logoutWithHttpInfo(URI baseUri, Long sessionId, String authorization);

  @RequestLine("DELETE")
  @Headers({
    "Accept: application/json",
          "Authorization: {Authorization}"
    "authorization: {authorization}"
  })
  ApiResponse<Void> logoutWithHttpInfo(URI baseUri, Long sessionId, String authorization, @Param("Authorization") String authorization);


}
