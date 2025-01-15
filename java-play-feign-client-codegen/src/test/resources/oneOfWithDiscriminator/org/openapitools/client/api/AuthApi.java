package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;
import org.openapitools.client.model.ApiResponse;

import org.openapitools.client.model.AnyAuthenticationCredential;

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
   * @param anyAuthenticationCredential Credentials to use in order to create the session (required)
   */
  @RequestLine("POST /token")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  void login(AnyAuthenticationCredential anyAuthenticationCredential);

  @RequestLine("POST /token")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  void loginWithAuth(AnyAuthenticationCredential anyAuthenticationCredential,  @RequestHeader("Authorization") String authorization);


  /**
   * Create a new session
   * Similar to <code>login</code> but it also returns the http response headers .
   * 
   * @param anyAuthenticationCredential Credentials to use in order to create the session (required)
   */
  @RequestLine("POST /token")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  ApiResponse<Void> loginWithHttpInfo(AnyAuthenticationCredential anyAuthenticationCredential);

  @RequestLine("POST /token")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  ApiResponse<Void> loginWithHttpInfoWithAuth(AnyAuthenticationCredential anyAuthenticationCredential,  @RequestHeader("Authorization") String authorization);


  /**
   * Create a new session
   * 
   * @param anyAuthenticationCredential Credentials to use in order to create the session (required)
   */
  @RequestLine("POST")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  void loginBaseURI(@Param("baseUri") URI baseUri,@Param("anyAuthenticationCredential") AnyAuthenticationCredential anyAuthenticationCredential);

  @RequestLine("POST")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  void loginBaseURIWithAuth(@Param("baseUri") URI baseUri,@Param("anyAuthenticationCredential") AnyAuthenticationCredential anyAuthenticationCredential, @RequestHeader("Authorization") String authorization);

  /**
   * Create a new session
   * 
   * @param anyAuthenticationCredential Credentials to use in order to create the session (required)
   */
  @RequestLine("POST")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  ApiResponse<Void> loginBaseURIWithHttpInfo(@Param("baseUri") URI baseUri,@Param("anyAuthenticationCredential") AnyAuthenticationCredential anyAuthenticationCredential);

  @RequestLine("POST")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  ApiResponse<Void> loginBaseURIWithHttpInfoWithAuth(@Param("baseUri") URI baseUri,@Param("anyAuthenticationCredential") AnyAuthenticationCredential anyAuthenticationCredential, @RequestHeader("Authorization") String authorization);


}
