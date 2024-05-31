package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="lcdp-monolith-service:manageProductProscription", contextId="ManageProductProscription", url="${upstream.lcdp-monolith-service:https://www.lcdp.ovh/api/v1}", configuration = ClientConfiguration.class, path = "/api/v1}")
public interface ManageProductProscriptionApiClient extends ManageProductProscriptionApi {
}
