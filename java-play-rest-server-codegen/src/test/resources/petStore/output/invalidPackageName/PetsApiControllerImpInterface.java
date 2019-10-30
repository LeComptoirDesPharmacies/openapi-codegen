package invalidPackageName;

import invalidPackageName.Error;
import invalidPackageName.Pet;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import play.mvc.Result;



@SuppressWarnings("RedundantThrows")
public interface PetsApiControllerImpInterface {
    Result createPets();

    Result listPets(Integer limit);

    Result showPetById(String petId);

}
