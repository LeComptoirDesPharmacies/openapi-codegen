package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${searchOrder.name:searchOrderWithUri}", contextId="${searchOrder.contextId:${searchOrder.name}}", url="${searchOrder.url:https://api.lecomptoirdespharmacies.fr/v1}", configuration = ClientConfiguration.class)
public interface SearchOrderApiWithUriClient extends SearchOrderApiWithUri {
}
