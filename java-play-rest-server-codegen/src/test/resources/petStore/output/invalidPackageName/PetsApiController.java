package invalidPackageName;

import invalidPackageName.Error;
import invalidPackageName.Pet;

import openapitools.JavaResponse;
import openapitools.RestException;
import feign.RequestLine;
import play.api.mvc.Codec;
import play.mvc.Controller;
import play.mvc.Result;
import play.mvc.Http;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.Objects;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.databind.SerializationFeature;
import java.io.File;
import be.objectify.deadbolt.java.actions.Restrict;
import be.objectify.deadbolt.java.actions.Group;
import helpers.ClientRole;
import actions.ForwardHeaders;
import utils.RestContext;
import invalidPackageName.impl.PetsApiControllerImp;
import java.io.IOException;
import openapitools.OpenAPIUtils;
import com.fasterxml.jackson.core.type.TypeReference;



@ForwardHeaders
@RestContext(serviceName="Swagger Petstore", prefix="/v1")
public class PetsApiController extends Controller {

    private static final PetsApiControllerImpInterface imp = new PetsApiControllerImp();
    private static final ObjectMapper mapper = createObjectMapper();

    private PetsApiController() {
    }

    private static ObjectMapper createObjectMapper() {
      ObjectMapper mapper = new ObjectMapper();
      mapper.registerModule(new JavaTimeModule());
      mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
      return mapper;
    }


    
    @RequestLine("POST /pets")
    static public Result createPets()  {
        try {
            JavaResponse<Void> obj = imp.createPets();
            return new Status(obj.getStatus());
        }
        catch (RestException restException) {
            if (Objects.isNull(restException.getRestError()))
            {
                return new Status(restException.getStatus());
            }
            else
            {
                JsonNode result = mapper.valueToTree(restException.getRestError());
                return new Status(restException.getStatus(), result, Codec.javaSupported("utf-8"));
            }
        }
    }

    
    @RequestLine("GET /pets?limit={limit}")
    static public Result listPets()  {
        String valuelimit = request().getQueryString("limit");
        Integer limit;
        if (valuelimit != null) {
            limit = Integer.parseInt(valuelimit);
        } else {
            limit = null;
        }
        try {
            JavaResponse<List<Pet>> obj = imp.listPets(limit);
            JsonNode result = mapper.valueToTree(obj.getContent());
            return new Status(obj.getStatus(), result, Codec.javaSupported("utf-8"));
        }
        catch (RestException restException) {
            if (Objects.isNull(restException.getRestError()))
            {
                return new Status(restException.getStatus());
            }
            else
            {
                JsonNode result = mapper.valueToTree(restException.getRestError());
                return new Status(restException.getStatus(), result, Codec.javaSupported("utf-8"));
            }
        }
    }

    
    @RequestLine("GET /pets/:petId")
    static public Result showPetById(String petId)  {
        try {
            JavaResponse<Pet> obj = imp.showPetById(petId);
            JsonNode result = mapper.valueToTree(obj.getContent());
            return new Status(obj.getStatus(), result, Codec.javaSupported("utf-8"));
        }
        catch (RestException restException) {
            if (Objects.isNull(restException.getRestError()))
            {
                return new Status(restException.getStatus());
            }
            else
            {
                JsonNode result = mapper.valueToTree(restException.getRestError());
                return new Status(restException.getStatus(), result, Codec.javaSupported("utf-8"));
            }
        }
    }
}
