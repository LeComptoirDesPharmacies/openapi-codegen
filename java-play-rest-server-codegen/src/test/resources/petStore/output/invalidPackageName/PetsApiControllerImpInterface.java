package invalidPackageName;

import invalidPackageName.Error;
import invalidPackageName.Pet;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import controllers.JavaResponse;



@SuppressWarnings("RedundantThrows")
public interface PetsApiControllerImpInterface {
    JavaResponse createPets();

    JavaResponse listPets(Integer limit);

    JavaResponse showPetById(String petId);

}
