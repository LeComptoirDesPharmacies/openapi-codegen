package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;

import org.openapitools.client.model.PaginatedProductProscriptions;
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
public interface SearchProductProscriptionApiWithUri extends ApiClient.Api {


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
  PaginatedProductProscriptions getProductProscriptions(URI baseUri, Long productId, String orderBy, Integer p, Integer pp);

}
