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
import utils.RestContext;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen", comments = "Generator version: 7.26.0")
@RestContext(serviceName = "LCDP REST API", prefix = "/v1")
public interface AuthApi extends ApiClient.Api {


  /**
   * Delete route
   * 
   */
  @RequestLine("DELETE /route")
  @Headers({
    "Accept: application/json",
  })
  void deleteRoute();

  @RequestLine("DELETE /route")
  @Headers({
  "Authorization: {authorization}",
    "Accept: application/json",
  })
  void deleteRoute( @Param("authorization") String authorization);


  /**
   * Delete route
   * Similar to <code>deleteRoute</code> but it also returns the http response headers .
   * 
   */
  @RequestLine("DELETE /route")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> deleteRouteWithHttpInfo();

  @RequestLine("DELETE /route")
  @Headers({
      "Authorization: {authorization}",
    "Accept: application/json",
  })
  ApiResponse<Void> deleteRouteWithHttpInfo( @Param("authorization") String authorization);



  /**
   * Get route
   * 
   * @return String
   */
  @RequestLine("GET /route")
  @Headers({
    "Accept: application/json",
  })
  String getRoute();

  @RequestLine("GET /route")
  @Headers({
  "Authorization: {authorization}",
    "Accept: application/json",
  })
  String getRoute( @Param("authorization") String authorization);


  /**
   * Get route
   * Similar to <code>getRoute</code> but it also returns the http response headers .
   * 
   * @return A ApiResponse that wraps the response boyd and the http headers.
   */
  @RequestLine("GET /route")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<String> getRouteWithHttpInfo();

  @RequestLine("GET /route")
  @Headers({
      "Authorization: {authorization}",
    "Accept: application/json",
  })
  ApiResponse<String> getRouteWithHttpInfo( @Param("authorization") String authorization);



  /**
   * Create route
   * 
   * @return String
   */
  @RequestLine("POST /route")
  @Headers({
    "Accept: application/json",
  })
  String postRoute();

  @RequestLine("POST /route")
  @Headers({
  "Authorization: {authorization}",
    "Accept: application/json",
  })
  String postRoute( @Param("authorization") String authorization);


  /**
   * Create route
   * Similar to <code>postRoute</code> but it also returns the http response headers .
   * 
   * @return A ApiResponse that wraps the response boyd and the http headers.
   */
  @RequestLine("POST /route")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<String> postRouteWithHttpInfo();

  @RequestLine("POST /route")
  @Headers({
      "Authorization: {authorization}",
    "Accept: application/json",
  })
  ApiResponse<String> postRouteWithHttpInfo( @Param("authorization") String authorization);


}
