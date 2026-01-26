package controllers;


import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import play.libs.Files.TemporaryFile;
import openapitools.JavaResponse;

import javax.validation.constraints.*;
import javax.validation.Valid;

@SuppressWarnings("RedundantThrows")
public interface AuthApiControllerImpInterface {
    JavaResponse<Void> deleteRoute(Http.Request request);

    JavaResponse<String> getRoute(Http.Request request);

    JavaResponse<String> postRoute(Http.Request request);

}
