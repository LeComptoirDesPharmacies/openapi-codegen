package invalidPackageName;

import play.mvc.*;

public class ApiDocController extends Controller {

    static public Result api() {
        return redirect("/common/custom-lib/swagger-ui/index.html?url=/petstore/assets/openapi.json");
    }
}
