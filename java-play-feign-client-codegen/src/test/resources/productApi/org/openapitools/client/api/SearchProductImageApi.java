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
import org.springframework.web.bind.annotation.RequestHeader;
import utils.RestContext;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen")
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
  Image getProductImage(@Param("productId") Long productId, @Param("imageId") Long imageId);

  @RequestLine("GET /products/{productId}/images/{imageId}")
  @Headers({
    "Accept: application/json",
  })
  Image getProductImageWithAuth(@Param("productId") Long productId, @Param("imageId") Long imageId,  @RequestHeader("Authorization") String authorization);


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
  ApiResponse<Image> getProductImageWithHttpInfo(@Param("productId") Long productId, @Param("imageId") Long imageId);

  @RequestLine("GET /products/{productId}/images/{imageId}")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Image> getProductImageWithHttpInfoWithAuth(@Param("productId") Long productId, @Param("imageId") Long imageId,  @RequestHeader("Authorization") String authorization);


  /**
   * Return product&#39;s images
   * 
   * @param productId The id of the product concerned by the request (required)
   * @param imageId The id of the product image concerned by the request (required)
   * @return Image
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  Image getProductImageBaseURI(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("imageId") Long imageId);

  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  Image getProductImageBaseURIWithAuth(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("imageId") Long imageId, @RequestHeader("Authorization") String authorization);

  /**
   * Return product&#39;s images
   * 
   * @param productId The id of the product concerned by the request (required)
   * @param imageId The id of the product image concerned by the request (required)
   * @return Image
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Image> getProductImageBaseURIWithHttpInfo(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("imageId") Long imageId);

  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Image> getProductImageBaseURIWithHttpInfoWithAuth(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("imageId") Long imageId, @RequestHeader("Authorization") String authorization);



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
  List<Image> getProductImages(@Param("productId") Long productId);

  @RequestLine("GET /products/{productId}/images")
  @Headers({
    "Accept: application/json",
  })
  List<Image> getProductImagesWithAuth(@Param("productId") Long productId,  @RequestHeader("Authorization") String authorization);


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
  ApiResponse<List<Image>> getProductImagesWithHttpInfo(@Param("productId") Long productId);

  @RequestLine("GET /products/{productId}/images")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<List<Image>> getProductImagesWithHttpInfoWithAuth(@Param("productId") Long productId,  @RequestHeader("Authorization") String authorization);


  /**
   * Return product&#39;s images
   * 
   * @param productId The id of the product concerned by the request (required)
   * @return List&lt;Image&gt;
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  List<Image> getProductImagesBaseURI(@Param("baseUri") URI baseUri,@Param("productId") Long productId);

  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  List<Image> getProductImagesBaseURIWithAuth(@Param("baseUri") URI baseUri,@Param("productId") Long productId, @RequestHeader("Authorization") String authorization);

  /**
   * Return product&#39;s images
   * 
   * @param productId The id of the product concerned by the request (required)
   * @return List&lt;Image&gt;
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<List<Image>> getProductImagesBaseURIWithHttpInfo(@Param("baseUri") URI baseUri,@Param("productId") Long productId);

  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<List<Image>> getProductImagesBaseURIWithHttpInfoWithAuth(@Param("baseUri") URI baseUri,@Param("productId") Long productId, @RequestHeader("Authorization") String authorization);


}
