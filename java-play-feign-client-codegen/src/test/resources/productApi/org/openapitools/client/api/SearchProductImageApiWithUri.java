package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;

import org.openapitools.client.model.Image;
import org.openapitools.client.model.RestError;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.net.URI;
import utils.RestContext;
import feign.*;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen")
@RestContext(serviceName = "lcdp-monolith-service", prefix = "/api/v1")
public interface SearchProductImageApiWithUri extends ApiClient.Api {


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
  Image getProductImage(URI baseUri, Long productId, Long imageId);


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
  List<Image> getProductImages(URI baseUri, Long productId);

}
