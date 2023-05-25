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
public interface SearchUserApiWithUri extends ApiClient.Api {


  /**
   * Retrieve one user
   * 
   * @param userId The id of the user concerned by the request (required)
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  void getUser(URI baseUri, Long userId);

}
