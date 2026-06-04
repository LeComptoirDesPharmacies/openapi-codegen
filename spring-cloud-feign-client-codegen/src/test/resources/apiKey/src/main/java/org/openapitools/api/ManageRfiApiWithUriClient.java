package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${manageRfi.name:LCDP REST API}", contextId="${manageRfi.contextId:ManageRfiWithUri}", url="${manageRfi.url:https://api.lecomptoirdespharmacies.fr/v1}", configuration = ClientConfiguration.class)
public interface ManageRfiApiWithUriClient extends ManageRfiApiWithUri {
}
