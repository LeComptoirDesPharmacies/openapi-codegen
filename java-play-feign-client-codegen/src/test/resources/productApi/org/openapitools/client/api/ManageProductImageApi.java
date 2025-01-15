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
import org.springframework.web.bind.annotation.RequestHeader;
import utils.RestContext;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen")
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
  void createProductImage(@Param("productId") Long productId, @Param("images") List<File> images);

  @RequestLine("POST /products/{productId}/images")
  @Headers({
    "Content-Type: multipart/form-data",
    "Accept: application/json",
  })
  void createProductImageWithAuth(@Param("productId") Long productId, @Param("images") List<File> images,  @RequestHeader("Authorization") String authorization);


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
  ApiResponse<Void> createProductImageWithHttpInfo(@Param("productId") Long productId, @Param("images") List<File> images);

  @RequestLine("POST /products/{productId}/images")
  @Headers({
    "Content-Type: multipart/form-data",
    "Accept: application/json",
  })
  ApiResponse<Void> createProductImageWithHttpInfoWithAuth(@Param("productId") Long productId, @Param("images") List<File> images,  @RequestHeader("Authorization") String authorization);


  /**
   * Upload one or more images
   * 
   * @param productId The id of the product concerned by the request (required)
   * @param images File to upload related to image type (Max 10 Mo) (optional)
   */
  @RequestLine("POST")
  @Headers({
    "Content-Type: multipart/form-data",
    "Accept: application/json",
  })
  void createProductImageBaseURI(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("images") List<File> images);

  @RequestLine("POST")
  @Headers({
    "Content-Type: multipart/form-data",
    "Accept: application/json",
  })
  void createProductImageBaseURIWithAuth(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("images") List<File> images, @RequestHeader("Authorization") String authorization);

  /**
   * Upload one or more images
   * 
   * @param productId The id of the product concerned by the request (required)
   * @param images File to upload related to image type (Max 10 Mo) (optional)
   */
  @RequestLine("POST")
  @Headers({
    "Content-Type: multipart/form-data",
    "Accept: application/json",
  })
  ApiResponse<Void> createProductImageBaseURIWithHttpInfo(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("images") List<File> images);

  @RequestLine("POST")
  @Headers({
    "Content-Type: multipart/form-data",
    "Accept: application/json",
  })
  ApiResponse<Void> createProductImageBaseURIWithHttpInfoWithAuth(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("images") List<File> images, @RequestHeader("Authorization") String authorization);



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
  void deleteProductImage(@Param("productId") Long productId, @Param("imageId") Long imageId);

  @RequestLine("DELETE /products/{productId}/images/{imageId}")
  @Headers({
    "Accept: application/json",
  })
  void deleteProductImageWithAuth(@Param("productId") Long productId, @Param("imageId") Long imageId,  @RequestHeader("Authorization") String authorization);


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
  ApiResponse<Void> deleteProductImageWithHttpInfo(@Param("productId") Long productId, @Param("imageId") Long imageId);

  @RequestLine("DELETE /products/{productId}/images/{imageId}")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> deleteProductImageWithHttpInfoWithAuth(@Param("productId") Long productId, @Param("imageId") Long imageId,  @RequestHeader("Authorization") String authorization);


  /**
   * Remove product&#39;s image
   * 
   * @param productId The id of the product concerned by the request (required)
   * @param imageId The id of the product image concerned by the request (required)
   */
  @RequestLine("DELETE")
  @Headers({
    "Accept: application/json",
  })
  void deleteProductImageBaseURI(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("imageId") Long imageId);

  @RequestLine("DELETE")
  @Headers({
    "Accept: application/json",
  })
  void deleteProductImageBaseURIWithAuth(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("imageId") Long imageId, @RequestHeader("Authorization") String authorization);

  /**
   * Remove product&#39;s image
   * 
   * @param productId The id of the product concerned by the request (required)
   * @param imageId The id of the product image concerned by the request (required)
   */
  @RequestLine("DELETE")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> deleteProductImageBaseURIWithHttpInfo(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("imageId") Long imageId);

  @RequestLine("DELETE")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> deleteProductImageBaseURIWithHttpInfoWithAuth(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("imageId") Long imageId, @RequestHeader("Authorization") String authorization);


}
