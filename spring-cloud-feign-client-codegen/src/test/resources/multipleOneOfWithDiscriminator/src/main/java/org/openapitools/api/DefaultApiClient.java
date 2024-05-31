package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="title:default", contextId="Default", url="${upstream.title:http://localhost}", configuration = ClientConfiguration.class, path = "}")
public interface DefaultApiClient extends DefaultApi {
}
