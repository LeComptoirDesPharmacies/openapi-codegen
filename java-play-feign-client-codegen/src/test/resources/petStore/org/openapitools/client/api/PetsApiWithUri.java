package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;

import org.openapitools.client.model.Error;
import org.openapitools.client.model.Pet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.net.URI;
import utils.RestContext;
import feign.*;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen")
@RestContext(serviceName = "Swagger Petstore", prefix = "/v1")
public interface PetsApiWithUri extends ApiClient.Api {


  /**
   * Create a pet
   * 
   */
  @RequestLine("POST")
  @Headers({
    "Accept: application/json",
  })
  void createPets(URI baseUri);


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
  List<Pet> listPets(URI baseUri, Integer limit);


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
  Pet showPetById(URI baseUri, String petId);

}
