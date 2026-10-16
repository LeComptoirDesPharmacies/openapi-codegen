package controllers;

import apimodels.Envelope;
import apimodels.HookRequest;
import apimodels.StrictBody;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import play.libs.Files.TemporaryFile;
import openapitools.JavaResponse;

import javax.validation.constraints.*;
import javax.validation.Valid;

@SuppressWarnings("RedundantThrows")
public interface HookApiControllerImpInterface {
    JavaResponse<Void> hook(Http.Request request, HookRequest hookRequest);

    JavaResponse<Envelope> strict(Http.Request request, StrictBody strictBody);

}
