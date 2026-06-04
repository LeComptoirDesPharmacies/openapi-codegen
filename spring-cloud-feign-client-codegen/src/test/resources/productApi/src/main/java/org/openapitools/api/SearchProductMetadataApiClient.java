package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${searchProductMetadata.name:lcdp-monolith-service}", contextId="${searchProductMetadata.contextId:SearchProductMetadata}", url="${upstream.lcdp-monolith-service:https://api.lcdp.ovh/v1}", configuration = ClientConfiguration.class, path = "/v1")
public interface SearchProductMetadataApiClient extends SearchProductMetadataApi {
}
