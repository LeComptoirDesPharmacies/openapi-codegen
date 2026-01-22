package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;
import org.openapitools.client.model.ApiResponse;

import org.openapitools.client.model.Image;
import org.openapitools.client.model.RestError;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.net.URI;
import feign.*;
import utils.RestContext;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen", comments = "Generator version: 7.18.0")
@RestContext(serviceName = "lcdp-monolith-service", prefix = "/api/v1")
public interface SearchProductImageApi extends ApiClient.Api {


  /**
   * Return product&#39;s images
   * 
   * @param productId The id of the product concerned by the request (required)
   * @param imageId The id of the product image concerned by the request (required)
   * @return Image
   */
  @RequestLine("GET /products/{productId}/images/{imageId}")
  @Headers({
    "Accept: application/json",
  })
  Image getProductImage(@Param("productId") @javax.annotation.Nonnull Long productId}, @Param("imageId") @javax.annotation.Nonnull Long imageId});

  @RequestLine("GET /products/{productId}/images/{imageId}")
  @Headers({
  "Authorization: {authorization}",
    "Accept: application/json",
  })
  Image getProductImage(@Param("productId") @javax.annotation.Nonnull Long productId}, @Param("imageId") @javax.annotation.Nonnull Long imageId},  @Param("authorization") String authorization);


  /**
   * Return product&#39;s images
   * Similar to <code>getProductImage</code> but it also returns the http response headers .
   * 
   * @param productId The id of the product concerned by the request (required)
   * @param imageId The id of the product image concerned by the request (required)
   * @return A ApiResponse that wraps the response boyd and the http headers.
   */
  @RequestLine("GET /products/{productId}/images/{imageId}")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Image> getProductImageWithHttpInfo(@Param("productId") @javax.annotation.Nonnull Long productId}, @Param("imageId") @javax.annotation.Nonnull Long imageId});

  @RequestLine("GET /products/{productId}/images/{imageId}")
  @Headers({
      "Authorization: {authorization}",
    "Accept: application/json",
  })
  ApiResponse<Image> getProductImageWithHttpInfo(@Param("productId") @javax.annotation.Nonnull Long productId}, @Param("imageId") @javax.annotation.Nonnull Long imageId},  @Param("authorization") String authorization);



  /**
   * Return product&#39;s images
   * 
   * @param productId The id of the product concerned by the request (required)
   * @return List&lt;Image&gt;
   */
  @RequestLine("GET /products/{productId}/images")
  @Headers({
    "Accept: application/json",
  })
  List<Image> getProductImages(@Param("productId") @javax.annotation.Nonnull Long productId});

  @RequestLine("GET /products/{productId}/images")
  @Headers({
  "Authorization: {authorization}",
    "Accept: application/json",
  })
  List<Image> getProductImages(@Param("productId") @javax.annotation.Nonnull Long productId},  @Param("authorization") String authorization);


  /**
   * Return product&#39;s images
   * Similar to <code>getProductImages</code> but it also returns the http response headers .
   * 
   * @param productId The id of the product concerned by the request (required)
   * @return A ApiResponse that wraps the response boyd and the http headers.
   */
  @RequestLine("GET /products/{productId}/images")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<List<Image>> getProductImagesWithHttpInfo(@Param("productId") @javax.annotation.Nonnull Long productId});

  @RequestLine("GET /products/{productId}/images")
  @Headers({
      "Authorization: {authorization}",
    "Accept: application/json",
  })
  ApiResponse<List<Image>> getProductImagesWithHttpInfo(@Param("productId") @javax.annotation.Nonnull Long productId},  @Param("authorization") String authorization);


}
