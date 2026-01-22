package controllers;

import apimodels.Credential;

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
    JavaResponse<String> login(Http.Request request, Credential credential);

    JavaResponse<Void> logout(Http.Request request,  @NotNull Long sessionId, String authorization);

}
