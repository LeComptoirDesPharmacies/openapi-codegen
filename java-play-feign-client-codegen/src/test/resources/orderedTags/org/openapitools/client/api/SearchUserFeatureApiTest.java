package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * API tests for SearchUserFeatureApi
 */
public class SearchUserFeatureApiTest {

    private SearchUserFeatureApi api;

    @Before
    public void setup() {
        api = new ApiClient().buildClient(SearchUserFeatureApi.class);
    }

    
    /**
     * Get features relatives to an user
     *
     * 
     */
    @Test
    public void getUserFeaturesTest() {
        // api.getUserFeatures();

        // TODO: test validations
    }

    
}
