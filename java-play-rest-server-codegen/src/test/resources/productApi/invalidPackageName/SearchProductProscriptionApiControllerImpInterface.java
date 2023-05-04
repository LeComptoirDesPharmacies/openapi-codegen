package invalidPackageName;

import invalidPackageName.PaginatedProductProscriptions;
import invalidPackageName.RestError;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import openapitools.JavaResponse;


@SuppressWarnings("RedundantThrows")
public interface SearchProductProscriptionApiControllerImpInterface {
    JavaResponse<PaginatedProductProscriptions> getProductProscriptions(Http.Request request, Long productId, String orderBy, Integer p, Integer pp);

}
