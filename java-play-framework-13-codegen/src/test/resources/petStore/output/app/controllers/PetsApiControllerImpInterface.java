package controllers.myModule;

import apimodels.Error;
import apimodels.Pet;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;


@SuppressWarnings("RedundantThrows")
public interface PetsApiControllerImpInterface {
    void createPets();

    List<Pet> listPets(Integer limit);

    Pet showPetById(String petId);

}
