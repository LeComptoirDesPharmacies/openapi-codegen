package invalidPackageName;

import invalidPackageName.NotificationSending;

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
import invalidPackageName.impl.NotificationApiControllerImp;
import java.io.IOException;
import java.util.stream.Collectors;
import openapitools.OpenAPIUtils;
import com.fasterxml.jackson.core.type.TypeReference;



@ForwardHeaders
public class NotificationApiController extends Controller {

    /** Same default static as play.mvc.Results **/
    static Codec utf8 = Codec.javaSupported("utf-8");
    static int defaultChunkSize = 1024 * 8;

    private static final NotificationApiControllerImpInterface imp = new NotificationApiControllerImp();
    private static final ObjectMapper mapper = createObjectMapper();

    private NotificationApiController() {
    }

    private static ObjectMapper createObjectMapper() {
      ObjectMapper mapper = new ObjectMapper();
      mapper.registerModule(new JavaTimeModule());
      mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
      return mapper;
    }


    
    static public Result getNotifications()  {
        String valuenumber = request().getQueryString("number");
        Long number;
        if (valuenumber != null) {
            number = Long.parseLong(valuenumber);
        } else {
            number = null;
        }
        String valuepage = request().getQueryString("page");
        Long page;
        if (valuepage != null) {
            page = Long.parseLong(valuepage);
        } else {
            page = null;
        }
        String valueauthorization = request().getHeader("authorization");
        String authorization;
        if (valueauthorization != null) {
            authorization = valueauthorization;
        } else {
            authorization = null;
        }
        try {
            JavaResponse<List<NotificationSending>> obj = imp.getNotifications(authorization, number, page);
            JsonNode result = mapper.valueToTree(obj.getContent());
            return new Status(obj.getStatus(), result, utf8);
        }
        catch (RestException restException) {
            if (Objects.isNull(restException.getRestError()))
            {
                return new Status(restException.getStatus());
            }
            else
            {
                JsonNode result = mapper.valueToTree(restException.getRestError());
                return new Status(restException.getStatus(), result, utf8);
            }
        }
    }
}
