package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.model.SaleOfferStatus;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * API tests for SearchSaleOfferApi
 */
public class SearchSaleOfferApiTest {

    private SearchSaleOfferApi api;

    @Before
    public void setup() {
        api = new ApiClient().buildClient(SearchSaleOfferApi.class);
    }

    
    /**
     * Search sale offers by status
     *
     * 
     */
    @Test
    public void getSaleOffersByStatusTest() {
        SaleOfferStatus saleOfferStatus = null;
        // api.getSaleOffersByStatus(saleOfferStatus);

        // TODO: test validations
    }

    
}
