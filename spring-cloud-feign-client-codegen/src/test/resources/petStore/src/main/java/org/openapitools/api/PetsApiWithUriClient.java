package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="Swagger Petstore", contextId="PetsWithUri", url="${upstream.Swagger Petstore:http://petstore.swagger.io/v1}", configuration = ClientConfiguration.class)
public interface PetsApiWithUriClient extends PetsApiWithUri {
}
