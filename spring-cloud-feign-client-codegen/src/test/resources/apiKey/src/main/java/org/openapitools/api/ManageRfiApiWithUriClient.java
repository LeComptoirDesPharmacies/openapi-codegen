package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${manageRfi.name:manageRfiWithUri}", contextId="${manageRfi.contextId:${manageRfi.name}}", url="${manageRfi.url:https://api.lecomptoirdespharmacies.fr/v1}", configuration = ClientConfiguration.class)
public interface ManageRfiApiWithUriClient extends ManageRfiApiWithUri {
}
