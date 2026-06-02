package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${default.name:default}", contextId="${default.contextId:${default.name}}", url="${default.url:http://localhost}", configuration = ClientConfiguration.class, path = "")
public interface DefaultApiClient extends DefaultApi {
}
