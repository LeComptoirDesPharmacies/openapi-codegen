package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;
import org.openapitools.client.model.ApiResponse;

import org.openapitools.client.model.PaginatedProducts;
import org.openapitools.client.model.Product;
import org.openapitools.client.model.ProductStatus;
import org.openapitools.client.model.RestError;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.net.URI;
import feign.*;
import utils.RestContext;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen", comments = "Generator version: 7.18.0")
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
  Product getProduct(@Param("productId") @javax.annotation.Nonnull Long productId});

  @RequestLine("GET /products/{productId}")
  @Headers({
  "Authorization: {authorization}",
    "Accept: application/json",
  })
  Product getProduct(@Param("productId") @javax.annotation.Nonnull Long productId},  @Param("authorization") String authorization);


  /**
   * Retrieve a product with ID
   * Similar to <code>getProduct</code> but it also returns the http response headers .
   * 
   * @param productId The id of the product concerned by the request (required)
   * @return A ApiResponse that wraps the response boyd and the http headers.
   */
  @RequestLine("GET /products/{productId}")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Product> getProductWithHttpInfo(@Param("productId") @javax.annotation.Nonnull Long productId});

  @RequestLine("GET /products/{productId}")
  @Headers({
      "Authorization: {authorization}",
    "Accept: application/json",
  })
  ApiResponse<Product> getProductWithHttpInfo(@Param("productId") @javax.annotation.Nonnull Long productId},  @Param("authorization") String authorization);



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
  PaginatedProducts getProducts(@Param("q") @javax.annotation.Nullable String q}, @Param("vidalPackageEq") @javax.annotation.Nullable Long vidalPackageEq}, @Param("stEq") @javax.annotation.Nullable List<ProductStatus> stEq}, @Param("ptEq") @javax.annotation.Nullable String ptEq}, @Param("sptEq") @javax.annotation.Nullable String sptEq}, @Param("labEq") @javax.annotation.Nullable List<Long> labEq}, @Param("sWaitingSaleOfferCountGte") @javax.annotation.Nullable Integer sWaitingSaleOfferCountGte}, @Param("orderBy") @javax.annotation.Nullable String orderBy}, @Param("p") @javax.annotation.Nullable Integer p}, @Param("pp") @javax.annotation.Nullable Integer pp});

  @RequestLine("GET /products?q={q}&vidalPackage[eq]={vidalPackageEq}&st[eq]={stEq}&pt[eq]={ptEq}&spt[eq]={sptEq}&lab[eq]={labEq}&sWaitingSaleOfferCount[gte]={sWaitingSaleOfferCountGte}&orderBy={orderBy}&p={p}&pp={pp}")
  @Headers({
  "Authorization: {authorization}",
    "Accept: application/json",
  })
  PaginatedProducts getProducts(@Param("q") @javax.annotation.Nullable String q}, @Param("vidalPackageEq") @javax.annotation.Nullable Long vidalPackageEq}, @Param("stEq") @javax.annotation.Nullable List<ProductStatus> stEq}, @Param("ptEq") @javax.annotation.Nullable String ptEq}, @Param("sptEq") @javax.annotation.Nullable String sptEq}, @Param("labEq") @javax.annotation.Nullable List<Long> labEq}, @Param("sWaitingSaleOfferCountGte") @javax.annotation.Nullable Integer sWaitingSaleOfferCountGte}, @Param("orderBy") @javax.annotation.Nullable String orderBy}, @Param("p") @javax.annotation.Nullable Integer p}, @Param("pp") @javax.annotation.Nullable Integer pp},  @Param("authorization") String authorization);


  /**
   * Search for products with his name or status
   * Similar to <code>getProducts</code> but it also returns the http response headers .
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
   * @return A ApiResponse that wraps the response boyd and the http headers.
   */
  @RequestLine("GET /products?q={q}&vidalPackage[eq]={vidalPackageEq}&st[eq]={stEq}&pt[eq]={ptEq}&spt[eq]={sptEq}&lab[eq]={labEq}&sWaitingSaleOfferCount[gte]={sWaitingSaleOfferCountGte}&orderBy={orderBy}&p={p}&pp={pp}")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<PaginatedProducts> getProductsWithHttpInfo(@Param("q") @javax.annotation.Nullable String q}, @Param("vidalPackageEq") @javax.annotation.Nullable Long vidalPackageEq}, @Param("stEq") @javax.annotation.Nullable List<ProductStatus> stEq}, @Param("ptEq") @javax.annotation.Nullable String ptEq}, @Param("sptEq") @javax.annotation.Nullable String sptEq}, @Param("labEq") @javax.annotation.Nullable List<Long> labEq}, @Param("sWaitingSaleOfferCountGte") @javax.annotation.Nullable Integer sWaitingSaleOfferCountGte}, @Param("orderBy") @javax.annotation.Nullable String orderBy}, @Param("p") @javax.annotation.Nullable Integer p}, @Param("pp") @javax.annotation.Nullable Integer pp});

  @RequestLine("GET /products?q={q}&vidalPackage[eq]={vidalPackageEq}&st[eq]={stEq}&pt[eq]={ptEq}&spt[eq]={sptEq}&lab[eq]={labEq}&sWaitingSaleOfferCount[gte]={sWaitingSaleOfferCountGte}&orderBy={orderBy}&p={p}&pp={pp}")
  @Headers({
      "Authorization: {authorization}",
    "Accept: application/json",
  })
  ApiResponse<PaginatedProducts> getProductsWithHttpInfo(@Param("q") @javax.annotation.Nullable String q}, @Param("vidalPackageEq") @javax.annotation.Nullable Long vidalPackageEq}, @Param("stEq") @javax.annotation.Nullable List<ProductStatus> stEq}, @Param("ptEq") @javax.annotation.Nullable String ptEq}, @Param("sptEq") @javax.annotation.Nullable String sptEq}, @Param("labEq") @javax.annotation.Nullable List<Long> labEq}, @Param("sWaitingSaleOfferCountGte") @javax.annotation.Nullable Integer sWaitingSaleOfferCountGte}, @Param("orderBy") @javax.annotation.Nullable String orderBy}, @Param("p") @javax.annotation.Nullable Integer p}, @Param("pp") @javax.annotation.Nullable Integer pp},  @Param("authorization") String authorization);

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
  "Accept: [Ljava.lang.String;@bbb6f0",
  })
  PaginatedProducts getProducts(@QueryMap(encoded=true) GetProductsQueryParams queryParams);

  @RequestLine("GET /products?q={q}&vidalPackage[eq]={vidalPackageEq}&st[eq]={stEq}&pt[eq]={ptEq}&spt[eq]={sptEq}&lab[eq]={labEq}&sWaitingSaleOfferCount[gte]={sWaitingSaleOfferCountGte}&orderBy={orderBy}&p={p}&pp={pp}")
  @Headers({
          "Authorization: {authorization}",
  "Accept: [Ljava.lang.String;@bbb6f0",
  })
  PaginatedProducts getProducts(@QueryMap(encoded=true) GetProductsQueryParams queryParams, @Param("authorization") String authorization);

  /**
  * Search for products with his name or status
  * 
  * Note, this is equivalent to the other <code>getProducts</code> that receives the query parameters as a map,
  * but this one also exposes the Http response headers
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
    "Accept: [Ljava.lang.String;@bbb6f0",
      })
   ApiResponse<PaginatedProducts> getProductsWithHttpInfo(@QueryMap(encoded=true) GetProductsQueryParams queryParams);

      @RequestLine("GET /products?q={q}&vidalPackage[eq]={vidalPackageEq}&st[eq]={stEq}&pt[eq]={ptEq}&spt[eq]={sptEq}&lab[eq]={labEq}&sWaitingSaleOfferCount[gte]={sWaitingSaleOfferCountGte}&orderBy={orderBy}&p={p}&pp={pp}")
      @Headers({
          "Authorization: {authorization}",
    "Accept: [Ljava.lang.String;@bbb6f0",
      })
   ApiResponse<PaginatedProducts> getProductsWithHttpInfo(@QueryMap(encoded=true) GetProductsQueryParams queryParams, @Param("authorization") String authorization);

   /**
   * A convenience class for generating query parameters for the
   * <code>getProducts</code> method in a fluent style.
   */
  public static class GetProductsQueryParams extends HashMap<String, Object> {
    public GetProductsQueryParams q(@javax.annotation.Nullable final String value) {
      put("q", EncodingUtils.encode(value));
      return this;
    }
    public GetProductsQueryParams vidalPackageEq(@javax.annotation.Nullable final Long value) {
      put("vidalPackage[eq]", EncodingUtils.encode(value));
      return this;
    }
    public GetProductsQueryParams stEq(@javax.annotation.Nullable final List<ProductStatus> value) {
      put("st[eq]", EncodingUtils.encodeCollection(value, "multi"));
      return this;
    }
    public GetProductsQueryParams ptEq(@javax.annotation.Nullable final String value) {
      put("pt[eq]", EncodingUtils.encode(value));
      return this;
    }
    public GetProductsQueryParams sptEq(@javax.annotation.Nullable final String value) {
      put("spt[eq]", EncodingUtils.encode(value));
      return this;
    }
    public GetProductsQueryParams labEq(@javax.annotation.Nullable final List<Long> value) {
      put("lab[eq]", EncodingUtils.encodeCollection(value, "multi"));
      return this;
    }
    public GetProductsQueryParams sWaitingSaleOfferCountGte(@javax.annotation.Nullable final Integer value) {
      put("sWaitingSaleOfferCount[gte]", EncodingUtils.encode(value));
      return this;
    }
    public GetProductsQueryParams orderBy(@javax.annotation.Nullable final String value) {
      put("orderBy", EncodingUtils.encode(value));
      return this;
    }
    public GetProductsQueryParams p(@javax.annotation.Nullable final Integer value) {
      put("p", EncodingUtils.encode(value));
      return this;
    }
    public GetProductsQueryParams pp(@javax.annotation.Nullable final Integer value) {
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

  @RequestLine("GET /products/testFreeAccess")
  @Headers({
  "Authorization: {authorization}",
    "Accept: application/json",
  })
  void testFreeAccess( @Param("authorization") String authorization);


  /**
   * Test generation without bearer
   * Similar to <code>testFreeAccess</code> but it also returns the http response headers .
   * 
   */
  @RequestLine("GET /products/testFreeAccess")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> testFreeAccessWithHttpInfo();

  @RequestLine("GET /products/testFreeAccess")
  @Headers({
      "Authorization: {authorization}",
    "Accept: application/json",
  })
  ApiResponse<Void> testFreeAccessWithHttpInfo( @Param("authorization") String authorization);


}
