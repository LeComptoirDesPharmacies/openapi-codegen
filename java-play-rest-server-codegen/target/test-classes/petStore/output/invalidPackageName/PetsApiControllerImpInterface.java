package invalidPackageName;

import invalidPackageName.Error;
import invalidPackageName.Pet;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import openapitools.JavaResponse;


@SuppressWarnings("RedundantThrows")
public interface PetsApiControllerImpInterface {
    JavaResponse<Void> createPets();

    JavaResponse<List<Pet>> listPets(Integer limit);

    JavaResponse<Pet> showPetById(String petId);

}
