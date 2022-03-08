package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import java.io.File;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * API tests for ManageProductImageApi
 */
public class ManageProductImageApiTest {

    private ManageProductImageApi api;

    @Before
    public void setup() {
        api = new ApiClient().buildClient(ManageProductImageApi.class);
    }

    
    /**
     * Upload one or more images
     *
     * 
     */
    @Test
    public void createProductImageTest() {
        Long productId = null;
        List<File> images = null;
        // api.createProductImage(productId, images);

        // TODO: test validations
    }

    
    /**
     * Remove product&#39;s image
     *
     * 
     */
    @Test
    public void deleteProductImageTest() {
        Long productId = null;
        Long imageId = null;
        // api.deleteProductImage(productId, imageId);

        // TODO: test validations
    }

    
}
