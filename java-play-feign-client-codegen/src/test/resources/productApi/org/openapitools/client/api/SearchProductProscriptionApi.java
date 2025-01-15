package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;
import org.openapitools.client.model.ApiResponse;

import org.openapitools.client.model.PaginatedProductProscriptions;
import org.openapitools.client.model.RestError;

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
public interface SearchProductProscriptionApi extends ApiClient.Api {


  /**
   * Get product proscriptions
   * 
   * @param productId The id of the product concerned by the request (required)
   * @param orderBy Sort by (optional, default to BATCH:asc)
   * @param p Page number to search for (start at 0) (optional)
   * @param pp Number of proscriptions per page (optional)
   * @return PaginatedProductProscriptions
   */
  @RequestLine("GET /products/{productId}/proscriptions?orderBy={orderBy}&p={p}&pp={pp}")
  @Headers({
    "Accept: application/json",
  })
  PaginatedProductProscriptions getProductProscriptions(@Param("productId") Long productId, @Param("orderBy") String orderBy, @Param("p") Integer p, @Param("pp") Integer pp);

  @RequestLine("GET /products/{productId}/proscriptions?orderBy={orderBy}&p={p}&pp={pp}")
  @Headers({
    "Accept: application/json",
  })
  PaginatedProductProscriptions getProductProscriptionsWithAuth(@Param("productId") Long productId, @Param("orderBy") String orderBy, @Param("p") Integer p, @Param("pp") Integer pp,  @RequestHeader("Authorization") String authorization);


  /**
   * Get product proscriptions
   * Similar to <code>getProductProscriptions</code> but it also returns the http response headers .
   * 
   * @param productId The id of the product concerned by the request (required)
   * @param orderBy Sort by (optional, default to BATCH:asc)
   * @param p Page number to search for (start at 0) (optional)
   * @param pp Number of proscriptions per page (optional)
   * @return A ApiResponse that wraps the response boyd and the http headers.
   */
  @RequestLine("GET /products/{productId}/proscriptions?orderBy={orderBy}&p={p}&pp={pp}")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<PaginatedProductProscriptions> getProductProscriptionsWithHttpInfo(@Param("productId") Long productId, @Param("orderBy") String orderBy, @Param("p") Integer p, @Param("pp") Integer pp);

  @RequestLine("GET /products/{productId}/proscriptions?orderBy={orderBy}&p={p}&pp={pp}")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<PaginatedProductProscriptions> getProductProscriptionsWithHttpInfoWithAuth(@Param("productId") Long productId, @Param("orderBy") String orderBy, @Param("p") Integer p, @Param("pp") Integer pp,  @RequestHeader("Authorization") String authorization);

  /**
   * Get product proscriptions
   * 
   * Note, this is equivalent to the other <code>getProductProscriptions</code> method,
   * but with the query parameters collected into a single Map parameter. This
   * is convenient for services with optional query parameters, especially when
   * used with the {@link GetProductProscriptionsQueryParams} class that allows for
   * building up this map in a fluent style.
   * @param productId The id of the product concerned by the request (required)
   * @param queryParams Map of query parameters as name-value pairs
   *   <p>The following elements may be specified in the query map:</p>
   *   <ul>
   *   <li>orderBy - Sort by (optional, default to BATCH:asc)</li>
   *   <li>p - Page number to search for (start at 0) (optional)</li>
   *   <li>pp - Number of proscriptions per page (optional)</li>
   *   </ul>
   * @return PaginatedProductProscriptions
   */
  @RequestLine("GET /products/{productId}/proscriptions?orderBy={orderBy}&p={p}&pp={pp}")
  @Headers({
  "Accept: application/json",
  })
  PaginatedProductProscriptions getProductProscriptions(@Param("productId") Long productId, @QueryMap(encoded=true) GetProductProscriptionsQueryParams queryParams);

  @RequestLine("GET /products/{productId}/proscriptions?orderBy={orderBy}&p={p}&pp={pp}")
  @Headers({
  "Accept: application/json",
  })
  PaginatedProductProscriptions getProductProscriptionsWithAuth(@Param("productId") Long productId, @QueryMap(encoded=true) GetProductProscriptionsQueryParams queryParams, @RequestHeader("Authorization") String authorization);

  /**
  * Get product proscriptions
  * 
  * Note, this is equivalent to the other <code>getProductProscriptions</code> that receives the query parameters as a map,
  * but this one also exposes the Http response headers
              * @param productId The id of the product concerned by the request (required)
      * @param queryParams Map of query parameters as name-value pairs
      *   <p>The following elements may be specified in the query map:</p>
      *   <ul>
          *   <li>orderBy - Sort by (optional, default to BATCH:asc)</li>
          *   <li>p - Page number to search for (start at 0) (optional)</li>
          *   <li>pp - Number of proscriptions per page (optional)</li>
      *   </ul>
          * @return PaginatedProductProscriptions
      */
      @RequestLine("GET /products/{productId}/proscriptions?orderBy={orderBy}&p={p}&pp={pp}")
      @Headers({
    "Accept: application/json",
      })
   ApiResponse<PaginatedProductProscriptions> getProductProscriptionsWithHttpInfo(@Param("productId") Long productId, @QueryMap(encoded=true) GetProductProscriptionsQueryParams queryParams);

      @RequestLine("GET /products/{productId}/proscriptions?orderBy={orderBy}&p={p}&pp={pp}")
      @Headers({
    "Accept: application/json",
      })
   ApiResponse<PaginatedProductProscriptions> getProductProscriptionsWithHttpInfoWithAuth(@Param("productId") Long productId, @QueryMap(encoded=true) GetProductProscriptionsQueryParams queryParams, @RequestHeader("Authorization") String authorization);

   /**
   * A convenience class for generating query parameters for the
   * <code>getProductProscriptions</code> method in a fluent style.
   */
  public static class GetProductProscriptionsQueryParams extends HashMap<String, Object> {
    public GetProductProscriptionsQueryParams orderBy(final String value) {
      put("orderBy", EncodingUtils.encode(value));
      return this;
    }
    public GetProductProscriptionsQueryParams p(final Integer value) {
      put("p", EncodingUtils.encode(value));
      return this;
    }
    public GetProductProscriptionsQueryParams pp(final Integer value) {
      put("pp", EncodingUtils.encode(value));
      return this;
    }
  }

  /**
   * Get product proscriptions
   * 
   * @param productId The id of the product concerned by the request (required)
   * @param orderBy Sort by (optional, default to BATCH:asc)
   * @param p Page number to search for (start at 0) (optional)
   * @param pp Number of proscriptions per page (optional)
   * @return PaginatedProductProscriptions
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  PaginatedProductProscriptions getProductProscriptionsBaseURI(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("orderBy") String orderBy,@Param("p") Integer p,@Param("pp") Integer pp);

  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  PaginatedProductProscriptions getProductProscriptionsBaseURIWithAuth(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("orderBy") String orderBy,@Param("p") Integer p,@Param("pp") Integer pp, @RequestHeader("Authorization") String authorization);

  /**
   * Get product proscriptions
   * 
   * @param productId The id of the product concerned by the request (required)
   * @param orderBy Sort by (optional, default to BATCH:asc)
   * @param p Page number to search for (start at 0) (optional)
   * @param pp Number of proscriptions per page (optional)
   * @return PaginatedProductProscriptions
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<PaginatedProductProscriptions> getProductProscriptionsBaseURIWithHttpInfo(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("orderBy") String orderBy,@Param("p") Integer p,@Param("pp") Integer pp);

  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<PaginatedProductProscriptions> getProductProscriptionsBaseURIWithHttpInfoWithAuth(@Param("baseUri") URI baseUri,@Param("productId") Long productId,@Param("orderBy") String orderBy,@Param("p") Integer p,@Param("pp") Integer pp, @RequestHeader("Authorization") String authorization);


}
