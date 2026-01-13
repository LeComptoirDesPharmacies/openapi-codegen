package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;
import org.openapitools.client.model.ApiResponse;

import org.openapitools.client.model.AnyMode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.net.URI;
import feign.*;
import utils.RestContext;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen", comments = "Generator version: 7.18.0")@RestContext(serviceName = "title", prefix = "")
public interface DefaultApi extends ApiClient.Api {


  /**
   * 
   * 
   * @return AnyMode
   */
  @RequestLine("GET /modes")
  @Headers({
    "Accept: [Ljava.lang.String;@7f9ab969",
  })
  AnyMode getMode();

  @RequestLine("GET /modes")
  @Headers({
  "Authorization: {authorization}",
    "Accept: [Ljava.lang.String;@7f9ab969",
  })
  AnyMode getMode( @Param("authorization") String authorization);


  /**
   * 
   * Similar to <code>getMode</code> but it also returns the http response headers .
   * 
   * @return A ApiResponse that wraps the response boyd and the http headers.
   */
  @RequestLine("GET /modes")
  @Headers({
    "Accept: [Ljava.lang.String;@7f9ab969",
  })
  ApiResponse<AnyMode> getModeWithHttpInfo();

  @RequestLine("GET /modes")
  @Headers({
      "Authorization: {authorization}",
    "Accept: [Ljava.lang.String;@7f9ab969",
  })
  ApiResponse<AnyMode> getModeWithHttpInfo( @Param("authorization") String authorization);


}
