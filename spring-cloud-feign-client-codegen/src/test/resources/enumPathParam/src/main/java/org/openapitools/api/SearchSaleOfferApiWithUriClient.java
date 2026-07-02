package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${searchSaleOffer.name:LCDP REST API}", contextId="${searchSaleOffer.contextId:SearchSaleOfferWithUri}", url="${searchSaleOffer.url:https://api.lecomptoirdespharmacies.fr/v1}", configuration = ClientConfiguration.class)
public interface SearchSaleOfferApiWithUriClient extends SearchSaleOfferApiWithUri {
}
