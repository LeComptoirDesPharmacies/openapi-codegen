package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${manageProductImage.name:manageProductImageWithUri}", contextId="${manageProductImage.contextId:${manageProductImage.name}}", url="${manageProductImage.url:https://api.lcdp.ovh/v1}", configuration = ClientConfiguration.class)
public interface ManageProductImageApiWithUriClient extends ManageProductImageApiWithUri {
}
