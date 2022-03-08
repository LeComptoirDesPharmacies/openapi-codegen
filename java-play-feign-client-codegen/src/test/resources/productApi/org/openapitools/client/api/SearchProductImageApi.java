package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;

import org.openapitools.client.model.Image;
import org.openapitools.client.model.RestError;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import utils.RestContext;
import feign.*;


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
}
