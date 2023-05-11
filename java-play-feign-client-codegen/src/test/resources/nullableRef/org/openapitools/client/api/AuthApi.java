package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;
import org.openapitools.client.model.ApiResponse;

import org.openapitools.client.model.Session;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import feign.*;
import utils.RestContext;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen")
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

  /**
   * 
   * Similar to <code>getSession</code> but it also returns the http response headers .
   * 
   * @param sessionId The id of the session to retrieve (required)
   * @return A ApiResponse that wraps the response boyd and the http headers.
   */
  @RequestLine("GET /session/{sessionId}")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Session> getSessionWithHttpInfo(@Param("sessionId") String sessionId);


}
