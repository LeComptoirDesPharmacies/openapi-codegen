package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;

import org.openapitools.client.model.Session;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import utils.RestContext;
import feign.*;


@RestContext(serviceName = "LCDP REST API", prefix = "/v1")
public interface AuthApi extends ApiClient.Api {


  /**
   * 
   * 
   * @param sessionId The id of the session to retrieve (required)
   * @return Session
   */
  @RequestLine("GET /session/{sessionId}")
  @Headers({
    "Accept: application/json",
  })
  Session getSession(@Param("sessionId") String sessionId);
}
