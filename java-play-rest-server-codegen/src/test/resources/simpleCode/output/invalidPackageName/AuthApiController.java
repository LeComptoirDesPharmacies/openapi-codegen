package invalidPackageName;

import invalidPackageName.Credential;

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
import invalidPackageName.impl.AuthApiControllerImp;
import java.io.IOException;
import openapitools.OpenAPIUtils;
import com.fasterxml.jackson.core.type.TypeReference;



@ForwardHeaders
@RestContext(serviceName="LCDP REST API", prefix="/v1")
public class AuthApiController extends Controller {

    private static final AuthApiControllerImpInterface imp = new AuthApiControllerImp();
    private static final ObjectMapper mapper = createObjectMapper();

    private AuthApiController() {
    }

    private static ObjectMapper createObjectMapper() {
      ObjectMapper mapper = new ObjectMapper();
      mapper.registerModule(new JavaTimeModule());
      mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
      return mapper;
    }


    
    @RequestLine("POST /session")
    @Restrict({ @Group(ClientRole.ADMINISTRATOR), @Group(ClientRole.SELLER_BUYER) })
    static public Result login() throws IOException {
        JsonNode nodecredential = request().body().asJson();
        Credential credential;
        if (nodecredential != null) {
            credential = mapper.readValue(nodecredential.toString(), Credential.class);
        } else {
            throw new IllegalArgumentException("'Credential' parameter is required");
        }
        try {
            JavaResponse<String> obj = imp.login(credential);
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

    
    @RequestLine("DELETE /session/:sessionId")
    static public Result logout(Long sessionId)  {
        String valueauthorization = request().getHeader("authorization");
        String authorization;
        if (valueauthorization != null) {
            authorization = valueauthorization;
        } else {
            authorization = null;
        }
        try {
            JavaResponse<Void> obj = imp.logout(sessionId, authorization);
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
}
