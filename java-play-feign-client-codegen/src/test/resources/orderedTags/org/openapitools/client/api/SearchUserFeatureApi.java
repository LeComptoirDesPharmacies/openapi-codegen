package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import utils.RestContext;
import feign.*;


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
}
