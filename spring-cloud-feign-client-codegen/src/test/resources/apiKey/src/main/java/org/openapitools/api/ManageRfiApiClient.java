package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${manageRfi.name:manageRfi}", contextId="${manageRfi.contextId:${manageRfi.name}}", url="${upstream.LCDP REST API:https://api.lecomptoirdespharmacies.fr/v1}", configuration = ClientConfiguration.class, path = "/v1")
public interface ManageRfiApiClient extends ManageRfiApi {
}
