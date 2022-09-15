package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="LCDP REST API", contextId="Auth", url="${upstream.LCDP REST API}", configuration = ClientConfiguration.class, path = "/api/v1")
public interface AuthApiClient extends AuthApi {
}