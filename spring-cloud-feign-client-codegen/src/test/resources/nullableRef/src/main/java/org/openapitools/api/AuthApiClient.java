package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="LCDP REST API:auth", contextId="Auth", url="${upstream.LCDP REST API:https://lecomptoirdespharmacies.fr/v1}", configuration = ClientConfiguration.class, path = "/v1}")
public interface AuthApiClient extends AuthApi {
}
