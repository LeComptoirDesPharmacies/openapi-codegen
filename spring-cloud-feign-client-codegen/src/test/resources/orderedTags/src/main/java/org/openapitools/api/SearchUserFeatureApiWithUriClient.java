package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="LCDP REST API", contextId="SearchUserFeatureWithUri", url="${upstream.LCDP REST API:https://api.lecomptoirdespharmacies.fr/v1}", configuration = ClientConfiguration.class)
public interface SearchUserFeatureApiWithUriClient extends SearchUserFeatureApiWithUri {
}
