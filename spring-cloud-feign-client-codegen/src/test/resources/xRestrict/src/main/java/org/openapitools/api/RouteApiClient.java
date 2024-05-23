package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${route.name:route}", url="${route.url:https://lecomptoirdespharmacies.fr/v1}", configuration = ClientConfiguration.class)
public interface RouteApiClient extends RouteApi {
}
