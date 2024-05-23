package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${rfis.name:rfis}", url="${rfis.url:https://lecomptoirdespharmacies.fr/api/v1}", configuration = ClientConfiguration.class)
public interface RfisApiClient extends RfisApi {
}
