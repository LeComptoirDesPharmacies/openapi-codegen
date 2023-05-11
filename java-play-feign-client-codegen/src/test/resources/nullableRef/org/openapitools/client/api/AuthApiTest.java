package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.model.Session;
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
     * 
     *
     * 
     */
    @Test
    void getSessionTest() {
        String sessionId = null;
        // Session response = api.getSession(sessionId);

        // TODO: test validations
    }

    
}
