package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.model.ProductProscription;
import org.openapitools.client.model.ProductProscriptionCreationParameters;
import org.openapitools.client.model.RestError;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * API tests for ManageProductProscriptionApi
 */
class ManageProductProscriptionApiTest {

    private ManageProductProscriptionApi api;

    @BeforeEach
    public void setup() {
        api = new ApiClient().buildClient(ManageProductProscriptionApi.class);
    }

    
    /**
     * Create a product proscription
     *
     * **! WARNING !** this method can change the status of one or more sales-offers 
     */
    @Test
    void createProductProscriptionTest() {
        Long productId = null;
        ProductProscriptionCreationParameters productProscriptionCreationParameters = null;
        // ProductProscription response = api.createProductProscription(productId, productProscriptionCreationParameters);

        // TODO: test validations
    }

    
    /**
     * Delete this product proscription
     *
     * 
     */
    @Test
    void deleteProductProscriptionTest() {
        Long productId = null;
        Long proscriptionId = null;
        // api.deleteProductProscription(productId, proscriptionId);

        // TODO: test validations
    }

    
}
