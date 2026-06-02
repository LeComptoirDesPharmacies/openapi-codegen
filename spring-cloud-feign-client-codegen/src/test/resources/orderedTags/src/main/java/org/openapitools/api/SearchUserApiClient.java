package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${searchUser.name:searchUser}", contextId="${searchUser.contextId:${searchUser.name}}", url="${searchUser.url:https://api.lecomptoirdespharmacies.fr/v1}", configuration = ClientConfiguration.class, path = "/v1")
public interface SearchUserApiClient extends SearchUserApi {
}
