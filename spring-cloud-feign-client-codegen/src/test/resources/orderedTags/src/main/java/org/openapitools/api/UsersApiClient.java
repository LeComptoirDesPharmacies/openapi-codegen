package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${users.name:users}", url="${users.url:https://lecomptoirdespharmacies.fr/v1}", configuration = ClientConfiguration.class)
public interface UsersApiClient extends UsersApi {
}
