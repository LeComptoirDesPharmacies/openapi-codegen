package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${factory.name:LCDP REST API}", contextId="${factory.contextId:Factory}", url="${upstream.LCDP REST API:http://localhost}", configuration = ClientConfiguration.class, path = "")
public interface FactoryApiClient extends FactoryApi {
}
