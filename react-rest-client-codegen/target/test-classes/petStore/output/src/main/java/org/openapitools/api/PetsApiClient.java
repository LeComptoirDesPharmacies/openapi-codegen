package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="Swagger Petstore", contextId="Pets", url="${upstream.Swagger Petstore}", configuration = ClientConfiguration.class)
public interface PetsApiClient extends PetsApi {
}