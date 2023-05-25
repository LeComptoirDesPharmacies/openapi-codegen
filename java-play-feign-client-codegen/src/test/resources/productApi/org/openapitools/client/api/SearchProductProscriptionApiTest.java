package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.model.PaginatedProductProscriptions;
import org.openapitools.client.model.RestError;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * API tests for SearchProductProscriptionApi
 */
class SearchProductProscriptionApiTest {

    private SearchProductProscriptionApi api;

    @BeforeEach
    public void setup() {
        api = new ApiClient().buildClient(SearchProductProscriptionApi.class);
    }

    
    /**
     * Get product proscriptions
     *
     * 
     */
    @Test
    void getProductProscriptionsTest() {
        Long productId = null;
        String orderBy = null;
        Integer p = null;
        Integer pp = null;
        // PaginatedProductProscriptions response = api.getProductProscriptions(productId, orderBy, p, pp);

        // TODO: test validations
    }

    /**
     * Get product proscriptions
     *
     * 
     *
     * This tests the overload of the method that uses a Map for query parameters instead of
     * listing them out individually.
     */
    @Test
    void getProductProscriptionsTestQueryMap() {
        Long productId = null;
        SearchProductProscriptionApi.GetProductProscriptionsQueryParams queryParams = new SearchProductProscriptionApi.GetProductProscriptionsQueryParams()
            .orderBy(null)
            .p(null)
            .pp(null);
        // PaginatedProductProscriptions response = api.getProductProscriptions(productId, queryParams);

    // TODO: test validations
    }
    
}
