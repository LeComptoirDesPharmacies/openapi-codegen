package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="LCDP REST API", contextId="SearchSaleOffer", url="${upstream.LCDP REST API}", configuration = ClientConfiguration.class, path = "/api/v1")
public interface SearchSaleOfferApiClient extends SearchSaleOfferApi {
}