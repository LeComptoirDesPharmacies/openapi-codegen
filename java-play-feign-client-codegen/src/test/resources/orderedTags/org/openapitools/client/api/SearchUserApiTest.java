package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * API tests for SearchUserApi
 */
public class SearchUserApiTest {

    private SearchUserApi api;

    @Before
    public void setup() {
        api = new ApiClient().buildClient(SearchUserApi.class);
    }

    
    /**
     * Retrieve one user
     *
     * 
     */
    @Test
    public void getUserTest() {
        Long userId = null;
        // api.getUser(userId);

        // TODO: test validations
    }

    
}
