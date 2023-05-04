package invalidPackageName;

import invalidPackageName.ProductSecondaryType;
import invalidPackageName.ProductType;
import invalidPackageName.RestError;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import openapitools.JavaResponse;


@SuppressWarnings("RedundantThrows")
public interface SearchProductMetadataApiControllerImpInterface {
    JavaResponse<List<ProductSecondaryType>> getProductSecondaryTypes(Http.Request request);

    JavaResponse<List<ProductType>> getProductTypes(Http.Request request);

}
