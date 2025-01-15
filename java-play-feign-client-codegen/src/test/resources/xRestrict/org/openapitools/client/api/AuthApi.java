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
    "Accept: application/json",
  })
  void deleteRouteWithAuth( @RequestHeader("Authorization") String authorization);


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
    "Accept: application/json",
  })
  ApiResponse<Void> deleteRouteWithHttpInfoWithAuth( @RequestHeader("Authorization") String authorization);


  /**
   * Delete route
   * 
   */
  @RequestLine("DELETE")
  @Headers({
    "Accept: application/json",
  })
  void deleteRouteBaseURI(@Param("baseUri") URI baseUri);

  @RequestLine("DELETE")
  @Headers({
    "Accept: application/json",
  })
  void deleteRouteBaseURIWithAuth(@Param("baseUri") URI baseUri, @RequestHeader("Authorization") String authorization);

  /**
   * Delete route
   * 
   */
  @RequestLine("DELETE")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> deleteRouteBaseURIWithHttpInfo(@Param("baseUri") URI baseUri);

  @RequestLine("DELETE")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> deleteRouteBaseURIWithHttpInfoWithAuth(@Param("baseUri") URI baseUri, @RequestHeader("Authorization") String authorization);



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
    "Accept: application/json",
  })
  String getRouteWithAuth( @RequestHeader("Authorization") String authorization);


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
    "Accept: application/json",
  })
  ApiResponse<String> getRouteWithHttpInfoWithAuth( @RequestHeader("Authorization") String authorization);


  /**
   * Get route
   * 
   * @return String
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  String getRouteBaseURI(@Param("baseUri") URI baseUri);

  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  String getRouteBaseURIWithAuth(@Param("baseUri") URI baseUri, @RequestHeader("Authorization") String authorization);

  /**
   * Get route
   * 
   * @return String
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<String> getRouteBaseURIWithHttpInfo(@Param("baseUri") URI baseUri);

  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<String> getRouteBaseURIWithHttpInfoWithAuth(@Param("baseUri") URI baseUri, @RequestHeader("Authorization") String authorization);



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
    "Accept: application/json",
  })
  String postRouteWithAuth( @RequestHeader("Authorization") String authorization);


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
    "Accept: application/json",
  })
  ApiResponse<String> postRouteWithHttpInfoWithAuth( @RequestHeader("Authorization") String authorization);


  /**
   * Create route
   * 
   * @return String
   */
  @RequestLine("POST")
  @Headers({
    "Accept: application/json",
  })
  String postRouteBaseURI(@Param("baseUri") URI baseUri);

  @RequestLine("POST")
  @Headers({
    "Accept: application/json",
  })
  String postRouteBaseURIWithAuth(@Param("baseUri") URI baseUri, @RequestHeader("Authorization") String authorization);

  /**
   * Create route
   * 
   * @return String
   */
  @RequestLine("POST")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<String> postRouteBaseURIWithHttpInfo(@Param("baseUri") URI baseUri);

  @RequestLine("POST")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<String> postRouteBaseURIWithHttpInfoWithAuth(@Param("baseUri") URI baseUri, @RequestHeader("Authorization") String authorization);


}
