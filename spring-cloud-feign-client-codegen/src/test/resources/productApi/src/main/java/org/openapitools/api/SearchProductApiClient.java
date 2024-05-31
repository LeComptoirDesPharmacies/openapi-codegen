package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="lcdp-monolith-service:searchProduct", contextId="SearchProduct", url="${upstream.lcdp-monolith-service:https://www.lcdp.ovh/api/v1}", configuration = ClientConfiguration.class, path = "/api/v1}")
public interface SearchProductApiClient extends SearchProductApi {
}
