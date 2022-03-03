package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.model.ProductSecondaryType;
import org.openapitools.client.model.ProductType;
import org.openapitools.client.model.RestError;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * API tests for SearchProductMetadataApi
 */
public class SearchProductMetadataApiTest {

    private SearchProductMetadataApi api;

    @Before
    public void setup() {
        api = new ApiClient().buildClient(SearchProductMetadataApi.class);
    }

    
    /**
     * Get product secondary types
     *
     * 
     */
    @Test
    public void getProductSecondaryTypesTest() {
        // List<ProductSecondaryType> response = api.getProductSecondaryTypes();

        // TODO: test validations
    }

    
    /**
     * Get product types
     *
     * 
     */
    @Test
    public void getProductTypesTest() {
        // List<ProductType> response = api.getProductTypes();

        // TODO: test validations
    }

    
}
