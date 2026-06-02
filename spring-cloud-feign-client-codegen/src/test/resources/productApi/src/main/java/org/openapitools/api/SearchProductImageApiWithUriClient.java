package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${searchProductImage.name:searchProductImageWithUri}", contextId="${searchProductImage.contextId:${searchProductImage.name}}", url="${searchProductImage.url:https://api.lcdp.ovh/v1}", configuration = ClientConfiguration.class)
public interface SearchProductImageApiWithUriClient extends SearchProductImageApiWithUri {
}
