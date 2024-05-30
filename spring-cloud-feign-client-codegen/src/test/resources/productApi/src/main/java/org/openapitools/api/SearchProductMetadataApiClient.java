package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${searchProductMetadata.name:searchProductMetadata}", url="${searchProductMetadata.url:https://www.lcdp.ovh/api/v1}", configuration = ClientConfiguration.class)
public interface SearchProductMetadataApiClient extends SearchProductMetadataApi {
}
