package controllers;

import java.util.List;
import apimodels.OrderAddedItem;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import play.libs.Files.TemporaryFile;
import openapitools.JavaResponse;

import javax.validation.constraints.*;

@SuppressWarnings("RedundantThrows")
public interface AuthApiControllerImpInterface {
    JavaResponse<Void> login(Http.Request request, List<OrderAddedItem> orderAddedItem);

}
