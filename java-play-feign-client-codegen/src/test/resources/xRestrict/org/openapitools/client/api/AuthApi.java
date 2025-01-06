package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;
import org.openapitools.client.model.ApiResponse;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import feign.*;
import utils.RestContext;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen")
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
  void deleteRoute( @RequestHeader("Authorization") String authorization);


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
  ApiResponse<Void> deleteRouteWithHttpInfo( @RequestHeader("Authorization") String authorization);


    /**
    * CUSTOM LCDP
    **/

  /**
   * Delete route
   * 
   */
  @RequestLine("DELETE")
  @Headers({
    "Accept: application/json",
  })
  void deleteRoute(URI baseUri);
  void deleteRoute(URI baseUri, @RequestHeader("Authorization") String authorization);

  /**
   * Delete route
   * 
   */
  @RequestLine("DELETE")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> deleteRouteWithHttpInfo(URI baseUri);
  ApiResponse<Void> deleteRouteWithHttpInfo(URI baseUri, @RequestHeader("Authorization") String authorization);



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
  String getRoute( @RequestHeader("Authorization") String authorization);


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
  ApiResponse<String> getRouteWithHttpInfo( @RequestHeader("Authorization") String authorization);


    /**
    * CUSTOM LCDP
    **/

  /**
   * Get route
   * 
   * @return String
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  String getRoute(URI baseUri);
  String getRoute(URI baseUri, @RequestHeader("Authorization") String authorization);

  /**
   * Get route
   * 
   * @return String
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<String> getRouteWithHttpInfo(URI baseUri);
  ApiResponse<String> getRouteWithHttpInfo(URI baseUri, @RequestHeader("Authorization") String authorization);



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
  String postRoute( @RequestHeader("Authorization") String authorization);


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
  ApiResponse<String> postRouteWithHttpInfo( @RequestHeader("Authorization") String authorization);


    /**
    * CUSTOM LCDP
    **/

  /**
   * Create route
   * 
   * @return String
   */
  @RequestLine("POST")
  @Headers({
    "Accept: application/json",
  })
  String postRoute(URI baseUri);
  String postRoute(URI baseUri, @RequestHeader("Authorization") String authorization);

  /**
   * Create route
   * 
   * @return String
   */
  @RequestLine("POST")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<String> postRouteWithHttpInfo(URI baseUri);
  ApiResponse<String> postRouteWithHttpInfo(URI baseUri, @RequestHeader("Authorization") String authorization);


}
