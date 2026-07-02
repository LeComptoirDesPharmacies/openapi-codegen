package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${searchOrder.name:LCDP Orders API}", contextId="${searchOrder.contextId:SearchOrder}", url="${upstream.LCDP Orders API:https://api.lecomptoirdespharmacies.fr/v1}", configuration = ClientConfiguration.class, path = "/v1")
public interface SearchOrderApiClient extends SearchOrderApi {
}
