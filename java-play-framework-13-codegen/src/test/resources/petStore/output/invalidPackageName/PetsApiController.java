package invalidPackageName;

import invalidPackageName.Error;
import invalidPackageName.Pet;

import play.mvc.Controller;
import play.mvc.Result;
import play.mvc.Http;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import java.io.File;
import be.objectify.deadbolt.java.actions.Restrict;
import be.objectify.deadbolt.java.actions.Group;
import helpers.ClientRole;
import invalidPackageName.impl.PetsApiControllerImp;
import java.io.IOException;
import openapitools.OpenAPIUtils;
import com.fasterxml.jackson.core.type.TypeReference;



public class PetsApiController extends Controller {

    private static final PetsApiControllerImpInterface imp = new PetsApiControllerImp();
    private static final ObjectMapper mapper = new ObjectMapper();

    private PetsApiController() {
    }


    
    static public Result createPets()  {
        imp.createPets();
        return ok();
    }

    
    static public Result listPets()  {
        String valuelimit = request().getQueryString("limit");
        Integer limit;
        if (valuelimit != null) {
            limit = Integer.parseInt(valuelimit);
        } else {
            limit = null;
        }
        List<Pet> obj = imp.listPets(limit);
        JsonNode result = mapper.valueToTree(obj);
        return ok(result);
    }

    
    static public Result showPetById(String petId)  {
        Pet obj = imp.showPetById(petId);
        JsonNode result = mapper.valueToTree(obj);
        return ok(result);
    }
}
