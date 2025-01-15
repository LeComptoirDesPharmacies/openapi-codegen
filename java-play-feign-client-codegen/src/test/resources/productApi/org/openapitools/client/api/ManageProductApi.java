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
import org.springframework.web.bind.annotation.RequestHeader;
import utils.RestContext;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen")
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

  @RequestLine("POST /products")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  Product createProductWithAuth(ProductCreationOrUpdateParameters productCreationOrUpdateParameters,  @RequestHeader("Authorization") String authorization);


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
  ApiResponse<Product> createProductWithHttpInfo(ProductCreationOrUpdateParameters productCreationOrUpdateParameters);

  @RequestLine("POST /products")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  ApiResponse<Product> createProductWithHttpInfoWithAuth(ProductCreationOrUpdateParameters productCreationOrUpdateParameters,  @RequestHeader("Authorization") String authorization);


  /**
   * Create product from product form
   * Required parameters for creation of vidal synchronized product :  - vidalPackageId  Required parameters for creation of product from scratch :  - name  - barcodes  - dci  - laboratoryId  - unitWeight  - vatId  - unitPrice  - typeId 
   * @param productCreationOrUpdateParameters Product to add (required)
   * @return Product
   */
  @RequestLine("POST")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  Product createProductBaseURI(@Param("baseUri") URI baseUri,@Param("productCreationOrUpdateParameters") ProductCreationOrUpdateParameters productCreationOrUpdateParameters);

  @RequestLine("POST")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  Product createProductBaseURIWithAuth(@Param("baseUri") URI baseUri,@Param("productCreationOrUpdateParameters") ProductCreationOrUpdateParameters productCreationOrUpdateParameters, @RequestHeader("Authorization") String authorization);

  /**
   * Create product from product form
   * Required parameters for creation of vidal synchronized product :  - vidalPackageId  Required parameters for creation of product from scratch :  - name  - barcodes  - dci  - laboratoryId  - unitWeight  - vatId  - unitPrice  - typeId 
   * @param productCreationOrUpdateParameters Product to add (required)
   * @return Product
   */
  @RequestLine("POST")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  ApiResponse<Product> createProductBaseURIWithHttpInfo(@Param("baseUri") URI baseUri,@Param("productCreationOrUpdateParameters") ProductCreationOrUpdateParameters productCreationOrUpdateParameters);

  @RequestLine("POST")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  ApiResponse<Product> createProductBaseURIWithHttpInfoWithAuth(@Param("baseUri") URI baseUri,@Param("productCreationOrUpdateParameters") ProductCreationOrUpdateParameters productCreationOrUpdateParameters, @RequestHeader("Authorization") String authorization);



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

  @RequestLine("PUT /products/{productId}/vidal-package")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  void setProductVidalPackageWithAuth(@Param("productId") Long productId, UpdateVidalPackageParameters updateVidalPackageParameters,  @RequestHeader("Authorization") String authorization);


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
  ApiResponse<Void> setProductVidalPackageWithHttpInfo(@Param("productId") Long productId, UpdateVidalPackageParameters updateVidalPackageParameters);

  @RequestLine("PUT /products/{productId}/vidal-package")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  ApiResponse<Void> setProductVidalPackageWithHttpInfoWithAuth(@Param("productId") Long productId, UpdateVidalPackageParameters updateVidalPackageParameters,  @RequestHeader("Authorization") String authorization);


  /**
   * Synchronize product against vidal id
   * 
   * @param productId The id of the product concerned by the request (required)
   * @param updateVidalPackageParameters  (optional)
   */
  @RequestLine("PUT")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  void setProductVidalPackageBaseURI(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("updateVidalPackageParameters") UpdateVidalPackageParameters updateVidalPackageParameters);

  @RequestLine("PUT")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  void setProductVidalPackageBaseURIWithAuth(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("updateVidalPackageParameters") UpdateVidalPackageParameters updateVidalPackageParameters, @RequestHeader("Authorization") String authorization);

  /**
   * Synchronize product against vidal id
   * 
   * @param productId The id of the product concerned by the request (required)
   * @param updateVidalPackageParameters  (optional)
   */
  @RequestLine("PUT")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  ApiResponse<Void> setProductVidalPackageBaseURIWithHttpInfo(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("updateVidalPackageParameters") UpdateVidalPackageParameters updateVidalPackageParameters);

  @RequestLine("PUT")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  ApiResponse<Void> setProductVidalPackageBaseURIWithHttpInfoWithAuth(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("updateVidalPackageParameters") UpdateVidalPackageParameters updateVidalPackageParameters, @RequestHeader("Authorization") String authorization);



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

  @RequestLine("PATCH /products/{productId}")
  @Headers({
    "Content-Type: application/merge-patch+json",
    "Accept: application/json",
  })
  Product updateProductWithAuth(@Param("productId") Long productId, ProductCreationOrUpdateParameters productCreationOrUpdateParameters,  @RequestHeader("Authorization") String authorization);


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
  ApiResponse<Product> updateProductWithHttpInfo(@Param("productId") Long productId, ProductCreationOrUpdateParameters productCreationOrUpdateParameters);

  @RequestLine("PATCH /products/{productId}")
  @Headers({
    "Content-Type: application/merge-patch+json",
    "Accept: application/json",
  })
  ApiResponse<Product> updateProductWithHttpInfoWithAuth(@Param("productId") Long productId, ProductCreationOrUpdateParameters productCreationOrUpdateParameters,  @RequestHeader("Authorization") String authorization);


  /**
   * Update product from product form
   * Administrator can update every fields (override allowed) Other users can only update the following fields if empty :   - unitWeight   - vat   - unitPrice   - type 
   * @param productId The id of the product concerned by the request (required)
   * @param productCreationOrUpdateParameters Modifications to apply (required)
   * @return Product
   */
  @RequestLine("PATCH")
  @Headers({
    "Content-Type: application/merge-patch+json",
    "Accept: application/json",
  })
  Product updateProductBaseURI(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("productCreationOrUpdateParameters") ProductCreationOrUpdateParameters productCreationOrUpdateParameters);

  @RequestLine("PATCH")
  @Headers({
    "Content-Type: application/merge-patch+json",
    "Accept: application/json",
  })
  Product updateProductBaseURIWithAuth(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("productCreationOrUpdateParameters") ProductCreationOrUpdateParameters productCreationOrUpdateParameters, @RequestHeader("Authorization") String authorization);

  /**
   * Update product from product form
   * Administrator can update every fields (override allowed) Other users can only update the following fields if empty :   - unitWeight   - vat   - unitPrice   - type 
   * @param productId The id of the product concerned by the request (required)
   * @param productCreationOrUpdateParameters Modifications to apply (required)
   * @return Product
   */
  @RequestLine("PATCH")
  @Headers({
    "Content-Type: application/merge-patch+json",
    "Accept: application/json",
  })
  ApiResponse<Product> updateProductBaseURIWithHttpInfo(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("productCreationOrUpdateParameters") ProductCreationOrUpdateParameters productCreationOrUpdateParameters);

  @RequestLine("PATCH")
  @Headers({
    "Content-Type: application/merge-patch+json",
    "Accept: application/json",
  })
  ApiResponse<Product> updateProductBaseURIWithHttpInfoWithAuth(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("productCreationOrUpdateParameters") ProductCreationOrUpdateParameters productCreationOrUpdateParameters, @RequestHeader("Authorization") String authorization);


}
