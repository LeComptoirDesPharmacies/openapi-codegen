package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${session.name:session}", url="${session.url:https://lecomptoirdespharmacies.fr/v1}", configuration = ClientConfiguration.class)
public interface SessionApiClient extends SessionApi {
}
