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
import java.net.URI;
import utils.RestContext;
import feign.*;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen")
@RestContext(serviceName = "lcdp-monolith-service", prefix = "/api/v1")
public interface SearchProductMetadataApiWithUri extends ApiClient.Api {


  /**
   * Get product secondary types
   * 
   * @return List&lt;ProductSecondaryType&gt;
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  List<ProductSecondaryType> getProductSecondaryTypes(URI baseUri);


  /**
   * Get product types
   * 
   * @return List&lt;ProductType&gt;
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  List<ProductType> getProductTypes(URI baseUri);

}
