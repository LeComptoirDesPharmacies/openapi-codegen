package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import utils.RestContext;
import feign.*;


@RestContext(serviceName = "LCDP REST API", prefix = "/api/v1")
public interface ManageRfiApi extends ApiClient.Api {


  /**
   * Contact form
   * 
   */
  @RequestLine("POST /rfis")
  @Headers({
    "Accept: application/json",
  })
  void createRfi();
}
