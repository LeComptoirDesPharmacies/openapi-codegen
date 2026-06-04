package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${manageProductImage.name:lcdp-monolith-service}", contextId="${manageProductImage.contextId:ManageProductImage}", url="${upstream.lcdp-monolith-service:https://api.lcdp.ovh/v1}", configuration = ClientConfiguration.class, path = "/v1")
public interface ManageProductImageApiClient extends ManageProductImageApi {
}
