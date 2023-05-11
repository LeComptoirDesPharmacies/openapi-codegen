package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.model.Credential;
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
     * Create a new session
     *
     * 
     */
    @Test
    void loginTest() {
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
    void logoutTest() {
        Long sessionId = null;
        String authorization = null;
        // api.logout(sessionId, authorization);

        // TODO: test validations
    }

    
}
