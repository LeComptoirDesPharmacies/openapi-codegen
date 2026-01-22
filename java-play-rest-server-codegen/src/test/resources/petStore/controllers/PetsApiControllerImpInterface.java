package controllers;

import apimodels.Error;
import apimodels.Pet;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import play.libs.Files.TemporaryFile;
import openapitools.JavaResponse;

import javax.validation.constraints.*;
import javax.validation.Valid;

@SuppressWarnings("RedundantThrows")
public interface PetsApiControllerImpInterface {
    JavaResponse<Void> createPets(Http.Request request);

    JavaResponse<List<Pet>> listPets(Http.Request request,  Integer limit);

    JavaResponse<Pet> showPetById(Http.Request request,  @NotNull String petId);

}
