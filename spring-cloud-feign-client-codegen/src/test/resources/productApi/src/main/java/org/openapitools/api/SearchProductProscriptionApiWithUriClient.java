package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="lcdp-monolith-service", contextId="SearchProductProscriptionWithUri", url="${upstream.lcdp-monolith-service}", configuration = ClientConfiguration.class)
public interface SearchProductProscriptionApiWithUriClient extends SearchProductProscriptionApiWithUri {
}
