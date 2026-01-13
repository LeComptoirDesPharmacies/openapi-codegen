package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;
import org.openapitools.client.model.ApiResponse;

import org.openapitools.client.model.Session;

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
   * 
   * 
   * @return List&lt;Session&gt;
   */
  @RequestLine("GET /sessions")
  @Headers({
    "Accept: [Ljava.lang.String;@66e8997c",
  })
  List<Session> getSessions();

  @RequestLine("GET /sessions")
  @Headers({
  "Authorization: {authorization}",
    "Accept: [Ljava.lang.String;@66e8997c",
  })
  List<Session> getSessions( @Param("authorization") String authorization);


  /**
   * 
   * Similar to <code>getSessions</code> but it also returns the http response headers .
   * 
   * @return A ApiResponse that wraps the response boyd and the http headers.
   */
  @RequestLine("GET /sessions")
  @Headers({
    "Accept: [Ljava.lang.String;@66e8997c",
  })
  ApiResponse<List<Session>> getSessionsWithHttpInfo();

  @RequestLine("GET /sessions")
  @Headers({
      "Authorization: {authorization}",
    "Accept: [Ljava.lang.String;@66e8997c",
  })
  ApiResponse<List<Session>> getSessionsWithHttpInfo( @Param("authorization") String authorization);


}
