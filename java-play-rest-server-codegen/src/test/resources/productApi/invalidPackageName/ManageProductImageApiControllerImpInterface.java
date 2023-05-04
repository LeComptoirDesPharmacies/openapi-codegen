package invalidPackageName;

import java.io.InputStream;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import openapitools.JavaResponse;


@SuppressWarnings("RedundantThrows")
public interface ManageProductImageApiControllerImpInterface {
    JavaResponse<Void> createProductImage(Http.Request request, Long productId, List<Http.MultipartFormData.FilePart> images);

    JavaResponse<Void> deleteProductImage(Http.Request request, Long productId, Long imageId);

}
