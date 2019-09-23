package controllers.myModule;

import play.mvc.*;

public class ApiDocController extends Controller {

    static public Result api() {
        return redirect("/common/custom-lib/swagger-ui/index.html?url=/myModule/assets/openapi.json");
    }
}
