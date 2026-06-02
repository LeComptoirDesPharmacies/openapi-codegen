package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="LCDP Orders API", contextId="SearchOrderWithUri", url="${upstream.LCDP Orders API:https://api.lecomptoirdespharmacies.fr/v1}", configuration = ClientConfiguration.class)
public interface SearchOrderApiWithUriClient extends SearchOrderApiWithUri {
}
