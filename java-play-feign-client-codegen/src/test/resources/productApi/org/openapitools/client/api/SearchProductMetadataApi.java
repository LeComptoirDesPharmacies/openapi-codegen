package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;
import org.openapitools.client.model.ApiResponse;

import org.openapitools.client.model.ProductSecondaryType;
import org.openapitools.client.model.ProductType;
import org.openapitools.client.model.RestError;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.net.URI;
import feign.*;
import utils.RestContext;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen", comments = "Generator version: 7.18.0")@RestContext(serviceName = "lcdp-monolith-service", prefix = "/api/v1")
public interface SearchProductMetadataApi extends ApiClient.Api {


  /**
   * Get product secondary types
   * 
   * @return List&lt;ProductSecondaryType&gt;
   */
  @RequestLine("GET /products/secondary-types")
  @Headers({
    "Accept: [Ljava.lang.String;@269222ae",
  })
  List<ProductSecondaryType> getProductSecondaryTypes();

  @RequestLine("GET /products/secondary-types")
  @Headers({
  "Authorization: {authorization}",
    "Accept: [Ljava.lang.String;@269222ae",
  })
  List<ProductSecondaryType> getProductSecondaryTypes( @Param("authorization") String authorization);


  /**
   * Get product secondary types
   * Similar to <code>getProductSecondaryTypes</code> but it also returns the http response headers .
   * 
   * @return A ApiResponse that wraps the response boyd and the http headers.
   */
  @RequestLine("GET /products/secondary-types")
  @Headers({
    "Accept: [Ljava.lang.String;@269222ae",
  })
  ApiResponse<List<ProductSecondaryType>> getProductSecondaryTypesWithHttpInfo();

  @RequestLine("GET /products/secondary-types")
  @Headers({
      "Authorization: {authorization}",
    "Accept: [Ljava.lang.String;@269222ae",
  })
  ApiResponse<List<ProductSecondaryType>> getProductSecondaryTypesWithHttpInfo( @Param("authorization") String authorization);



  /**
   * Get product types
   * 
   * @return List&lt;ProductType&gt;
   */
  @RequestLine("GET /products/types")
  @Headers({
    "Accept: [Ljava.lang.String;@13250132",
  })
  List<ProductType> getProductTypes();

  @RequestLine("GET /products/types")
  @Headers({
  "Authorization: {authorization}",
    "Accept: [Ljava.lang.String;@13250132",
  })
  List<ProductType> getProductTypes( @Param("authorization") String authorization);


  /**
   * Get product types
   * Similar to <code>getProductTypes</code> but it also returns the http response headers .
   * 
   * @return A ApiResponse that wraps the response boyd and the http headers.
   */
  @RequestLine("GET /products/types")
  @Headers({
    "Accept: [Ljava.lang.String;@13250132",
  })
  ApiResponse<List<ProductType>> getProductTypesWithHttpInfo();

  @RequestLine("GET /products/types")
  @Headers({
      "Authorization: {authorization}",
    "Accept: [Ljava.lang.String;@13250132",
  })
  ApiResponse<List<ProductType>> getProductTypesWithHttpInfo( @Param("authorization") String authorization);


}
