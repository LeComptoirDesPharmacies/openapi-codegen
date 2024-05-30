package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${manageProductImage.name:manageProductImage}", url="${manageProductImage.url:https://www.lcdp.ovh/api/v1}", configuration = ClientConfiguration.class)
public interface ManageProductImageApiClient extends ManageProductImageApi {
}
