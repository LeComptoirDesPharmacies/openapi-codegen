package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${notification.name:LCDP REST API}", contextId="${notification.contextId:NotificationWithUri}", url="${notification.url:https://api.lecomptoirdespharmacies.fr/v1}", configuration = ClientConfiguration.class)
public interface NotificationApiWithUriClient extends NotificationApiWithUri {
}
