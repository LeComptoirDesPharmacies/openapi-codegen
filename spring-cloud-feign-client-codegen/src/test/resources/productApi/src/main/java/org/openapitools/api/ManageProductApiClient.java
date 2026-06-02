package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${manageProduct.name:manageProduct}", contextId="${manageProduct.contextId:${manageProduct.name}}", url="${upstream.lcdp-monolith-service:https://api.lcdp.ovh/v1}", configuration = ClientConfiguration.class, path = "/v1")
public interface ManageProductApiClient extends ManageProductApi {
}
