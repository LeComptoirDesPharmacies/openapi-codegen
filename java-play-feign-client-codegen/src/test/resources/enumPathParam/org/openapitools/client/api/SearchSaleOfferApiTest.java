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
