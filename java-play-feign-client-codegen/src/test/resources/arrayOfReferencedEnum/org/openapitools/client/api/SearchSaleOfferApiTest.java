package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.model.SaleOfferStatus;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * API tests for SearchSaleOfferApi
 */
class SearchSaleOfferApiTest {

    private SearchSaleOfferApi api;

    @BeforeEach
    public void setup() {
        api = new ApiClient().buildClient(SearchSaleOfferApi.class);
    }

    
    /**
     * Search sale offers
     *
     * 
     */
    @Test
    void getSaleOffersTest() {
        List<SaleOfferStatus> stEq = null;
        // String response = api.getSaleOffers(stEq);

        // TODO: test validations
    }

    /**
     * Search sale offers
     *
     * 
     *
     * This tests the overload of the method that uses a Map for query parameters instead of
     * listing them out individually.
     */
    @Test
    void getSaleOffersTestQueryMap() {
        SearchSaleOfferApi.GetSaleOffersQueryParams queryParams = new SearchSaleOfferApi.GetSaleOffersQueryParams()
            .stEq(null);
        // String response = api.getSaleOffers(queryParams);

    // TODO: test validations
    }
    
    /**
     * Search sale offers by status
     *
     * 
     */
    @Test
    void getSaleOffersByStatusTest() {
        SaleOfferStatus saleOfferStatus = null;
        // api.getSaleOffersByStatus(saleOfferStatus);

        // TODO: test validations
    }

    
}
