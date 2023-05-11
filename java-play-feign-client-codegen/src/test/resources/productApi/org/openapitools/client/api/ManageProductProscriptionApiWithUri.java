package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;

import org.openapitools.client.model.ProductProscription;
import org.openapitools.client.model.ProductProscriptionCreationParameters;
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
public interface ManageProductProscriptionApiWithUri extends ApiClient.Api {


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
  ProductProscription createProductProscription(URI baseUri, Long productId, ProductProscriptionCreationParameters productProscriptionCreationParameters);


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
  void deleteProductProscription(URI baseUri, Long productId, Long proscriptionId);

}
