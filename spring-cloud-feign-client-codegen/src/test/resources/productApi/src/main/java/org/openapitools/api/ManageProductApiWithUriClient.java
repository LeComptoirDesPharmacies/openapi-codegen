package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${manageProduct.name:lcdp-monolith-service}", contextId="${manageProduct.contextId:ManageProductWithUri}", url="${manageProduct.url:https://api.lcdp.ovh/v1}", configuration = ClientConfiguration.class)
public interface ManageProductApiWithUriClient extends ManageProductApiWithUri {
}
