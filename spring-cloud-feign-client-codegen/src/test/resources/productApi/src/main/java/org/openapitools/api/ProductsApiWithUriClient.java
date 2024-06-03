package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="lcdp-monolith-service", contextId="productsWithUri", url="${upstream.lcdp-monolith-service}", configuration = ClientConfiguration.class)
public interface ProductsApiWithUriClient extends ProductsApiWithUri {
}