package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="lcdp-monolith-service", contextId="SearchProductProscriptionWithUri", url="${upstream.lcdp-monolith-service:https://api.lcdp.ovh/v1}", configuration = ClientConfiguration.class)
public interface SearchProductProscriptionApiWithUriClient extends SearchProductProscriptionApiWithUri {
}
