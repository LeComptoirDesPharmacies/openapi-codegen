package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${searchUserFeature.name:searchUserFeatureWithUri}", contextId="${searchUserFeature.contextId:${searchUserFeature.name}}", url="${searchUserFeature.url:https://api.lecomptoirdespharmacies.fr/v1}", configuration = ClientConfiguration.class)
public interface SearchUserFeatureApiWithUriClient extends SearchUserFeatureApiWithUri {
}
