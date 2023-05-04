package invalidPackageName;

import invalidPackageName.ProductProscription;
import invalidPackageName.ProductProscriptionCreationParameters;
import invalidPackageName.RestError;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import openapitools.JavaResponse;


@SuppressWarnings("RedundantThrows")
public interface ManageProductProscriptionApiControllerImpInterface {
    JavaResponse<ProductProscription> createProductProscription(Http.Request request, Long productId, ProductProscriptionCreationParameters productProscriptionCreationParameters);

    JavaResponse<Void> deleteProductProscription(Http.Request request, Long productId, Long proscriptionId);

}
