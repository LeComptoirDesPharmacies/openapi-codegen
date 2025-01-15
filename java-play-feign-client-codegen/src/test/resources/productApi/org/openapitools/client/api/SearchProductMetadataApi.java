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
import org.springframework.web.bind.annotation.RequestHeader;
import utils.RestContext;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen")
@RestContext(serviceName = "lcdp-monolith-service", prefix = "/api/v1")
public interface SearchProductMetadataApi extends ApiClient.Api {


  /**
   * Get product secondary types
   * 
   * @return List&lt;ProductSecondaryType&gt;
   */
  @RequestLine("GET /products/secondary-types")
  @Headers({
    "Accept: application/json",
  })
  List<ProductSecondaryType> getProductSecondaryTypes();

  @RequestLine("GET /products/secondary-types")
  @Headers({
    "Accept: application/json",
  })
  List<ProductSecondaryType> getProductSecondaryTypesWithAuth( @RequestHeader("Authorization") String authorization);


  /**
   * Get product secondary types
   * Similar to <code>getProductSecondaryTypes</code> but it also returns the http response headers .
   * 
   * @return A ApiResponse that wraps the response boyd and the http headers.
   */
  @RequestLine("GET /products/secondary-types")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<List<ProductSecondaryType>> getProductSecondaryTypesWithHttpInfo();

  @RequestLine("GET /products/secondary-types")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<List<ProductSecondaryType>> getProductSecondaryTypesWithHttpInfoWithAuth( @RequestHeader("Authorization") String authorization);


  /**
   * Get product secondary types
   * 
   * @return List&lt;ProductSecondaryType&gt;
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  List<ProductSecondaryType> getProductSecondaryTypesBaseURI(@Param("baseUri") URI baseUri);

  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  List<ProductSecondaryType> getProductSecondaryTypesBaseURIWithAuth(@Param("baseUri") URI baseUri, @RequestHeader("Authorization") String authorization);

  /**
   * Get product secondary types
   * 
   * @return List&lt;ProductSecondaryType&gt;
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<List<ProductSecondaryType>> getProductSecondaryTypesBaseURIWithHttpInfo(@Param("baseUri") URI baseUri);

  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<List<ProductSecondaryType>> getProductSecondaryTypesBaseURIWithHttpInfoWithAuth(@Param("baseUri") URI baseUri, @RequestHeader("Authorization") String authorization);



  /**
   * Get product types
   * 
   * @return List&lt;ProductType&gt;
   */
  @RequestLine("GET /products/types")
  @Headers({
    "Accept: application/json",
  })
  List<ProductType> getProductTypes();

  @RequestLine("GET /products/types")
  @Headers({
    "Accept: application/json",
  })
  List<ProductType> getProductTypesWithAuth( @RequestHeader("Authorization") String authorization);


  /**
   * Get product types
   * Similar to <code>getProductTypes</code> but it also returns the http response headers .
   * 
   * @return A ApiResponse that wraps the response boyd and the http headers.
   */
  @RequestLine("GET /products/types")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<List<ProductType>> getProductTypesWithHttpInfo();

  @RequestLine("GET /products/types")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<List<ProductType>> getProductTypesWithHttpInfoWithAuth( @RequestHeader("Authorization") String authorization);


  /**
   * Get product types
   * 
   * @return List&lt;ProductType&gt;
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  List<ProductType> getProductTypesBaseURI(@Param("baseUri") URI baseUri);

  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  List<ProductType> getProductTypesBaseURIWithAuth(@Param("baseUri") URI baseUri, @RequestHeader("Authorization") String authorization);

  /**
   * Get product types
   * 
   * @return List&lt;ProductType&gt;
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<List<ProductType>> getProductTypesBaseURIWithHttpInfo(@Param("baseUri") URI baseUri);

  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<List<ProductType>> getProductTypesBaseURIWithHttpInfoWithAuth(@Param("baseUri") URI baseUri, @RequestHeader("Authorization") String authorization);


}
