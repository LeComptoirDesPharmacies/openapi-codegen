package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.model.Session;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * API tests for AuthApi
 */
public class AuthApiTest {

    private AuthApi api;

    @Before
    public void setup() {
        api = new ApiClient().buildClient(AuthApi.class);
    }

    
    /**
     * 
     *
     * 
     */
    @Test
    public void getSessionTest() {
        String sessionId = null;
        // Session response = api.getSession(sessionId);

        // TODO: test validations
    }

    
}
