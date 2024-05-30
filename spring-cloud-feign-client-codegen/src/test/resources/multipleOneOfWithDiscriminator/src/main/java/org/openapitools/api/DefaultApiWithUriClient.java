package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="title", contextId="DefaultWithUri", url="${upstream.title}", configuration = ClientConfiguration.class)
public interface DefaultApiWithUriClient extends DefaultApiWithUri {
}
