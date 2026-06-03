package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${report.name:reportWithUri}", contextId="${report.contextId:${report.name}}", url="${report.url:http://localhost}", configuration = ClientConfiguration.class)
public interface ReportApiWithUriClient extends ReportApiWithUri {
}
