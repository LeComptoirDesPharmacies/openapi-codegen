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
public interface SearchUserFeatureApi extends ApiClient.Api {


  /**
   * Get features relatives to an user
   * 
   */
  @RequestLine("GET /users/features")
  @Headers({
    "Accept: application/json",
  })
  void getUserFeatures();

  @RequestLine("GET /users/features")
  @Headers({
    "Accept: application/json",
  })
  void getUserFeaturesWithAuth( @RequestHeader("Authorization") String authorization);


  /**
   * Get features relatives to an user
   * Similar to <code>getUserFeatures</code> but it also returns the http response headers .
   * 
   */
  @RequestLine("GET /users/features")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> getUserFeaturesWithHttpInfo();

  @RequestLine("GET /users/features")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> getUserFeaturesWithHttpInfoWithAuth( @RequestHeader("Authorization") String authorization);


  /**
   * Get features relatives to an user
   * 
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  void getUserFeaturesBaseURI(@Param("baseUri") URI baseUri);

  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  void getUserFeaturesBaseURIWithAuth(@Param("baseUri") URI baseUri, @RequestHeader("Authorization") String authorization);

  /**
   * Get features relatives to an user
   * 
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> getUserFeaturesBaseURIWithHttpInfo(@Param("baseUri") URI baseUri);

  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> getUserFeaturesBaseURIWithHttpInfoWithAuth(@Param("baseUri") URI baseUri, @RequestHeader("Authorization") String authorization);


}
