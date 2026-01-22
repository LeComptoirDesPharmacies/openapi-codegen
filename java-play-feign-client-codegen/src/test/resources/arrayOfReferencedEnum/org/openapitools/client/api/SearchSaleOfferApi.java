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
   * Search sale offers
   * 
   * @param stEq Filter on status to include in the search (can be given multiple time which result in a OR condition) (optional)
   * @return String
   */
  @RequestLine("GET /sale-offers?st[eq]={stEq}")
  @Headers({
    "Accept: application/json",
  })
  String getSaleOffers(@Param("stEq") @javax.annotation.Nullable List<SaleOfferStatus> stEq});

  @RequestLine("GET /sale-offers?st[eq]={stEq}")
  @Headers({
  "Authorization: {authorization}",
    "Accept: application/json",
  })
  String getSaleOffers(@Param("stEq") @javax.annotation.Nullable List<SaleOfferStatus> stEq},  @Param("authorization") String authorization);


  /**
   * Search sale offers
   * Similar to <code>getSaleOffers</code> but it also returns the http response headers .
   * 
   * @param stEq Filter on status to include in the search (can be given multiple time which result in a OR condition) (optional)
   * @return A ApiResponse that wraps the response boyd and the http headers.
   */
  @RequestLine("GET /sale-offers?st[eq]={stEq}")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<String> getSaleOffersWithHttpInfo(@Param("stEq") @javax.annotation.Nullable List<SaleOfferStatus> stEq});

  @RequestLine("GET /sale-offers?st[eq]={stEq}")
  @Headers({
      "Authorization: {authorization}",
    "Accept: application/json",
  })
  ApiResponse<String> getSaleOffersWithHttpInfo(@Param("stEq") @javax.annotation.Nullable List<SaleOfferStatus> stEq},  @Param("authorization") String authorization);

  /**
   * Search sale offers
   * 
   * Note, this is equivalent to the other <code>getSaleOffers</code> method,
   * but with the query parameters collected into a single Map parameter. This
   * is convenient for services with optional query parameters, especially when
   * used with the {@link GetSaleOffersQueryParams} class that allows for
   * building up this map in a fluent style.
   * @param queryParams Map of query parameters as name-value pairs
   *   <p>The following elements may be specified in the query map:</p>
   *   <ul>
   *   <li>stEq - Filter on status to include in the search (can be given multiple time which result in a OR condition) (optional)</li>
   *   </ul>
   * @return String
   */
  @RequestLine("GET /sale-offers?st[eq]={stEq}")
  @Headers({
  "Accept: [Ljava.lang.String;@78c1a023",
  })
  String getSaleOffers(@QueryMap(encoded=true) GetSaleOffersQueryParams queryParams);

  @RequestLine("GET /sale-offers?st[eq]={stEq}")
  @Headers({
          "Authorization: {authorization}",
  "Accept: [Ljava.lang.String;@78c1a023",
  })
  String getSaleOffers(@QueryMap(encoded=true) GetSaleOffersQueryParams queryParams, @Param("authorization") String authorization);

  /**
  * Search sale offers
  * 
  * Note, this is equivalent to the other <code>getSaleOffers</code> that receives the query parameters as a map,
  * but this one also exposes the Http response headers
      * @param queryParams Map of query parameters as name-value pairs
      *   <p>The following elements may be specified in the query map:</p>
      *   <ul>
          *   <li>stEq - Filter on status to include in the search (can be given multiple time which result in a OR condition) (optional)</li>
      *   </ul>
          * @return String
      */
      @RequestLine("GET /sale-offers?st[eq]={stEq}")
      @Headers({
    "Accept: [Ljava.lang.String;@78c1a023",
      })
   ApiResponse<String> getSaleOffersWithHttpInfo(@QueryMap(encoded=true) GetSaleOffersQueryParams queryParams);

      @RequestLine("GET /sale-offers?st[eq]={stEq}")
      @Headers({
          "Authorization: {authorization}",
    "Accept: [Ljava.lang.String;@78c1a023",
      })
   ApiResponse<String> getSaleOffersWithHttpInfo(@QueryMap(encoded=true) GetSaleOffersQueryParams queryParams, @Param("authorization") String authorization);

   /**
   * A convenience class for generating query parameters for the
   * <code>getSaleOffers</code> method in a fluent style.
   */
  public static class GetSaleOffersQueryParams extends HashMap<String, Object> {
    public GetSaleOffersQueryParams stEq(@javax.annotation.Nullable final List<SaleOfferStatus> value) {
      put("st[eq]", EncodingUtils.encodeCollection(value, "multi"));
      return this;
    }
  }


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
