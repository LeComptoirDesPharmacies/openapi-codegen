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

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen", comments = "Generator version: 7.18.0")@RestContext(serviceName = "LCDP REST API", prefix = "/v1")
public interface AuthApi extends ApiClient.Api {


  /**
   * Delete route
   * 
   */
  @RequestLine("DELETE /route")
  @Headers({
    "Accept: [Ljava.lang.String;@69a2b3b6",
  })
  void deleteRoute();

  @RequestLine("DELETE /route")
  @Headers({
  "Authorization: {authorization}",
    "Accept: [Ljava.lang.String;@69a2b3b6",
  })
  void deleteRoute( @Param("authorization") String authorization);


  /**
   * Delete route
   * Similar to <code>deleteRoute</code> but it also returns the http response headers .
   * 
   */
  @RequestLine("DELETE /route")
  @Headers({
    "Accept: [Ljava.lang.String;@69a2b3b6",
  })
  ApiResponse<Void> deleteRouteWithHttpInfo();

  @RequestLine("DELETE /route")
  @Headers({
      "Authorization: {authorization}",
    "Accept: [Ljava.lang.String;@69a2b3b6",
  })
  ApiResponse<Void> deleteRouteWithHttpInfo( @Param("authorization") String authorization);



  /**
   * Get route
   * 
   * @return String
   */
  @RequestLine("GET /route")
  @Headers({
    "Accept: [Ljava.lang.String;@4f3e7344",
  })
  String getRoute();

  @RequestLine("GET /route")
  @Headers({
  "Authorization: {authorization}",
    "Accept: [Ljava.lang.String;@4f3e7344",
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
    "Accept: [Ljava.lang.String;@4f3e7344",
  })
  ApiResponse<String> getRouteWithHttpInfo();

  @RequestLine("GET /route")
  @Headers({
      "Authorization: {authorization}",
    "Accept: [Ljava.lang.String;@4f3e7344",
  })
  ApiResponse<String> getRouteWithHttpInfo( @Param("authorization") String authorization);



  /**
   * Create route
   * 
   * @return String
   */
  @RequestLine("POST /route")
  @Headers({
    "Accept: [Ljava.lang.String;@7808f638",
  })
  String postRoute();

  @RequestLine("POST /route")
  @Headers({
  "Authorization: {authorization}",
    "Accept: [Ljava.lang.String;@7808f638",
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
    "Accept: [Ljava.lang.String;@7808f638",
  })
  ApiResponse<String> postRouteWithHttpInfo();

  @RequestLine("POST /route")
  @Headers({
      "Authorization: {authorization}",
    "Accept: [Ljava.lang.String;@7808f638",
  })
  ApiResponse<String> postRouteWithHttpInfo( @Param("authorization") String authorization);


}
