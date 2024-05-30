package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${auth.name:auth}", url="${auth.url:https://lecomptoirdespharmacies.fr/v1}", configuration = ClientConfiguration.class)
public interface AuthApiClient extends AuthApi {
}
