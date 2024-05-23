package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${notification.name:notification}", url="${notification.url:https://lecomptoirdespharmacies.fr/v1}", configuration = ClientConfiguration.class)
public interface NotificationApiClient extends NotificationApi {
}
