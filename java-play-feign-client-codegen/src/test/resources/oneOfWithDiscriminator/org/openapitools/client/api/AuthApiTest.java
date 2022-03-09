package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.model.AnyAuthenticationCredential;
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
        AnyAuthenticationCredential anyAuthenticationCredential = null;
        // api.login(anyAuthenticationCredential);

        // TODO: test validations
    }

    
}
