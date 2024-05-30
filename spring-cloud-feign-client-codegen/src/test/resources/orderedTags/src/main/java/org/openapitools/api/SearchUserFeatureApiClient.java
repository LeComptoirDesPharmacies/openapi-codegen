package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${searchUserFeature.name:searchUserFeature}", url="${searchUserFeature.url:https://lecomptoirdespharmacies.fr/v1}", configuration = ClientConfiguration.class)
public interface SearchUserFeatureApiClient extends SearchUserFeatureApi {
}
