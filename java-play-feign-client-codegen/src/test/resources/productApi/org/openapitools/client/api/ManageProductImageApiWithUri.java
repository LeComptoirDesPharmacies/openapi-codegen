package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;

import java.io.File;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.net.URI;
import utils.RestContext;
import feign.*;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen")
@RestContext(serviceName = "lcdp-monolith-service", prefix = "/api/v1")
public interface ManageProductImageApiWithUri extends ApiClient.Api {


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
  void createProductImage(URI baseUri, Long productId, List<File> images);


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
  void deleteProductImage(URI baseUri, Long productId, Long imageId);

}
