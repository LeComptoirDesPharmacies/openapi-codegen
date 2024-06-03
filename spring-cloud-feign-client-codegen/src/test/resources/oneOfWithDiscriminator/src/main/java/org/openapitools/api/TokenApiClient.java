package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${token.name:token}", url="${token.url:https://lecomptoirdespharmacies.fr/v1}", configuration = ClientConfiguration.class)
public interface TokenApiClient extends TokenApi {
}
