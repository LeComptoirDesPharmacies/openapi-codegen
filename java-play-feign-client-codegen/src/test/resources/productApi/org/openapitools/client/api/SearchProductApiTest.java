package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.model.PaginatedProducts;
import org.openapitools.client.model.Product;
import org.openapitools.client.model.ProductStatus;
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
 * API tests for SearchProductApi
 */
class SearchProductApiTest {

    private SearchProductApi api;

    @BeforeEach
    public void setup() {
        api = new ApiClient().buildClient(SearchProductApi.class);
    }

    
    /**
     * Retrieve a product with ID
     *
     * 
     */
    @Test
    void getProductTest() {
        Long productId = null;
        // Product response = api.getProduct(productId);

        // TODO: test validations
    }

    
    /**
     * Search for products with his name or status
     *
     * 
     */
    @Test
    void getProductsTest() {
        String q = null;
        Long vidalPackageEq = null;
        List<ProductStatus> stEq = null;
        String ptEq = null;
        String sptEq = null;
        List<Long> labEq = null;
        Integer sWaitingSaleOfferCountGte = null;
        String orderBy = null;
        Integer p = null;
        Integer pp = null;
        // PaginatedProducts response = api.getProducts(q, vidalPackageEq, stEq, ptEq, sptEq, labEq, sWaitingSaleOfferCountGte, orderBy, p, pp);

        // TODO: test validations
    }

    /**
     * Search for products with his name or status
     *
     * 
     *
     * This tests the overload of the method that uses a Map for query parameters instead of
     * listing them out individually.
     */
    @Test
    void getProductsTestQueryMap() {
        SearchProductApi.GetProductsQueryParams queryParams = new SearchProductApi.GetProductsQueryParams()
            .q(null)
            .vidalPackageEq(null)
            .stEq(null)
            .ptEq(null)
            .sptEq(null)
            .labEq(null)
            .sWaitingSaleOfferCountGte(null)
            .orderBy(null)
            .p(null)
            .pp(null);
        // PaginatedProducts response = api.getProducts(queryParams);

    // TODO: test validations
    }
    
    /**
     * Test generation without bearer
     *
     * 
     */
    @Test
    void testFreeAccessTest() {
        // api.testFreeAccess();

        // TODO: test validations
    }

    
}
