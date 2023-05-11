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
 * API tests for SearchUserApi
 */
class SearchUserApiTest {

    private SearchUserApi api;

    @BeforeEach
    public void setup() {
        api = new ApiClient().buildClient(SearchUserApi.class);
    }

    
    /**
     * Retrieve one user
     *
     * 
     */
    @Test
    void getUserTest() {
        Long userId = null;
        // api.getUser(userId);

        // TODO: test validations
    }

    
}
