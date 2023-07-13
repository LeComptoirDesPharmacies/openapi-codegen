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
 * API tests for ManageRfiApi
 */
class ManageRfiApiTest {

    private ManageRfiApi api;

    @BeforeEach
    public void setup() {
        api = new ApiClient().buildClient(ManageRfiApi.class);
    }

    
    /**
     * Contact form
     *
     * 
     */
    @Test
    void createRfiTest() {
        // api.createRfi();

        // TODO: test validations
    }

    
}
