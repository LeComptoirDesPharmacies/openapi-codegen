package invalidPackageName;

import invalidPackageName.SaleOfferStatus;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import openapitools.JavaResponse;


@SuppressWarnings("RedundantThrows")
public interface SearchSaleOfferApiControllerImpInterface {
    JavaResponse<String> getSaleOffers(List<SaleOfferStatus> stEq);

    JavaResponse<Void> getSaleOffersByStatus(SaleOfferStatus saleOfferStatus);

}
