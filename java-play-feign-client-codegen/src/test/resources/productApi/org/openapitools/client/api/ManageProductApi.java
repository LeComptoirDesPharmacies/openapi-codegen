package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;
import org.openapitools.client.model.ApiResponse;

import org.openapitools.client.model.Product;
import org.openapitools.client.model.ProductCreationOrUpdateParameters;
import org.openapitools.client.model.RestError;
import org.openapitools.client.model.UpdateVidalPackageParameters;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.net.URI;
import feign.*;
import utils.RestContext;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen", comments = "Generator version: 7.18.0")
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
  Product createProduct(@javax.annotation.Nonnull ProductCreationOrUpdateParameters productCreationOrUpdateParameters});

  @RequestLine("POST /products")
  @Headers({
  "Authorization: {authorization}",
    "Content-Type: application/json",
    "Accept: application/json",
  })
  Product createProduct(@javax.annotation.Nonnull ProductCreationOrUpdateParameters productCreationOrUpdateParameters},  @Param("authorization") String authorization);


  /**
   * Create product from product form
   * Similar to <code>createProduct</code> but it also returns the http response headers .
   * Required parameters for creation of vidal synchronized product :  - vidalPackageId  Required parameters for creation of product from scratch :  - name  - barcodes  - dci  - laboratoryId  - unitWeight  - vatId  - unitPrice  - typeId 
   * @param productCreationOrUpdateParameters Product to add (required)
   * @return A ApiResponse that wraps the response boyd and the http headers.
   */
  @RequestLine("POST /products")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  ApiResponse<Product> createProductWithHttpInfo(@javax.annotation.Nonnull ProductCreationOrUpdateParameters productCreationOrUpdateParameters});

  @RequestLine("POST /products")
  @Headers({
      "Authorization: {authorization}",
    "Content-Type: application/json",
    "Accept: application/json",
  })
  ApiResponse<Product> createProductWithHttpInfo(@javax.annotation.Nonnull ProductCreationOrUpdateParameters productCreationOrUpdateParameters},  @Param("authorization") String authorization);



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
  void setProductVidalPackage(@Param("productId") @javax.annotation.Nonnull Long productId}, @javax.annotation.Nullable UpdateVidalPackageParameters updateVidalPackageParameters});

  @RequestLine("PUT /products/{productId}/vidal-package")
  @Headers({
  "Authorization: {authorization}",
    "Content-Type: application/json",
    "Accept: application/json",
  })
  void setProductVidalPackage(@Param("productId") @javax.annotation.Nonnull Long productId}, @javax.annotation.Nullable UpdateVidalPackageParameters updateVidalPackageParameters},  @Param("authorization") String authorization);


  /**
   * Synchronize product against vidal id
   * Similar to <code>setProductVidalPackage</code> but it also returns the http response headers .
   * 
   * @param productId The id of the product concerned by the request (required)
   * @param updateVidalPackageParameters  (optional)
   */
  @RequestLine("PUT /products/{productId}/vidal-package")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  ApiResponse<Void> setProductVidalPackageWithHttpInfo(@Param("productId") @javax.annotation.Nonnull Long productId}, @javax.annotation.Nullable UpdateVidalPackageParameters updateVidalPackageParameters});

  @RequestLine("PUT /products/{productId}/vidal-package")
  @Headers({
      "Authorization: {authorization}",
    "Content-Type: application/json",
    "Accept: application/json",
  })
  ApiResponse<Void> setProductVidalPackageWithHttpInfo(@Param("productId") @javax.annotation.Nonnull Long productId}, @javax.annotation.Nullable UpdateVidalPackageParameters updateVidalPackageParameters},  @Param("authorization") String authorization);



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
  Product updateProduct(@Param("productId") @javax.annotation.Nonnull Long productId}, @javax.annotation.Nonnull ProductCreationOrUpdateParameters productCreationOrUpdateParameters});

  @RequestLine("PATCH /products/{productId}")
  @Headers({
  "Authorization: {authorization}",
    "Content-Type: application/merge-patch+json",
    "Accept: application/json",
  })
  Product updateProduct(@Param("productId") @javax.annotation.Nonnull Long productId}, @javax.annotation.Nonnull ProductCreationOrUpdateParameters productCreationOrUpdateParameters},  @Param("authorization") String authorization);


  /**
   * Update product from product form
   * Similar to <code>updateProduct</code> but it also returns the http response headers .
   * Administrator can update every fields (override allowed) Other users can only update the following fields if empty :   - unitWeight   - vat   - unitPrice   - type 
   * @param productId The id of the product concerned by the request (required)
   * @param productCreationOrUpdateParameters Modifications to apply (required)
   * @return A ApiResponse that wraps the response boyd and the http headers.
   */
  @RequestLine("PATCH /products/{productId}")
  @Headers({
    "Content-Type: application/merge-patch+json",
    "Accept: application/json",
  })
  ApiResponse<Product> updateProductWithHttpInfo(@Param("productId") @javax.annotation.Nonnull Long productId}, @javax.annotation.Nonnull ProductCreationOrUpdateParameters productCreationOrUpdateParameters});

  @RequestLine("PATCH /products/{productId}")
  @Headers({
      "Authorization: {authorization}",
    "Content-Type: application/merge-patch+json",
    "Accept: application/json",
  })
  ApiResponse<Product> updateProductWithHttpInfo(@Param("productId") @javax.annotation.Nonnull Long productId}, @javax.annotation.Nonnull ProductCreationOrUpdateParameters productCreationOrUpdateParameters},  @Param("authorization") String authorization);


}
