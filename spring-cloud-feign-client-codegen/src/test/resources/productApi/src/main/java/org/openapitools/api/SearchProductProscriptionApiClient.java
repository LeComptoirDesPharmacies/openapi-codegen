package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${searchProductProscription.name:searchProductProscription}", contextId="${searchProductProscription.contextId:${searchProductProscription.name}}", url="${upstream.lcdp-monolith-service:https://api.lcdp.ovh/v1}", configuration = ClientConfiguration.class, path = "/v1")
public interface SearchProductProscriptionApiClient extends SearchProductProscriptionApi {
}
