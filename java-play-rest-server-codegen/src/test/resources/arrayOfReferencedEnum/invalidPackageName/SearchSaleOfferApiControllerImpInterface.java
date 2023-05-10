package invalidPackageName;

import invalidPackageName.SaleOfferStatus;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import play.libs.Files.TemporaryFile;
import openapitools.JavaResponse;


@SuppressWarnings("RedundantThrows")
public interface SearchSaleOfferApiControllerImpInterface {
    JavaResponse<String> getSaleOffers(Http.Request request, List<SaleOfferStatus> stEq);

    JavaResponse<Void> getSaleOffersByStatus(Http.Request request, SaleOfferStatus saleOfferStatus);

}
