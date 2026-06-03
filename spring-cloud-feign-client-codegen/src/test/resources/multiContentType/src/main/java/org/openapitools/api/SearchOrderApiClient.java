package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${searchOrder.name:searchOrder}", contextId="${searchOrder.contextId:${searchOrder.name}}", url="${upstream.LCDP Orders API:https://api.lecomptoirdespharmacies.fr/v1}", configuration = ClientConfiguration.class, path = "/v1")
public interface SearchOrderApiClient extends SearchOrderApi {
}
