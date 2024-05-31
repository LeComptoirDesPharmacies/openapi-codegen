package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="Swagger Petstore:pets", contextId="Pets", url="${upstream.Swagger Petstore:http://petstore.swagger.io/v1}", configuration = ClientConfiguration.class, path = "/v1}")
public interface PetsApiClient extends PetsApi {
}
