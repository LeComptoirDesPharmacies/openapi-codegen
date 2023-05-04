package invalidPackageName;

import invalidPackageName.Product;
import invalidPackageName.ProductCreationOrUpdateParameters;
import invalidPackageName.RestError;
import invalidPackageName.UpdateVidalPackageParameters;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import openapitools.JavaResponse;


@SuppressWarnings("RedundantThrows")
public interface ManageProductApiControllerImpInterface {
    JavaResponse<Product> createProduct(Http.Request request, ProductCreationOrUpdateParameters productCreationOrUpdateParameters);

    JavaResponse<Void> setProductVidalPackage(Http.Request request, Long productId, UpdateVidalPackageParameters updateVidalPackageParameters);

    JavaResponse<Product> updateProduct(Http.Request request, Long productId, ProductCreationOrUpdateParameters productCreationOrUpdateParameters);

}
