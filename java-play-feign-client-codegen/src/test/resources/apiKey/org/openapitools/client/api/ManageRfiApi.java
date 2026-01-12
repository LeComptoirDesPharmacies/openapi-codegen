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

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen", comments = "Generator version: 7.18.0")@RestContext(serviceName = "LCDP REST API", prefix = "/api/v1")
public interface ManageRfiApi extends ApiClient.Api {


  /**
   * Contact form
   * 
   */
  @RequestLine("POST /rfis")
  @Headers({
    "Accept: [Ljava.lang.String;@1c6e0a08",
  })
  void createRfi();

  @RequestLine("POST /rfis")
  @Headers({
  "Authorization: {authorization}",
    "Accept: [Ljava.lang.String;@1c6e0a08",
  })
  void createRfi( @Param("authorization") String authorization);


  /**
   * Contact form
   * Similar to <code>createRfi</code> but it also returns the http response headers .
   * 
   */
  @RequestLine("POST /rfis")
  @Headers({
    "Accept: [Ljava.lang.String;@1c6e0a08",
  })
  ApiResponse<Void> createRfiWithHttpInfo();

  @RequestLine("POST /rfis")
  @Headers({
      "Authorization: {authorization}",
    "Accept: [Ljava.lang.String;@1c6e0a08",
  })
  ApiResponse<Void> createRfiWithHttpInfo( @Param("authorization") String authorization);


}
