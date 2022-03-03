package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;

import org.openapitools.client.model.SaleOfferStatus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import utils.RestContext;
import feign.*;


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
  String getSaleOffers(@Param("st[eq]") List<SaleOfferStatus> stEq);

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
  "Accept: application/json",
  })
  String getSaleOffers(@QueryMap(encoded=true) Map<String, Object> queryParams);

  /**
   * A convenience class for generating query parameters for the
   * <code>getSaleOffers</code> method in a fluent style.
   */
  public static class GetSaleOffersQueryParams extends HashMap<String, Object> {
    public GetSaleOffersQueryParams stEq(final List<SaleOfferStatus> value) {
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
  void getSaleOffersByStatus(@Param("saleOfferStatus") SaleOfferStatus saleOfferStatus);
}
