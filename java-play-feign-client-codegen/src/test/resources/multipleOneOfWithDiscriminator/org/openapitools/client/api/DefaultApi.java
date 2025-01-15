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
import org.springframework.web.bind.annotation.RequestHeader;
import utils.RestContext;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen")
@RestContext(serviceName = "title", prefix = "")
public interface DefaultApi extends ApiClient.Api {


  /**
   * 
   * 
   * @return AnyMode
   */
  @RequestLine("GET /modes")
  @Headers({
    "Accept: application/json",
  })
  AnyMode getMode();

  @RequestLine("GET /modes")
  @Headers({
    "Accept: application/json",
  })
  AnyMode getModeWithAuth( @RequestHeader("Authorization") String authorization);


  /**
   * 
   * Similar to <code>getMode</code> but it also returns the http response headers .
   * 
   * @return A ApiResponse that wraps the response boyd and the http headers.
   */
  @RequestLine("GET /modes")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<AnyMode> getModeWithHttpInfo();

  @RequestLine("GET /modes")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<AnyMode> getModeWithHttpInfoWithAuth( @RequestHeader("Authorization") String authorization);


  /**
   * 
   * 
   * @return AnyMode
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  AnyMode getModeBaseURI(@Param("baseUri") URI baseUri);

  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  AnyMode getModeBaseURIWithAuth(@Param("baseUri") URI baseUri, @RequestHeader("Authorization") String authorization);

  /**
   * 
   * 
   * @return AnyMode
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<AnyMode> getModeBaseURIWithHttpInfo(@Param("baseUri") URI baseUri);

  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<AnyMode> getModeBaseURIWithHttpInfoWithAuth(@Param("baseUri") URI baseUri, @RequestHeader("Authorization") String authorization);


}
