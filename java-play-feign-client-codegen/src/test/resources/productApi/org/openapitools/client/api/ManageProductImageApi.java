package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;
import org.openapitools.client.model.ApiResponse;

import java.io.File;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.net.URI;
import feign.*;
import utils.RestContext;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen", comments = "Generator version: 7.18.0")
@RestContext(serviceName = "lcdp-monolith-service", prefix = "/api/v1")
public interface ManageProductImageApi extends ApiClient.Api {


  /**
   * Upload one or more images
   * 
   * @param productId The id of the product concerned by the request (required)
   * @param images File to upload related to image type (Max 10 Mo) (optional)
   */
  @RequestLine("POST /products/{productId}/images")
  @Headers({
    "Content-Type: multipart/form-data",
    "Accept: application/json",
  })
  void createProductImage(@Param("productId") @javax.annotation.Nonnull Long productId}, @Param("images") @javax.annotation.Nullable List<File> images});

  @RequestLine("POST /products/{productId}/images")
  @Headers({
  "Authorization: {authorization}",
    "Content-Type: multipart/form-data",
    "Accept: application/json",
  })
  void createProductImage(@Param("productId") @javax.annotation.Nonnull Long productId}, @Param("images") @javax.annotation.Nullable List<File> images},  @Param("authorization") String authorization);


  /**
   * Upload one or more images
   * Similar to <code>createProductImage</code> but it also returns the http response headers .
   * 
   * @param productId The id of the product concerned by the request (required)
   * @param images File to upload related to image type (Max 10 Mo) (optional)
   */
  @RequestLine("POST /products/{productId}/images")
  @Headers({
    "Content-Type: multipart/form-data",
    "Accept: application/json",
  })
  ApiResponse<Void> createProductImageWithHttpInfo(@Param("productId") @javax.annotation.Nonnull Long productId}, @Param("images") @javax.annotation.Nullable List<File> images});

  @RequestLine("POST /products/{productId}/images")
  @Headers({
      "Authorization: {authorization}",
    "Content-Type: multipart/form-data",
    "Accept: application/json",
  })
  ApiResponse<Void> createProductImageWithHttpInfo(@Param("productId") @javax.annotation.Nonnull Long productId}, @Param("images") @javax.annotation.Nullable List<File> images},  @Param("authorization") String authorization);



  /**
   * Remove product&#39;s image
   * 
   * @param productId The id of the product concerned by the request (required)
   * @param imageId The id of the product image concerned by the request (required)
   */
  @RequestLine("DELETE /products/{productId}/images/{imageId}")
  @Headers({
    "Accept: application/json",
  })
  void deleteProductImage(@Param("productId") @javax.annotation.Nonnull Long productId}, @Param("imageId") @javax.annotation.Nonnull Long imageId});

  @RequestLine("DELETE /products/{productId}/images/{imageId}")
  @Headers({
  "Authorization: {authorization}",
    "Accept: application/json",
  })
  void deleteProductImage(@Param("productId") @javax.annotation.Nonnull Long productId}, @Param("imageId") @javax.annotation.Nonnull Long imageId},  @Param("authorization") String authorization);


  /**
   * Remove product&#39;s image
   * Similar to <code>deleteProductImage</code> but it also returns the http response headers .
   * 
   * @param productId The id of the product concerned by the request (required)
   * @param imageId The id of the product image concerned by the request (required)
   */
  @RequestLine("DELETE /products/{productId}/images/{imageId}")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> deleteProductImageWithHttpInfo(@Param("productId") @javax.annotation.Nonnull Long productId}, @Param("imageId") @javax.annotation.Nonnull Long imageId});

  @RequestLine("DELETE /products/{productId}/images/{imageId}")
  @Headers({
      "Authorization: {authorization}",
    "Accept: application/json",
  })
  ApiResponse<Void> deleteProductImageWithHttpInfo(@Param("productId") @javax.annotation.Nonnull Long productId}, @Param("imageId") @javax.annotation.Nonnull Long imageId},  @Param("authorization") String authorization);


}
