package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${notification.name:notification}", contextId="${notification.contextId:${notification.name}}", url="${notification.url:https://api.lecomptoirdespharmacies.fr/v1}", configuration = ClientConfiguration.class, path = "/v1")
public interface NotificationApiClient extends NotificationApi {
}
