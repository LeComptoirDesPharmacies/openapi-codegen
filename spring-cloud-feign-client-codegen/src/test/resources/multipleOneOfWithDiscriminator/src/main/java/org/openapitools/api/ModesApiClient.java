package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${modes.name:modes}", url="${modes.url:http://localhost}", configuration = ClientConfiguration.class)
public interface ModesApiClient extends ModesApi {
}
