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

  @RequestLine("POST /rfis")
  @Headers({
    "Accept: application/json",
  })
  void createRfiWithAuth( @RequestHeader("Authorization") String authorization);


  /**
   * Contact form
   * Similar to <code>createRfi</code> but it also returns the http response headers .
   * 
   */
  @RequestLine("POST /rfis")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> createRfiWithHttpInfo();

  @RequestLine("POST /rfis")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> createRfiWithHttpInfoWithAuth( @RequestHeader("Authorization") String authorization);


  /**
   * Contact form
   * 
   */
  @RequestLine("POST")
  @Headers({
    "Accept: application/json",
  })
  void createRfiBaseURI(@Param("baseUri") URI baseUri);

  @RequestLine("POST")
  @Headers({
    "Accept: application/json",
  })
  void createRfiBaseURIWithAuth(@Param("baseUri") URI baseUri, @RequestHeader("Authorization") String authorization);

  /**
   * Contact form
   * 
   */
  @RequestLine("POST")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> createRfiBaseURIWithHttpInfo(@Param("baseUri") URI baseUri);

  @RequestLine("POST")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> createRfiBaseURIWithHttpInfoWithAuth(@Param("baseUri") URI baseUri, @RequestHeader("Authorization") String authorization);


}
