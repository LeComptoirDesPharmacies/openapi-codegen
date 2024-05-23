package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="LCDP REST API", contextId="routeWithUri", url="${upstream.LCDP REST API}", configuration = ClientConfiguration.class)
public interface RouteApiWithUriClient extends RouteApiWithUri {
}