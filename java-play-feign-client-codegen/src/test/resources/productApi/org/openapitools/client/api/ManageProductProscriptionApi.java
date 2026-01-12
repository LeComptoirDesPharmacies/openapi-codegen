package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;
import org.openapitools.client.model.ApiResponse;

import org.openapitools.client.model.ProductProscription;
import org.openapitools.client.model.ProductProscriptionCreationParameters;
import org.openapitools.client.model.RestError;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.net.URI;
import feign.*;
import utils.RestContext;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen", comments = "Generator version: 7.18.0")@RestContext(serviceName = "lcdp-monolith-service", prefix = "/api/v1")
public interface ManageProductProscriptionApi extends ApiClient.Api {


  /**
   * Create a product proscription
   * **! WARNING !** this method can change the status of one or more sales-offers 
   * @param productId The id of the product concerned by the request (required)
   * @param productProscriptionCreationParameters  (optional)
   * @return ProductProscription
   */
  @RequestLine("POST /products/{productId}/proscriptions")
  @Headers({
    "Content-Type: application/json",
    "Accept: [Ljava.lang.String;@7f8a9454",
  })
  ProductProscription createProductProscription(@Param("productId") Long productId, ProductProscriptionCreationParameters productProscriptionCreationParameters);

  @RequestLine("POST /products/{productId}/proscriptions")
  @Headers({
  "Authorization: {authorization}",
    "Content-Type: application/json",
    "Accept: [Ljava.lang.String;@7f8a9454",
  })
  ProductProscription createProductProscription(@Param("productId") Long productId, ProductProscriptionCreationParameters productProscriptionCreationParameters,  @Param("authorization") String authorization);


  /**
   * Create a product proscription
   * Similar to <code>createProductProscription</code> but it also returns the http response headers .
   * **! WARNING !** this method can change the status of one or more sales-offers 
   * @param productId The id of the product concerned by the request (required)
   * @param productProscriptionCreationParameters  (optional)
   * @return A ApiResponse that wraps the response boyd and the http headers.
   */
  @RequestLine("POST /products/{productId}/proscriptions")
  @Headers({
    "Content-Type: application/json",
    "Accept: [Ljava.lang.String;@7f8a9454",
  })
  ApiResponse<ProductProscription> createProductProscriptionWithHttpInfo(@Param("productId") Long productId, ProductProscriptionCreationParameters productProscriptionCreationParameters);

  @RequestLine("POST /products/{productId}/proscriptions")
  @Headers({
      "Authorization: {authorization}",
    "Content-Type: application/json",
    "Accept: [Ljava.lang.String;@7f8a9454",
  })
  ApiResponse<ProductProscription> createProductProscriptionWithHttpInfo(@Param("productId") Long productId, ProductProscriptionCreationParameters productProscriptionCreationParameters,  @Param("authorization") String authorization);



  /**
   * Delete this product proscription
   * 
   * @param productId The id of the product concerned by the request (required)
   * @param proscriptionId The id of the product proscription (required)
   */
  @RequestLine("DELETE /products/{productId}/proscriptions/{proscriptionId}")
  @Headers({
    "Accept: [Ljava.lang.String;@6f85ee02",
  })
  void deleteProductProscription(@Param("productId") Long productId, @Param("proscriptionId") Long proscriptionId);

  @RequestLine("DELETE /products/{productId}/proscriptions/{proscriptionId}")
  @Headers({
  "Authorization: {authorization}",
    "Accept: [Ljava.lang.String;@6f85ee02",
  })
  void deleteProductProscription(@Param("productId") Long productId, @Param("proscriptionId") Long proscriptionId,  @Param("authorization") String authorization);


  /**
   * Delete this product proscription
   * Similar to <code>deleteProductProscription</code> but it also returns the http response headers .
   * 
   * @param productId The id of the product concerned by the request (required)
   * @param proscriptionId The id of the product proscription (required)
   */
  @RequestLine("DELETE /products/{productId}/proscriptions/{proscriptionId}")
  @Headers({
    "Accept: [Ljava.lang.String;@6f85ee02",
  })
  ApiResponse<Void> deleteProductProscriptionWithHttpInfo(@Param("productId") Long productId, @Param("proscriptionId") Long proscriptionId);

  @RequestLine("DELETE /products/{productId}/proscriptions/{proscriptionId}")
  @Headers({
      "Authorization: {authorization}",
    "Accept: [Ljava.lang.String;@6f85ee02",
  })
  ApiResponse<Void> deleteProductProscriptionWithHttpInfo(@Param("productId") Long productId, @Param("proscriptionId") Long proscriptionId,  @Param("authorization") String authorization);


}
