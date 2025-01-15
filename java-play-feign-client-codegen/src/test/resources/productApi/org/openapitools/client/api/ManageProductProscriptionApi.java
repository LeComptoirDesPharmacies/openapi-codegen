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
import org.springframework.web.bind.annotation.RequestHeader;
import utils.RestContext;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen")
@RestContext(serviceName = "lcdp-monolith-service", prefix = "/api/v1")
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
    "Accept: application/json",
  })
  ProductProscription createProductProscription(@Param("productId") Long productId, ProductProscriptionCreationParameters productProscriptionCreationParameters);

  @RequestLine("POST /products/{productId}/proscriptions")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  ProductProscription createProductProscriptionWithAuth(@Param("productId") Long productId, ProductProscriptionCreationParameters productProscriptionCreationParameters,  @RequestHeader("Authorization") String authorization);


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
    "Accept: application/json",
  })
  ApiResponse<ProductProscription> createProductProscriptionWithHttpInfo(@Param("productId") Long productId, ProductProscriptionCreationParameters productProscriptionCreationParameters);

  @RequestLine("POST /products/{productId}/proscriptions")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  ApiResponse<ProductProscription> createProductProscriptionWithHttpInfoWithAuth(@Param("productId") Long productId, ProductProscriptionCreationParameters productProscriptionCreationParameters,  @RequestHeader("Authorization") String authorization);


  /**
   * Create a product proscription
   * **! WARNING !** this method can change the status of one or more sales-offers 
   * @param productId The id of the product concerned by the request (required)
   * @param productProscriptionCreationParameters  (optional)
   * @return ProductProscription
   */
  @RequestLine("POST")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  ProductProscription createProductProscriptionBaseURI(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("productProscriptionCreationParameters") ProductProscriptionCreationParameters productProscriptionCreationParameters);

  @RequestLine("POST")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  ProductProscription createProductProscriptionBaseURIWithAuth(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("productProscriptionCreationParameters") ProductProscriptionCreationParameters productProscriptionCreationParameters, @RequestHeader("Authorization") String authorization);

  /**
   * Create a product proscription
   * **! WARNING !** this method can change the status of one or more sales-offers 
   * @param productId The id of the product concerned by the request (required)
   * @param productProscriptionCreationParameters  (optional)
   * @return ProductProscription
   */
  @RequestLine("POST")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  ApiResponse<ProductProscription> createProductProscriptionBaseURIWithHttpInfo(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("productProscriptionCreationParameters") ProductProscriptionCreationParameters productProscriptionCreationParameters);

  @RequestLine("POST")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  ApiResponse<ProductProscription> createProductProscriptionBaseURIWithHttpInfoWithAuth(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("productProscriptionCreationParameters") ProductProscriptionCreationParameters productProscriptionCreationParameters, @RequestHeader("Authorization") String authorization);



  /**
   * Delete this product proscription
   * 
   * @param productId The id of the product concerned by the request (required)
   * @param proscriptionId The id of the product proscription (required)
   */
  @RequestLine("DELETE /products/{productId}/proscriptions/{proscriptionId}")
  @Headers({
    "Accept: application/json",
  })
  void deleteProductProscription(@Param("productId") Long productId, @Param("proscriptionId") Long proscriptionId);

  @RequestLine("DELETE /products/{productId}/proscriptions/{proscriptionId}")
  @Headers({
    "Accept: application/json",
  })
  void deleteProductProscriptionWithAuth(@Param("productId") Long productId, @Param("proscriptionId") Long proscriptionId,  @RequestHeader("Authorization") String authorization);


  /**
   * Delete this product proscription
   * Similar to <code>deleteProductProscription</code> but it also returns the http response headers .
   * 
   * @param productId The id of the product concerned by the request (required)
   * @param proscriptionId The id of the product proscription (required)
   */
  @RequestLine("DELETE /products/{productId}/proscriptions/{proscriptionId}")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> deleteProductProscriptionWithHttpInfo(@Param("productId") Long productId, @Param("proscriptionId") Long proscriptionId);

  @RequestLine("DELETE /products/{productId}/proscriptions/{proscriptionId}")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> deleteProductProscriptionWithHttpInfoWithAuth(@Param("productId") Long productId, @Param("proscriptionId") Long proscriptionId,  @RequestHeader("Authorization") String authorization);


  /**
   * Delete this product proscription
   * 
   * @param productId The id of the product concerned by the request (required)
   * @param proscriptionId The id of the product proscription (required)
   */
  @RequestLine("DELETE")
  @Headers({
    "Accept: application/json",
  })
  void deleteProductProscriptionBaseURI(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("proscriptionId") Long proscriptionId);

  @RequestLine("DELETE")
  @Headers({
    "Accept: application/json",
  })
  void deleteProductProscriptionBaseURIWithAuth(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("proscriptionId") Long proscriptionId, @RequestHeader("Authorization") String authorization);

  /**
   * Delete this product proscription
   * 
   * @param productId The id of the product concerned by the request (required)
   * @param proscriptionId The id of the product proscription (required)
   */
  @RequestLine("DELETE")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> deleteProductProscriptionBaseURIWithHttpInfo(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("proscriptionId") Long proscriptionId);

  @RequestLine("DELETE")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> deleteProductProscriptionBaseURIWithHttpInfoWithAuth(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("proscriptionId") Long proscriptionId, @RequestHeader("Authorization") String authorization);


}
