package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${manageProductProscription.name:manageProductProscription}", url="${manageProductProscription.url:https://www.lcdp.ovh/api/v1}", configuration = ClientConfiguration.class)
public interface ManageProductProscriptionApiClient extends ManageProductProscriptionApi {
}
