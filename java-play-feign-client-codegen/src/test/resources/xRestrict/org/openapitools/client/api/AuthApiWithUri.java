package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.net.URI;
import utils.RestContext;
import feign.*;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen")
@RestContext(serviceName = "LCDP REST API", prefix = "/v1")
public interface AuthApiWithUri extends ApiClient.Api {


  /**
   * Delete route
   * 
   */
  @RequestLine("DELETE")
  @Headers({
    "Accept: application/json",
  })
  void deleteRoute(URI baseUri);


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

}
