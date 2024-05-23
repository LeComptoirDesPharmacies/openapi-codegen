package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="LCDP REST API", contextId="usersWithUri", url="${upstream.LCDP REST API}", configuration = ClientConfiguration.class)
public interface UsersApiWithUriClient extends UsersApiWithUri {
}