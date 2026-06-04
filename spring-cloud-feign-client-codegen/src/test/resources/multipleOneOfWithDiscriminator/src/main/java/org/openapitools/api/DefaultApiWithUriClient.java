package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${default.name:title}", contextId="${default.contextId:DefaultWithUri}", url="${default.url:http://localhost}", configuration = ClientConfiguration.class)
public interface DefaultApiWithUriClient extends DefaultApiWithUri {
}
