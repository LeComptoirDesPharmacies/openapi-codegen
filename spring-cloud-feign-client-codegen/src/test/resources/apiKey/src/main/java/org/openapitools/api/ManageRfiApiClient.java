package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${manageRfi.name:manageRfi}", url="${manageRfi.url:https://lecomptoirdespharmacies.fr/api/v1}", configuration = ClientConfiguration.class)
public interface ManageRfiApiClient extends ManageRfiApi {
}
