package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${factory.name:LCDP REST API}", contextId="${factory.contextId:FactoryWithUri}", url="${factory.url:http://localhost}", configuration = ClientConfiguration.class)
public interface FactoryApiWithUriClient extends FactoryApiWithUri {
}
