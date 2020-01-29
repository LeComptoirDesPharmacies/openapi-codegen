package invalidPackageName;

import invalidPackageName.Error;
import invalidPackageName.Pet;

import openapitools.JavaResponse;
import openapitools.RestException;
import feign.RequestLine;
import play.api.mvc.Codec;
import play.mvc.Controller;
import play.mvc.Result;
import play.mvc.Results;
import play.mvc.Http;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.Objects;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import javax.inject.Inject;
import javax.inject.Singleton;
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
import java.util.stream.Collectors;
import openapitools.OpenAPIUtils;
import com.fasterxml.jackson.core.type.TypeReference;



@ForwardHeaders
public class PetsApiController extends Controller {

    /** Same default static as play.mvc.Results **/
    static String utf8 = "utf-8";
    static int defaultChunkSize = 1024 * 8;

    private final PetsApiControllerImpInterface imp;
    private final ObjectMapper mapper;

    @Inject
    private PetsApiController(PetsApiControllerImp imp) {
        this.imp = imp;
        mapper = createObjectMapper();
    }

    private static ObjectMapper createObjectMapper() {
      ObjectMapper mapper = new ObjectMapper();
      mapper.registerModule(new JavaTimeModule());
      mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
      return mapper;
    }


    
    public Result createPets()  {
        try {
            JavaResponse<Void> obj = imp.createPets();
            return Results.status(obj.getStatus());
        }
        catch (RestException restException) {
            if (Objects.isNull(restException.getRestError()))
            {
                return Results.status(restException.getStatus());
            }
            else
            {
                JsonNode result = mapper.valueToTree(restException.getRestError());
                return Results.status(restException.getStatus(), result, utf8);
            }
        }
    }

    
    public Result listPets()  {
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
            return Results.status(obj.getStatus(), result, utf8);
        }
        catch (RestException restException) {
            if (Objects.isNull(restException.getRestError()))
            {
                return Results.status(restException.getStatus());
            }
            else
            {
                JsonNode result = mapper.valueToTree(restException.getRestError());
                return Results.status(restException.getStatus(), result, utf8);
            }
        }
    }

    
    public Result showPetById(String petId)  {
        try {
            JavaResponse<Pet> obj = imp.showPetById(petId);
            JsonNode result = mapper.valueToTree(obj.getContent());
            return Results.status(obj.getStatus(), result, utf8);
        }
        catch (RestException restException) {
            if (Objects.isNull(restException.getRestError()))
            {
                return Results.status(restException.getStatus());
            }
            else
            {
                JsonNode result = mapper.valueToTree(restException.getRestError());
                return Results.status(restException.getStatus(), result, utf8);
            }
        }
    }
}
