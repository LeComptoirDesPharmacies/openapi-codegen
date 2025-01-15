package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;
import org.openapitools.client.model.ApiResponse;

import org.openapitools.client.model.Error;
import org.openapitools.client.model.Pet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.net.URI;
import feign.*;
import org.springframework.web.bind.annotation.RequestHeader;
import utils.RestContext;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen")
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

  @RequestLine("POST /pets")
  @Headers({
    "Accept: application/json",
  })
  void createPetsWithAuth( @RequestHeader("Authorization") String authorization);


  /**
   * Create a pet
   * Similar to <code>createPets</code> but it also returns the http response headers .
   * 
   */
  @RequestLine("POST /pets")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> createPetsWithHttpInfo();

  @RequestLine("POST /pets")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> createPetsWithHttpInfoWithAuth( @RequestHeader("Authorization") String authorization);


  /**
   * Create a pet
   * 
   */
  @RequestLine("POST")
  @Headers({
    "Accept: application/json",
  })
  void createPetsBaseURI(@Param("baseUri") URI baseUri);

  @RequestLine("POST")
  @Headers({
    "Accept: application/json",
  })
  void createPetsBaseURIWithAuth(@Param("baseUri") URI baseUri, @RequestHeader("Authorization") String authorization);

  /**
   * Create a pet
   * 
   */
  @RequestLine("POST")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> createPetsBaseURIWithHttpInfo(@Param("baseUri") URI baseUri);

  @RequestLine("POST")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Void> createPetsBaseURIWithHttpInfoWithAuth(@Param("baseUri") URI baseUri, @RequestHeader("Authorization") String authorization);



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

  @RequestLine("GET /pets?limit={limit}")
  @Headers({
    "Accept: application/json",
  })
  List<Pet> listPetsWithAuth(@Param("limit") Integer limit,  @RequestHeader("Authorization") String authorization);


  /**
   * List all pets
   * Similar to <code>listPets</code> but it also returns the http response headers .
   * 
   * @param limit How many items to return at one time (max 100) (optional)
   * @return A ApiResponse that wraps the response boyd and the http headers.
   */
  @RequestLine("GET /pets?limit={limit}")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<List<Pet>> listPetsWithHttpInfo(@Param("limit") Integer limit);

  @RequestLine("GET /pets?limit={limit}")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<List<Pet>> listPetsWithHttpInfoWithAuth(@Param("limit") Integer limit,  @RequestHeader("Authorization") String authorization);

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
  List<Pet> listPets(@QueryMap(encoded=true) ListPetsQueryParams queryParams);

  @RequestLine("GET /pets?limit={limit}")
  @Headers({
  "Accept: application/json",
  })
  List<Pet> listPetsWithAuth(@QueryMap(encoded=true) ListPetsQueryParams queryParams, @RequestHeader("Authorization") String authorization);

  /**
  * List all pets
  * 
  * Note, this is equivalent to the other <code>listPets</code> that receives the query parameters as a map,
  * but this one also exposes the Http response headers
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
   ApiResponse<List<Pet>> listPetsWithHttpInfo(@QueryMap(encoded=true) ListPetsQueryParams queryParams);

      @RequestLine("GET /pets?limit={limit}")
      @Headers({
    "Accept: application/json",
      })
   ApiResponse<List<Pet>> listPetsWithHttpInfoWithAuth(@QueryMap(encoded=true) ListPetsQueryParams queryParams, @RequestHeader("Authorization") String authorization);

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
   * List all pets
   * 
   * @param limit How many items to return at one time (max 100) (optional)
   * @return List&lt;Pet&gt;
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  List<Pet> listPetsBaseURI(@Param("baseUri") URI baseUri,@Param("limit") Integer limit);

  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  List<Pet> listPetsBaseURIWithAuth(@Param("baseUri") URI baseUri,@Param("limit") Integer limit, @RequestHeader("Authorization") String authorization);

  /**
   * List all pets
   * 
   * @param limit How many items to return at one time (max 100) (optional)
   * @return List&lt;Pet&gt;
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<List<Pet>> listPetsBaseURIWithHttpInfo(@Param("baseUri") URI baseUri,@Param("limit") Integer limit);

  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<List<Pet>> listPetsBaseURIWithHttpInfoWithAuth(@Param("baseUri") URI baseUri,@Param("limit") Integer limit, @RequestHeader("Authorization") String authorization);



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

  @RequestLine("GET /pets/{petId}")
  @Headers({
    "Accept: application/json",
  })
  Pet showPetByIdWithAuth(@Param("petId") String petId,  @RequestHeader("Authorization") String authorization);


  /**
   * Info for a specific pet
   * Similar to <code>showPetById</code> but it also returns the http response headers .
   * 
   * @param petId The id of the pet to retrieve (required)
   * @return A ApiResponse that wraps the response boyd and the http headers.
   */
  @RequestLine("GET /pets/{petId}")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Pet> showPetByIdWithHttpInfo(@Param("petId") String petId);

  @RequestLine("GET /pets/{petId}")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Pet> showPetByIdWithHttpInfoWithAuth(@Param("petId") String petId,  @RequestHeader("Authorization") String authorization);


  /**
   * Info for a specific pet
   * 
   * @param petId The id of the pet to retrieve (required)
   * @return Pet
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  Pet showPetByIdBaseURI(@Param("baseUri") URI baseUri,@Param("petId") String petId);

  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  Pet showPetByIdBaseURIWithAuth(@Param("baseUri") URI baseUri,@Param("petId") String petId, @RequestHeader("Authorization") String authorization);

  /**
   * Info for a specific pet
   * 
   * @param petId The id of the pet to retrieve (required)
   * @return Pet
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Pet> showPetByIdBaseURIWithHttpInfo(@Param("baseUri") URI baseUri,@Param("petId") String petId);

  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  ApiResponse<Pet> showPetByIdBaseURIWithHttpInfoWithAuth(@Param("baseUri") URI baseUri,@Param("petId") String petId, @RequestHeader("Authorization") String authorization);


}
