package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;
import org.openapitools.client.model.ApiResponse;

import org.openapitools.client.model.SaleOfferStatus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.net.URI;
import feign.*;
import utils.RestContext;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen", comments = "Generator version: 7.18.0")
@RestContext(serviceName = "LCDP REST API", prefix = "/v1")
public interface SearchSaleOfferApi extends ApiClient.Api {


  /**
   * Search sale offers by status
   * 
   * @param saleOfferStatus  (required)
   */
  @RequestLine("GET /sale-offers/{saleOfferStatus}")
  @Headers({
    "Accept: application/json",
  })
  void getSaleOffersByStatus(@Param("saleOfferStatus") @javax.annotation.Nonnull SaleOfferStatus saleOfferStatus});

  @RequestLine("GET /sale-offers/{saleOfferStatus}")
  @Headers({
  "Authorization: {authorization}",
    "Accept: application/json",
  })
  void getSaleOffersByStatus(@Param("saleOfferStatus") @javax.annotation.Nonnull SaleOfferStatus saleOfferStatus},  @Param("authorization") String authorization);


  /**
   * Search sale offers by status
   * Similar to <code>getSaleOffersByStatus</code> but it also returns the http response headers .
   * 
   * @param saleOfferStatus  (required)
   */
  @RequestLine("GET /sale-offers/{saleOfferStatus}")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> getSaleOffersByStatusWithHttpInfo(@Param("saleOfferStatus") @javax.annotation.Nonnull SaleOfferStatus saleOfferStatus});

  @RequestLine("GET /sale-offers/{saleOfferStatus}")
  @Headers({
      "Authorization: {authorization}",
    "Accept: application/json",
  })
  ApiResponse<Void> getSaleOffersByStatusWithHttpInfo(@Param("saleOfferStatus") @javax.annotation.Nonnull SaleOfferStatus saleOfferStatus},  @Param("authorization") String authorization);


}
