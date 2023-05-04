package invalidPackageName;

import invalidPackageName.Image;
import invalidPackageName.RestError;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import openapitools.JavaResponse;


@SuppressWarnings("RedundantThrows")
public interface SearchProductImageApiControllerImpInterface {
    JavaResponse<Image> getProductImage(Http.Request request, Long productId, Long imageId);

    JavaResponse<List<Image>> getProductImages(Http.Request request, Long productId);

}
