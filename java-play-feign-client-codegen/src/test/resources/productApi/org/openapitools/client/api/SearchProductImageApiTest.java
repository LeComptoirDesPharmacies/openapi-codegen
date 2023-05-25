package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.model.Image;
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
 * API tests for SearchProductImageApi
 */
class SearchProductImageApiTest {

    private SearchProductImageApi api;

    @BeforeEach
    public void setup() {
        api = new ApiClient().buildClient(SearchProductImageApi.class);
    }

    
    /**
     * Return product&#39;s images
     *
     * 
     */
    @Test
    void getProductImageTest() {
        Long productId = null;
        Long imageId = null;
        // Image response = api.getProductImage(productId, imageId);

        // TODO: test validations
    }

    
    /**
     * Return product&#39;s images
     *
     * 
     */
    @Test
    void getProductImagesTest() {
        Long productId = null;
        // List<Image> response = api.getProductImages(productId);

        // TODO: test validations
    }

    
}
