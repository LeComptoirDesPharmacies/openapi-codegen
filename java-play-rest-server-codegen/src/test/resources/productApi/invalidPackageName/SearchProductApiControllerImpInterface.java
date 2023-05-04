package invalidPackageName;

import invalidPackageName.PaginatedProducts;
import invalidPackageName.Product;
import invalidPackageName.ProductStatus;
import invalidPackageName.RestError;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import openapitools.JavaResponse;


@SuppressWarnings("RedundantThrows")
public interface SearchProductApiControllerImpInterface {
    JavaResponse<Product> getProduct(Http.Request request, Long productId);

    JavaResponse<PaginatedProducts> getProducts(Http.Request request, String q, Long vidalPackageEq, List<ProductStatus> stEq, String ptEq, String sptEq, List<Long> labEq, Integer sWaitingSaleOfferCountGte, String orderBy, Integer p, Integer pp);

    JavaResponse<Void> testFreeAccess(Http.Request request);

}
