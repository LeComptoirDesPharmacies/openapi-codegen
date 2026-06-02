package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${searchSaleOffer.name:searchSaleOfferWithUri}", contextId="${searchSaleOffer.contextId:${searchSaleOffer.name}}", url="${searchSaleOffer.url:https://api.lecomptoirdespharmacies.fr/v1}", configuration = ClientConfiguration.class)
public interface SearchSaleOfferApiWithUriClient extends SearchSaleOfferApiWithUri {
}
