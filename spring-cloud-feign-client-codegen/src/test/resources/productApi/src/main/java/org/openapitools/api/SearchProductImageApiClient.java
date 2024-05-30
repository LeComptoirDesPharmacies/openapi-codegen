package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${searchProductImage.name:searchProductImage}", url="${searchProductImage.url:https://www.lcdp.ovh/api/v1}", configuration = ClientConfiguration.class)
public interface SearchProductImageApiClient extends SearchProductImageApi {
}
