package invalidPackageName;

import javax.inject.*;
import play.mvc.*;

public class ApiDocController extends Controller {

    public Result api() {
        return redirect("/common/custom-lib/swagger-ui/index.html?url=/petstore/assets/openapi.json");
    }
}
