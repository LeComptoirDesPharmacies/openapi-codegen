package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${notification.name:notificationWithUri}", contextId="${notification.contextId:${notification.name}}", url="${notification.url:https://api.lecomptoirdespharmacies.fr/v1}", configuration = ClientConfiguration.class)
public interface NotificationApiWithUriClient extends NotificationApiWithUri {
}
