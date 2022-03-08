package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.model.ProductProscription;
import org.openapitools.client.model.ProductProscriptionCreationParameters;
import org.openapitools.client.model.RestError;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * API tests for ManageProductProscriptionApi
 */
public class ManageProductProscriptionApiTest {

    private ManageProductProscriptionApi api;

    @Before
    public void setup() {
        api = new ApiClient().buildClient(ManageProductProscriptionApi.class);
    }

    
    /**
     * Create a product proscription
     *
     * **! WARNING !** this method can change the status of one or more sales-offers 
     */
    @Test
    public void createProductProscriptionTest() {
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
    public void deleteProductProscriptionTest() {
        Long productId = null;
        Long proscriptionId = null;
        // api.deleteProductProscription(productId, proscriptionId);

        // TODO: test validations
    }

    
}
