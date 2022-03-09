package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;

import org.openapitools.client.model.Product;
import org.openapitools.client.model.ProductCreationOrUpdateParameters;
import org.openapitools.client.model.RestError;
import org.openapitools.client.model.UpdateVidalPackageParameters;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import utils.RestContext;
import feign.*;


@RestContext(serviceName = "lcdp-monolith-service", prefix = "/api/v1")
public interface ManageProductApi extends ApiClient.Api {


  /**
   * Create product from product form
   * Required parameters for creation of vidal synchronized product :  - vidalPackageId  Required parameters for creation of product from scratch :  - name  - barcodes  - dci  - laboratoryId  - unitWeight  - vatId  - unitPrice  - typeId 
   * @param productCreationOrUpdateParameters Product to add (required)
   * @return Product
   */
  @RequestLine("POST /products")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  Product createProduct(ProductCreationOrUpdateParameters productCreationOrUpdateParameters);

  /**
   * Synchronize product against vidal id
   * 
   * @param productId The id of the product concerned by the request (required)
   * @param updateVidalPackageParameters  (optional)
   */
  @RequestLine("PUT /products/{productId}/vidal-package")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  void setProductVidalPackage(@Param("productId") Long productId, UpdateVidalPackageParameters updateVidalPackageParameters);

  /**
   * Update product from product form
   * Administrator can update every fields (override allowed) Other users can only update the following fields if empty :   - unitWeight   - vat   - unitPrice   - type 
   * @param productId The id of the product concerned by the request (required)
   * @param productCreationOrUpdateParameters Modifications to apply (required)
   * @return Product
   */
  @RequestLine("PATCH /products/{productId}")
  @Headers({
    "Content-Type: application/merge-patch+json",
    "Accept: application/json",
  })
  Product updateProduct(@Param("productId") Long productId, ProductCreationOrUpdateParameters productCreationOrUpdateParameters);
}
