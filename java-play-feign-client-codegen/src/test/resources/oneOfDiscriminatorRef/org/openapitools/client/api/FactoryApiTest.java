package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.model.AnyFactory;
import org.openapitools.client.model.AnyPayment;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * API tests for FactoryApi
 */
class FactoryApiTest {

    private FactoryApi api;

    @BeforeEach
    public void setup() {
        api = new ApiClient().buildClient(FactoryApi.class);
    }

    
    /**
     * 
     *
     * 
     */
    @Test
    void createFactoryTest() {
        AnyFactory anyFactory = null;
        // AnyPayment response = api.createFactory(anyFactory);

        // TODO: test validations
    }

    
}
