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
 * API tests for AuthApi
 */
class AuthApiTest {

    private AuthApi api;

    @BeforeEach
    public void setup() {
        api = new ApiClient().buildClient(AuthApi.class);
    }

    
    /**
     * Delete route
     *
     * 
     */
    @Test
    void deleteRouteTest() {
        // api.deleteRoute();

        // TODO: test validations
    }

    
    /**
     * Get route
     *
     * 
     */
    @Test
    void getRouteTest() {
        // String response = api.getRoute();

        // TODO: test validations
    }

    
    /**
     * Create route
     *
     * 
     */
    @Test
    void postRouteTest() {
        // String response = api.postRoute();

        // TODO: test validations
    }

    
}
