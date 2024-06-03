package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="LCDP REST API", contextId="notificationWithUri", url="${upstream.LCDP REST API}", configuration = ClientConfiguration.class)
public interface NotificationApiWithUriClient extends NotificationApiWithUri {
}