package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${searchSaleOffer.name:searchSaleOffer}", contextId="${searchSaleOffer.contextId:${searchSaleOffer.name}}", url="${searchSaleOffer.url:https://api.lecomptoirdespharmacies.fr/v1}", configuration = ClientConfiguration.class, path = "/v1")
public interface SearchSaleOfferApiClient extends SearchSaleOfferApi {
}
