package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${manageProduct.name:manageProduct}", url="${manageProduct.url:https://www.lcdp.ovh/api/v1}", configuration = ClientConfiguration.class)
public interface ManageProductApiClient extends ManageProductApi {
}
