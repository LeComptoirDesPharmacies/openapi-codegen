package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${searchOrder.name:LCDP Orders API}", contextId="${searchOrder.contextId:SearchOrderWithUri}", url="${searchOrder.url:https://api.lecomptoirdespharmacies.fr/v1}", configuration = ClientConfiguration.class)
public interface SearchOrderApiWithUriClient extends SearchOrderApiWithUri {
}
