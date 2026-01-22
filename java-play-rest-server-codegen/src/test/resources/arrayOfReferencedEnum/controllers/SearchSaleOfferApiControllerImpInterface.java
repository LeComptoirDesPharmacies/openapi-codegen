package controllers;

import apimodels.SaleOfferStatus;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import play.libs.Files.TemporaryFile;
import openapitools.JavaResponse;

import javax.validation.constraints.*;
import javax.validation.Valid;

@SuppressWarnings("RedundantThrows")
public interface SearchSaleOfferApiControllerImpInterface {
    JavaResponse<String> getSaleOffers(Http.Request request,  @Valid List<SaleOfferStatus> stEq);

    JavaResponse<Void> getSaleOffersByStatus(Http.Request request,  @NotNull @Valid SaleOfferStatus saleOfferStatus);

}
