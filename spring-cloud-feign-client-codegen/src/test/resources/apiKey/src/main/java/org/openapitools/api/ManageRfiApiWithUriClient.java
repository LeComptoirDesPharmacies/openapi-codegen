package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="LCDP REST API", contextId="ManageRfiWithUri", url="${upstream.LCDP REST API:https://lecomptoirdespharmacies.fr/api/v1}", configuration = ClientConfiguration.class)
public interface ManageRfiApiWithUriClient extends ManageRfiApiWithUri {
}
