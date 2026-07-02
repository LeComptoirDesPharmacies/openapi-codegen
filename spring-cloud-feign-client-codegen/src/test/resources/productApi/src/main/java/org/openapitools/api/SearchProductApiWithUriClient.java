package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${searchProduct.name:lcdp-monolith-service}", contextId="${searchProduct.contextId:SearchProductWithUri}", url="${searchProduct.url:https://api.lcdp.ovh/v1}", configuration = ClientConfiguration.class)
public interface SearchProductApiWithUriClient extends SearchProductApiWithUri {
}
