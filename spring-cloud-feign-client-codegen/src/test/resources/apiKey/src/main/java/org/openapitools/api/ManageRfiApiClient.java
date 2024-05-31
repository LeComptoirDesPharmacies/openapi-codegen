package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="LCDP REST API:manageRfi", contextId="ManageRfi", url="${upstream.LCDP REST API:https://lecomptoirdespharmacies.fr/api/v1}", configuration = ClientConfiguration.class, path = "/api/v1}")
public interface ManageRfiApiClient extends ManageRfiApi {
}
