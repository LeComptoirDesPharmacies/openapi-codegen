package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${report.name:report}", contextId="${report.contextId:${report.name}}", url="${upstream.multi content-type demo:http://localhost}", configuration = ClientConfiguration.class, path = "")
public interface ReportApiClient extends ReportApi {
}
