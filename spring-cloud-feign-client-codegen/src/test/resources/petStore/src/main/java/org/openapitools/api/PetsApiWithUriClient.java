package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${pets.name:Swagger Petstore}", contextId="${pets.contextId:PetsWithUri}", url="${pets.url:http://petstore.swagger.io/v1}", configuration = ClientConfiguration.class)
public interface PetsApiWithUriClient extends PetsApiWithUri {
}
