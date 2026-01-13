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
public interface SearchUserFeatureApi extends ApiClient.Api {


  /**
   * Get features relatives to an user
   * 
   */
  @RequestLine("GET /users/features")
  @Headers({
    "Accept: [Ljava.lang.String;@74aa9c72",
  })
  void getUserFeatures();

  @RequestLine("GET /users/features")
  @Headers({
  "Authorization: {authorization}",
    "Accept: [Ljava.lang.String;@74aa9c72",
  })
  void getUserFeatures( @Param("authorization") String authorization);


  /**
   * Get features relatives to an user
   * Similar to <code>getUserFeatures</code> but it also returns the http response headers .
   * 
   */
  @RequestLine("GET /users/features")
  @Headers({
    "Accept: [Ljava.lang.String;@74aa9c72",
  })
  ApiResponse<Void> getUserFeaturesWithHttpInfo();

  @RequestLine("GET /users/features")
  @Headers({
      "Authorization: {authorization}",
    "Accept: [Ljava.lang.String;@74aa9c72",
  })
  ApiResponse<Void> getUserFeaturesWithHttpInfo( @Param("authorization") String authorization);


}
