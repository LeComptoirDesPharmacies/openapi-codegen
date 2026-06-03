package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${manageProductProscription.name:manageProductProscriptionWithUri}", contextId="${manageProductProscription.contextId:${manageProductProscription.name}}", url="${manageProductProscription.url:https://api.lcdp.ovh/v1}", configuration = ClientConfiguration.class)
public interface ManageProductProscriptionApiWithUriClient extends ManageProductProscriptionApiWithUri {
}
