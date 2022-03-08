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
import utils.RestContext;
import feign.*;


@RestContext(serviceName = "lcdp-monolith-service", prefix = "/api/v1")
public interface SearchProductApi extends ApiClient.Api {


  /**
   * Retrieve a product with ID
   * 
   * @param productId The id of the product concerned by the request (required)
   * @return Product
   */
  @RequestLine("GET /products/{productId}")
  @Headers({
    "Accept: application/json",
  })
  Product getProduct(@Param("productId") Long productId);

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
  @RequestLine("GET /products?q={q}&vidalPackage[eq]={vidalPackageEq}&st[eq]={stEq}&pt[eq]={ptEq}&spt[eq]={sptEq}&lab[eq]={labEq}&sWaitingSaleOfferCount[gte]={sWaitingSaleOfferCountGte}&orderBy={orderBy}&p={p}&pp={pp}")
  @Headers({
    "Accept: application/json",
  })
  PaginatedProducts getProducts(@Param("q") String q, @Param("vidalPackage[eq]") Long vidalPackageEq, @Param("st[eq]") List<ProductStatus> stEq, @Param("pt[eq]") String ptEq, @Param("spt[eq]") String sptEq, @Param("lab[eq]") List<Long> labEq, @Param("sWaitingSaleOfferCount[gte]") Integer sWaitingSaleOfferCountGte, @Param("orderBy") String orderBy, @Param("p") Integer p, @Param("pp") Integer pp);

  /**
   * Search for products with his name or status
   * 
   * Note, this is equivalent to the other <code>getProducts</code> method,
   * but with the query parameters collected into a single Map parameter. This
   * is convenient for services with optional query parameters, especially when
   * used with the {@link GetProductsQueryParams} class that allows for
   * building up this map in a fluent style.
   * @param queryParams Map of query parameters as name-value pairs
   *   <p>The following elements may be specified in the query map:</p>
   *   <ul>
   *   <li>q - Any field in the product contains &#39;q&#39; (optional)</li>
   *   <li>vidalPackageEq - Vidal package equal this one (optional)</li>
   *   <li>stEq - Filter on status to include in the search (can be given multiple time which result in a OR condition) (optional)</li>
   *   <li>ptEq - Product type to search on (optional)</li>
   *   <li>sptEq - Secondary product type to search on (optional)</li>
   *   <li>labEq - Laboratory to search on (can be given multiple time which result in a OR condition) (optional)</li>
   *   <li>sWaitingSaleOfferCountGte - Waiting sale offers count greater than or equal (optional)</li>
   *   <li>orderBy - Sort by (optional, default to CREATED_AT:desc)</li>
   *   <li>p - Page number to search for (start at 0) (optional)</li>
   *   <li>pp - Number of user per page (optional)</li>
   *   </ul>
   * @return PaginatedProducts
   */
  @RequestLine("GET /products?q={q}&vidalPackage[eq]={vidalPackageEq}&st[eq]={stEq}&pt[eq]={ptEq}&spt[eq]={sptEq}&lab[eq]={labEq}&sWaitingSaleOfferCount[gte]={sWaitingSaleOfferCountGte}&orderBy={orderBy}&p={p}&pp={pp}")
  @Headers({
  "Accept: application/json",
  })
  PaginatedProducts getProducts(@QueryMap(encoded=true) Map<String, Object> queryParams);

  /**
   * A convenience class for generating query parameters for the
   * <code>getProducts</code> method in a fluent style.
   */
  public static class GetProductsQueryParams extends HashMap<String, Object> {
    public GetProductsQueryParams q(final String value) {
      put("q", EncodingUtils.encode(value));
      return this;
    }
    public GetProductsQueryParams vidalPackageEq(final Long value) {
      put("vidalPackage[eq]", EncodingUtils.encode(value));
      return this;
    }
    public GetProductsQueryParams stEq(final List<ProductStatus> value) {
      put("st[eq]", EncodingUtils.encodeCollection(value, "multi"));
      return this;
    }
    public GetProductsQueryParams ptEq(final String value) {
      put("pt[eq]", EncodingUtils.encode(value));
      return this;
    }
    public GetProductsQueryParams sptEq(final String value) {
      put("spt[eq]", EncodingUtils.encode(value));
      return this;
    }
    public GetProductsQueryParams labEq(final List<Long> value) {
      put("lab[eq]", EncodingUtils.encodeCollection(value, "multi"));
      return this;
    }
    public GetProductsQueryParams sWaitingSaleOfferCountGte(final Integer value) {
      put("sWaitingSaleOfferCount[gte]", EncodingUtils.encode(value));
      return this;
    }
    public GetProductsQueryParams orderBy(final String value) {
      put("orderBy", EncodingUtils.encode(value));
      return this;
    }
    public GetProductsQueryParams p(final Integer value) {
      put("p", EncodingUtils.encode(value));
      return this;
    }
    public GetProductsQueryParams pp(final Integer value) {
      put("pp", EncodingUtils.encode(value));
      return this;
    }
  }

  /**
   * Test generation without bearer
   * 
   */
  @RequestLine("GET /products/testFreeAccess")
  @Headers({
    "Accept: application/json",
  })
  void testFreeAccess();
}
