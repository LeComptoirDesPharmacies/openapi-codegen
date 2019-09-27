package invalidPackageName;

import invalidPackageName.Credential;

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
import invalidPackageName.impl.AuthApiControllerImp;
import java.io.IOException;
import openapitools.OpenAPIUtils;
import com.fasterxml.jackson.core.type.TypeReference;



public class AuthApiController extends Controller {

    private static final AuthApiControllerImpInterface imp = new AuthApiControllerImp();
    private static final ObjectMapper mapper = new ObjectMapper();

    private AuthApiController() {
    }


    
    @Restrict({@Group(ClientRole.ADMINISTRATOR),})
    static public Result login() throws IOException {
        JsonNode nodecredential = request().body().asJson();
        Credential credential;
        if (nodecredential != null) {
            credential = mapper.readValue(nodecredential.toString(), Credential.class);
        } else {
            throw new IllegalArgumentException("'Credential' parameter is required");
        }
        String obj = imp.login(credential);
        JsonNode result = mapper.valueToTree(obj);
        return ok(result);
    }

    
    static public Result logout(Long sessionId)  {
        String valueauthorization = request().getHeader("authorization");
        String authorization;
        if (valueauthorization != null) {
            authorization = valueauthorization;
        } else {
            authorization = null;
        }
        imp.logout(sessionId, authorization);
        return ok();
    }
}
