package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${searchUser.name:searchUser}", url="${searchUser.url:https://lecomptoirdespharmacies.fr/v1}", configuration = ClientConfiguration.class)
public interface SearchUserApiClient extends SearchUserApi {
}
