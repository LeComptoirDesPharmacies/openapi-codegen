package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;

import org.openapitools.client.model.Error;
import org.openapitools.client.model.Pet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import utils.RestContext;
import feign.*;


@RestContext(serviceName = "Swagger Petstore", prefix = "/v1")
public interface PetsApi extends ApiClient.Api {


  /**
   * Create a pet
   * 
   */
  @RequestLine("POST /pets")
  @Headers({
    "Accept: application/json",
  })
  void createPets();

  /**
   * List all pets
   * 
   * @param limit How many items to return at one time (max 100) (optional)
   * @return List&lt;Pet&gt;
   */
  @RequestLine("GET /pets?limit={limit}")
  @Headers({
    "Accept: application/json",
  })
  List<Pet> listPets(@Param("limit") Integer limit);

  /**
   * List all pets
   * 
   * Note, this is equivalent to the other <code>listPets</code> method,
   * but with the query parameters collected into a single Map parameter. This
   * is convenient for services with optional query parameters, especially when
   * used with the {@link ListPetsQueryParams} class that allows for
   * building up this map in a fluent style.
   * @param queryParams Map of query parameters as name-value pairs
   *   <p>The following elements may be specified in the query map:</p>
   *   <ul>
   *   <li>limit - How many items to return at one time (max 100) (optional)</li>
   *   </ul>
   * @return List&lt;Pet&gt;
   */
  @RequestLine("GET /pets?limit={limit}")
  @Headers({
  "Accept: application/json",
  })
  List<Pet> listPets(@QueryMap(encoded=true) Map<String, Object> queryParams);

  /**
   * A convenience class for generating query parameters for the
   * <code>listPets</code> method in a fluent style.
   */
  public static class ListPetsQueryParams extends HashMap<String, Object> {
    public ListPetsQueryParams limit(final Integer value) {
      put("limit", EncodingUtils.encode(value));
      return this;
    }
  }

  /**
   * Info for a specific pet
   * 
   * @param petId The id of the pet to retrieve (required)
   * @return Pet
   */
  @RequestLine("GET /pets/{petId}")
  @Headers({
    "Accept: application/json",
  })
  Pet showPetById(@Param("petId") String petId);
}
