package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${searchProduct.name:searchProduct}", url="${searchProduct.url:https://www.lcdp.ovh/api/v1}", configuration = ClientConfiguration.class)
public interface SearchProductApiClient extends SearchProductApi {
}
