package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="LCDP REST API:searchSaleOffer", contextId="SearchSaleOffer", url="${upstream.LCDP REST API:https://lecomptoirdespharmacies.fr/v1}", configuration = ClientConfiguration.class, path = "/v1}")
public interface SearchSaleOfferApiClient extends SearchSaleOfferApi {
}
