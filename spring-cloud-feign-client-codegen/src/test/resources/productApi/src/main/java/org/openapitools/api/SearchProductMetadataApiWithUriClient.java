package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${searchProductMetadata.name:lcdp-monolith-service}", contextId="${searchProductMetadata.contextId:SearchProductMetadataWithUri}", url="${searchProductMetadata.url:https://api.lcdp.ovh/v1}", configuration = ClientConfiguration.class)
public interface SearchProductMetadataApiWithUriClient extends SearchProductMetadataApiWithUri {
}
