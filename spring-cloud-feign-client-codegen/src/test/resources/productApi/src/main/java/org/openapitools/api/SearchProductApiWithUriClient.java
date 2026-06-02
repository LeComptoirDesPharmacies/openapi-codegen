package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${searchProduct.name:searchProductWithUri}", contextId="${searchProduct.contextId:${searchProduct.name}}", url="${searchProduct.url:https://api.lcdp.ovh/v1}", configuration = ClientConfiguration.class)
public interface SearchProductApiWithUriClient extends SearchProductApiWithUri {
}
