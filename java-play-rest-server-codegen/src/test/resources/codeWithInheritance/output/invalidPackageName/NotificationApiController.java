package invalidPackageName;

import invalidPackageName.NotificationSending;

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
import invalidPackageName.impl.NotificationApiControllerImp;
import java.io.IOException;
import openapitools.OpenAPIUtils;
import com.fasterxml.jackson.core.type.TypeReference;



public class NotificationApiController extends Controller {

    private static final NotificationApiControllerImpInterface imp = new NotificationApiControllerImp();
    private static final ObjectMapper mapper = new ObjectMapper();

    private NotificationApiController() {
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
        List<NotificationSending> obj = imp.getNotifications(authorization, number, page);
        JsonNode result = mapper.valueToTree(obj);
        return ok(result);
    }
}
