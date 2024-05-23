package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="title", contextId="modesWithUri", url="${upstream.title}", configuration = ClientConfiguration.class)
public interface ModesApiWithUriClient extends ModesApiWithUri {
}