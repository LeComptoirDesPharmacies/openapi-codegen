package invalidPackageName;

import invalidPackageName.AnyMode;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import openapitools.JavaResponse;


@SuppressWarnings("RedundantThrows")
public interface DefaultApiControllerImpInterface {
    JavaResponse<AnyMode> getMode(Http.Request request);

}
