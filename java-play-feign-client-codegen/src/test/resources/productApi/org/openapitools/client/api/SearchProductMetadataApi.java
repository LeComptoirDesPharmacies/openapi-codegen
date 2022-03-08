package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;

import org.openapitools.client.model.ProductSecondaryType;
import org.openapitools.client.model.ProductType;
import org.openapitools.client.model.RestError;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import utils.RestContext;
import feign.*;


@RestContext(serviceName = "lcdp-monolith-service", prefix = "/api/v1")
public interface SearchProductMetadataApi extends ApiClient.Api {


  /**
   * Get product secondary types
   * 
   * @return List&lt;ProductSecondaryType&gt;
   */
  @RequestLine("GET /products/secondary-types")
  @Headers({
    "Accept: application/json",
  })
  List<ProductSecondaryType> getProductSecondaryTypes();

  /**
   * Get product types
   * 
   * @return List&lt;ProductType&gt;
   */
  @RequestLine("GET /products/types")
  @Headers({
    "Accept: application/json",
  })
  List<ProductType> getProductTypes();
}
