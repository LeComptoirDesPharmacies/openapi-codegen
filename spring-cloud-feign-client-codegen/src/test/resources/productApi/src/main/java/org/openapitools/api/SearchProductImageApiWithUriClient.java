package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${searchProductImage.name:lcdp-monolith-service}", contextId="${searchProductImage.contextId:SearchProductImageWithUri}", url="${searchProductImage.url:https://api.lcdp.ovh/v1}", configuration = ClientConfiguration.class)
public interface SearchProductImageApiWithUriClient extends SearchProductImageApiWithUri {
}
