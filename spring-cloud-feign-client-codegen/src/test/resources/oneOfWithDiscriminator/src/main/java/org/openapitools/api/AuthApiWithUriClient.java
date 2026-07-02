package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${auth.name:LCDP REST API}", contextId="${auth.contextId:AuthWithUri}", url="${auth.url:https://api.lecomptoirdespharmacies.fr/v1}", configuration = ClientConfiguration.class)
public interface AuthApiWithUriClient extends AuthApiWithUri {
}
