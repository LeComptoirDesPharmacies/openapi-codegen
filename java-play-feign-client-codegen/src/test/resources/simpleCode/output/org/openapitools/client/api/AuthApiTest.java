package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.model.Credential;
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
     * Create a new session
     *
     * 
     */
    @Test
    public void loginTest() {
        Credential credential = null;
        // String response = api.login(credential);

        // TODO: test validations
    }

    
    /**
     * Delete an existing session
     *
     * 
     */
    @Test
    public void logoutTest() {
        Long sessionId = null;
        String authorization = null;
        // api.logout(sessionId, authorization);

        // TODO: test validations
    }

    
}
