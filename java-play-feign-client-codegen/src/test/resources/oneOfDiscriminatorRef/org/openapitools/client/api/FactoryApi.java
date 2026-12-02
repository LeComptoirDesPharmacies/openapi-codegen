package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;
import org.openapitools.client.model.ApiResponse;

import org.openapitools.client.model.AnyFactory;
import org.openapitools.client.model.AnyPayment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.net.URI;
import feign.*;
import utils.RestContext;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen", comments = "Generator version: 7.26.0")
@RestContext(serviceName = "LCDP REST API", prefix = "")
public interface FactoryApi extends ApiClient.Api {


  /**
   * 
   * 
   * @param anyFactory  (required)
   * @return AnyPayment
   */
  @RequestLine("POST /factories")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  AnyPayment createFactory(@javax.annotation.Nonnull AnyFactory anyFactory);

  @RequestLine("POST /factories")
  @Headers({
  "Authorization: {authorization}",
    "Content-Type: application/json",
    "Accept: application/json",
  })
  AnyPayment createFactory(@javax.annotation.Nonnull AnyFactory anyFactory,  @Param("authorization") String authorization);


  /**
   * 
   * Similar to <code>createFactory</code> but it also returns the http response headers .
   * 
   * @param anyFactory  (required)
   * @return A ApiResponse that wraps the response boyd and the http headers.
   */
  @RequestLine("POST /factories")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  ApiResponse<AnyPayment> createFactoryWithHttpInfo(@javax.annotation.Nonnull AnyFactory anyFactory);

  @RequestLine("POST /factories")
  @Headers({
      "Authorization: {authorization}",
    "Content-Type: application/json",
    "Accept: application/json",
  })
  ApiResponse<AnyPayment> createFactoryWithHttpInfo(@javax.annotation.Nonnull AnyFactory anyFactory,  @Param("authorization") String authorization);


}
