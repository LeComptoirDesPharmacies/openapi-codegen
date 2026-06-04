package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${manageProductProscription.name:lcdp-monolith-service}", contextId="${manageProductProscription.contextId:ManageProductProscriptionWithUri}", url="${manageProductProscription.url:https://api.lcdp.ovh/v1}", configuration = ClientConfiguration.class)
public interface ManageProductProscriptionApiWithUriClient extends ManageProductProscriptionApiWithUri {
}
