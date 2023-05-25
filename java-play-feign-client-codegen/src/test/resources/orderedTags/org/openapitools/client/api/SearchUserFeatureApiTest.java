package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * API tests for SearchUserFeatureApi
 */
class SearchUserFeatureApiTest {

    private SearchUserFeatureApi api;

    @BeforeEach
    public void setup() {
        api = new ApiClient().buildClient(SearchUserFeatureApi.class);
    }

    
    /**
     * Get features relatives to an user
     *
     * 
     */
    @Test
    void getUserFeaturesTest() {
        // api.getUserFeatures();

        // TODO: test validations
    }

    
}
