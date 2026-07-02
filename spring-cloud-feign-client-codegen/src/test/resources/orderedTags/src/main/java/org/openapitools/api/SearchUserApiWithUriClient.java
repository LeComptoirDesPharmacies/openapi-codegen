package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${searchUser.name:LCDP REST API}", contextId="${searchUser.contextId:SearchUserWithUri}", url="${searchUser.url:https://api.lecomptoirdespharmacies.fr/v1}", configuration = ClientConfiguration.class)
public interface SearchUserApiWithUriClient extends SearchUserApiWithUri {
}
