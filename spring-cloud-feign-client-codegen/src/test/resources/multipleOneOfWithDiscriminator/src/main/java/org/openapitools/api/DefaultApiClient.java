package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="title", contextId="Default", url="${upstream.title}", configuration = ClientConfiguration.class, path = "/api/v1")
public interface DefaultApiClient extends DefaultApi {
}