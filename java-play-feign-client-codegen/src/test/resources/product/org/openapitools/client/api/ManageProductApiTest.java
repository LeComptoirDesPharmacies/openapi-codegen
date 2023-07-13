package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.model.Product;
import org.openapitools.client.model.ProductCreationOrUpdateParameters;
import org.openapitools.client.model.RestError;
import org.openapitools.client.model.UpdateVidalPackageParameters;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * API tests for ManageProductApi
 */
class ManageProductApiTest {

    private ManageProductApi api;

    @BeforeEach
    public void setup() {
        api = new ApiClient().buildClient(ManageProductApi.class);
    }

    
    /**
     * Create product from product form
     *
     * Required parameters for creation of vidal synchronized product :  - vidalPackageId  Required parameters for creation of product from scratch :  - name  - barcodes  - dci  - laboratoryId  - unitWeight  - vatId  - unitPrice  - typeId 
     */
    @Test
    void createProductTest() {
        ProductCreationOrUpdateParameters productCreationOrUpdateParameters = null;
        // Product response = api.createProduct(productCreationOrUpdateParameters);

        // TODO: test validations
    }

    
    /**
     * Synchronize product against vidal id
     *
     * 
     */
    @Test
    void setProductVidalPackageTest() {
        Long productId = null;
        UpdateVidalPackageParameters updateVidalPackageParameters = null;
        // api.setProductVidalPackage(productId, updateVidalPackageParameters);

        // TODO: test validations
    }

    
    /**
     * Update product from product form
     *
     * Administrator can update every fields (override allowed) Other users can only update the following fields if empty :   - unitWeight   - vat   - unitPrice   - type 
     */
    @Test
    void updateProductTest() {
        Long productId = null;
        ProductCreationOrUpdateParameters productCreationOrUpdateParameters = null;
        // Product response = api.updateProduct(productId, productCreationOrUpdateParameters);

        // TODO: test validations
    }

    
}
