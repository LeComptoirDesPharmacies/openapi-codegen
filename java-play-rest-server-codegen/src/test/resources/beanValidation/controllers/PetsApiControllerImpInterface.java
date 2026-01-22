package controllers;

import apimodels.Pet;
import apimodels.PetCreationParameters;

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
    JavaResponse<Pet> createPets(Http.Request request, PetCreationParameters petCreationParameters);

    JavaResponse<List<Pet>> listPets(Http.Request request,  Integer limit);

}
