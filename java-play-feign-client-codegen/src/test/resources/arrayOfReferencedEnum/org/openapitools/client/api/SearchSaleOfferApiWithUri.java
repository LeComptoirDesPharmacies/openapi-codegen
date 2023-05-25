package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;

import org.openapitools.client.model.SaleOfferStatus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.net.URI;
import utils.RestContext;
import feign.*;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen")
@RestContext(serviceName = "LCDP REST API", prefix = "/v1")
public interface SearchSaleOfferApiWithUri extends ApiClient.Api {


  /**
   * Search sale offers
   * 
   * @param stEq Filter on status to include in the search (can be given multiple time which result in a OR condition) (optional)
   * @return String
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  String getSaleOffers(URI baseUri, List<SaleOfferStatus> stEq);


  /**
   * Search sale offers by status
   * 
   * @param saleOfferStatus  (required)
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  void getSaleOffersByStatus(URI baseUri, SaleOfferStatus saleOfferStatus);

}
