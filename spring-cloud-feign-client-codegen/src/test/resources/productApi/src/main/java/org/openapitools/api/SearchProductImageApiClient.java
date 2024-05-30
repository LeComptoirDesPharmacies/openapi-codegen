package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="lcdp-monolith-service", contextId="SearchProductImage", url="${upstream.lcdp-monolith-service}", configuration = ClientConfiguration.class, path = "/api/v1")
public interface SearchProductImageApiClient extends SearchProductImageApi {
}
