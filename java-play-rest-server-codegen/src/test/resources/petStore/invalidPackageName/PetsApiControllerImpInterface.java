package invalidPackageName;

import invalidPackageName.Error;
import invalidPackageName.Pet;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import play.libs.Files.TemporaryFile;
import openapitools.JavaResponse;


@SuppressWarnings("RedundantThrows")
public interface PetsApiControllerImpInterface {
    JavaResponse<Void> createPets(Http.Request request);

    JavaResponse<List<Pet>> listPets(Http.Request request, Integer limit);

    JavaResponse<Pet> showPetById(Http.Request request, String petId);

}
