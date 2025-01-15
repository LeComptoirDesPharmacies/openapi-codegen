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
import org.springframework.web.bind.annotation.RequestHeader;
import utils.RestContext;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen")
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
  void getSaleOffersByStatus(@Param("saleOfferStatus") SaleOfferStatus saleOfferStatus);

  @RequestLine("GET /sale-offers/{saleOfferStatus}")
  @Headers({
    "Accept: application/json",
  })
  void getSaleOffersByStatusWithAuth(@Param("saleOfferStatus") SaleOfferStatus saleOfferStatus,  @RequestHeader("Authorization") String authorization);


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
  ApiResponse<Void> getSaleOffersByStatusWithHttpInfo(@Param("saleOfferStatus") SaleOfferStatus saleOfferStatus);

  @RequestLine("GET /sale-offers/{saleOfferStatus}")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> getSaleOffersByStatusWithHttpInfoWithAuth(@Param("saleOfferStatus") SaleOfferStatus saleOfferStatus,  @RequestHeader("Authorization") String authorization);


  /**
   * Search sale offers by status
   * 
   * @param saleOfferStatus  (required)
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  void getSaleOffersByStatusBaseURI(@Param("baseUri") URI baseUri,@Param("saleOfferStatus") SaleOfferStatus saleOfferStatus);

  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  void getSaleOffersByStatusBaseURIWithAuth(@Param("baseUri") URI baseUri,@Param("saleOfferStatus") SaleOfferStatus saleOfferStatus, @RequestHeader("Authorization") String authorization);

  /**
   * Search sale offers by status
   * 
   * @param saleOfferStatus  (required)
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> getSaleOffersByStatusBaseURIWithHttpInfo(@Param("baseUri") URI baseUri,@Param("saleOfferStatus") SaleOfferStatus saleOfferStatus);

  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> getSaleOffersByStatusBaseURIWithHttpInfoWithAuth(@Param("baseUri") URI baseUri,@Param("saleOfferStatus") SaleOfferStatus saleOfferStatus, @RequestHeader("Authorization") String authorization);


}
