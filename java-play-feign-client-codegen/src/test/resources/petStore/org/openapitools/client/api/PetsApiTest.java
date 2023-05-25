package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.model.Error;
import org.openapitools.client.model.Pet;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * API tests for PetsApi
 */
class PetsApiTest {

    private PetsApi api;

    @BeforeEach
    public void setup() {
        api = new ApiClient().buildClient(PetsApi.class);
    }

    
    /**
     * Create a pet
     *
     * 
     */
    @Test
    void createPetsTest() {
        // api.createPets();

        // TODO: test validations
    }

    
    /**
     * List all pets
     *
     * 
     */
    @Test
    void listPetsTest() {
        Integer limit = null;
        // List<Pet> response = api.listPets(limit);

        // TODO: test validations
    }

    /**
     * List all pets
     *
     * 
     *
     * This tests the overload of the method that uses a Map for query parameters instead of
     * listing them out individually.
     */
    @Test
    void listPetsTestQueryMap() {
        PetsApi.ListPetsQueryParams queryParams = new PetsApi.ListPetsQueryParams()
            .limit(null);
        // List<Pet> response = api.listPets(queryParams);

    // TODO: test validations
    }
    
    /**
     * Info for a specific pet
     *
     * 
     */
    @Test
    void showPetByIdTest() {
        String petId = null;
        // Pet response = api.showPetById(petId);

        // TODO: test validations
    }

    
}
