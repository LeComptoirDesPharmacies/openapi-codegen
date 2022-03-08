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
}
