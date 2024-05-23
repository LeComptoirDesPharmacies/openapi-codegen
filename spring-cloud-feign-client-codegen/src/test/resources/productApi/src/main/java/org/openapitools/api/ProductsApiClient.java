package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${products.name:products}", url="${products.url:https://www.lcdp.ovh/api/v1}", configuration = ClientConfiguration.class)
public interface ProductsApiClient extends ProductsApi {
}
