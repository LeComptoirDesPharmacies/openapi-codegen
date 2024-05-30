package org.openapitools.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.openapitools.configuration.ClientConfiguration;

@FeignClient(name="${searchSaleOffer.name:searchSaleOffer}", url="${searchSaleOffer.url:https://lecomptoirdespharmacies.fr/v1}", configuration = ClientConfiguration.class)
public interface SearchSaleOfferApiClient extends SearchSaleOfferApi {
}
