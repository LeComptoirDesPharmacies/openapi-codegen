package controllers;

import apimodels.AnyFactory;
import apimodels.AnyPayment;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import play.libs.Files.TemporaryFile;
import openapitools.JavaResponse;

import javax.validation.constraints.*;
import javax.validation.Valid;

@SuppressWarnings("RedundantThrows")
public interface FactoryApiControllerImpInterface {
    JavaResponse<AnyPayment> createFactory(Http.Request request, AnyFactory anyFactory);

}
