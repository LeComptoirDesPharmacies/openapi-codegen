package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${manageProductProscription.name:manageProductProscription}", contextId="${manageProductProscription.contextId:${manageProductProscription.name}}", url="${manageProductProscription.url:https://api.lcdp.ovh/v1}", configuration = ClientConfiguration.class, path = "/v1")
public interface ManageProductProscriptionApiClient extends ManageProductProscriptionApi {
}
