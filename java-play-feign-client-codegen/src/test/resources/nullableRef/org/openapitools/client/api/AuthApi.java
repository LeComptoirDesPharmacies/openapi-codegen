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
import org.springframework.web.bind.annotation.RequestHeader;
import utils.RestContext;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen")
@RestContext(serviceName = "LCDP REST API", prefix = "/v1")
public interface AuthApi extends ApiClient.Api {


  /**
   * 
   * 
   * @return List&lt;Session&gt;
   */
  @RequestLine("GET /sessions")
  @Headers({
    "Accept: application/json",
  })
  List<Session> getSessions();

  @RequestLine("GET /sessions")
  @Headers({
    "Accept: application/json",
  })
  List<Session> getSessionsWithAuth( @RequestHeader("Authorization") String authorization);


  /**
   * 
   * Similar to <code>getSessions</code> but it also returns the http response headers .
   * 
   * @return A ApiResponse that wraps the response boyd and the http headers.
   */
  @RequestLine("GET /sessions")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<List<Session>> getSessionsWithHttpInfo();

  @RequestLine("GET /sessions")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<List<Session>> getSessionsWithHttpInfoWithAuth( @RequestHeader("Authorization") String authorization);


  /**
   * 
   * 
   * @return List&lt;Session&gt;
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  List<Session> getSessionsBaseURI(@Param("baseUri") URI baseUri);

  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  List<Session> getSessionsBaseURIWithAuth(@Param("baseUri") URI baseUri, @RequestHeader("Authorization") String authorization);

  /**
   * 
   * 
   * @return List&lt;Session&gt;
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<List<Session>> getSessionsBaseURIWithHttpInfo(@Param("baseUri") URI baseUri);

  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<List<Session>> getSessionsBaseURIWithHttpInfoWithAuth(@Param("baseUri") URI baseUri, @RequestHeader("Authorization") String authorization);


}
