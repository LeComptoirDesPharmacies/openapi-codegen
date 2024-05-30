package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${searchProductProscription.name:searchProductProscription}", url="${searchProductProscription.url:https://www.lcdp.ovh/api/v1}", configuration = ClientConfiguration.class)
public interface SearchProductProscriptionApiClient extends SearchProductProscriptionApi {
}
