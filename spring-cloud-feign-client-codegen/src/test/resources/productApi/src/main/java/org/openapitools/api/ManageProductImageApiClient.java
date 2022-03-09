package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="lcdp-monolith-service", contextId="ManageProductImage", url="${upstream.lcdp-monolith-service}", configuration = ClientConfiguration.class)
public interface ManageProductImageApiClient extends ManageProductImageApi {
}