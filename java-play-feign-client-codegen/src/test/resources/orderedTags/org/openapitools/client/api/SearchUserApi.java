package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;
import org.openapitools.client.model.ApiResponse;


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
public interface SearchUserApi extends ApiClient.Api {


  /**
   * Retrieve one user
   * 
   * @param userId The id of the user concerned by the request (required)
   */
  @RequestLine("GET /users/{userId}")
  @Headers({
    "Accept: application/json",
  })
  void getUser(@Param("userId") Long userId);

  @RequestLine("GET /users/{userId}")
  @Headers({
    "Accept: application/json",
  })
  void getUserWithAuth(@Param("userId") Long userId,  @RequestHeader("Authorization") String authorization);


  /**
   * Retrieve one user
   * Similar to <code>getUser</code> but it also returns the http response headers .
   * 
   * @param userId The id of the user concerned by the request (required)
   */
  @RequestLine("GET /users/{userId}")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> getUserWithHttpInfo(@Param("userId") Long userId);

  @RequestLine("GET /users/{userId}")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> getUserWithHttpInfoWithAuth(@Param("userId") Long userId,  @RequestHeader("Authorization") String authorization);


  /**
   * Retrieve one user
   * 
   * @param userId The id of the user concerned by the request (required)
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  void getUserBaseURI(@Param("baseUri") URI baseUri,@Param("userId") Long userId);

  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  void getUserBaseURIWithAuth(@Param("baseUri") URI baseUri,@Param("userId") Long userId, @RequestHeader("Authorization") String authorization);

  /**
   * Retrieve one user
   * 
   * @param userId The id of the user concerned by the request (required)
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> getUserBaseURIWithHttpInfo(@Param("baseUri") URI baseUri,@Param("userId") Long userId);

  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> getUserBaseURIWithHttpInfoWithAuth(@Param("baseUri") URI baseUri,@Param("userId") Long userId, @RequestHeader("Authorization") String authorization);


}
