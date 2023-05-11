package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;

import org.openapitools.client.model.PaginatedProducts;
import org.openapitools.client.model.Product;
import org.openapitools.client.model.ProductStatus;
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
public interface SearchProductApiWithUri extends ApiClient.Api {


  /**
   * Retrieve a product with ID
   * 
   * @param productId The id of the product concerned by the request (required)
   * @return Product
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  Product getProduct(URI baseUri, Long productId);


  /**
   * Search for products with his name or status
   * 
   * @param q Any field in the product contains &#39;q&#39; (optional)
   * @param vidalPackageEq Vidal package equal this one (optional)
   * @param stEq Filter on status to include in the search (can be given multiple time which result in a OR condition) (optional)
   * @param ptEq Product type to search on (optional)
   * @param sptEq Secondary product type to search on (optional)
   * @param labEq Laboratory to search on (can be given multiple time which result in a OR condition) (optional)
   * @param sWaitingSaleOfferCountGte Waiting sale offers count greater than or equal (optional)
   * @param orderBy Sort by (optional, default to CREATED_AT:desc)
   * @param p Page number to search for (start at 0) (optional)
   * @param pp Number of user per page (optional)
   * @return PaginatedProducts
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  PaginatedProducts getProducts(URI baseUri, String q, Long vidalPackageEq, List<ProductStatus> stEq, String ptEq, String sptEq, List<Long> labEq, Integer sWaitingSaleOfferCountGte, String orderBy, Integer p, Integer pp);


  /**
   * Test generation without bearer
   * 
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  void testFreeAccess(URI baseUri);

}
