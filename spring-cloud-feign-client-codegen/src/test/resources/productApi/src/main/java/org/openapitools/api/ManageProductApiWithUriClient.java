package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${manageProduct.name:manageProductWithUri}", contextId="${manageProduct.contextId:${manageProduct.name}}", url="${manageProduct.url:https://api.lcdp.ovh/v1}", configuration = ClientConfiguration.class)
public interface ManageProductApiWithUriClient extends ManageProductApiWithUri {
}
