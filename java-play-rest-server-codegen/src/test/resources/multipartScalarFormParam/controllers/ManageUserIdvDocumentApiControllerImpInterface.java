package controllers;

import apimodels.IdvDocumentType;
import java.io.InputStream;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import play.libs.Files.TemporaryFile;
import openapitools.JavaResponse;

import javax.validation.constraints.*;
import javax.validation.Valid;

@SuppressWarnings("RedundantThrows")
public interface ManageUserIdvDocumentApiControllerImpInterface {
    JavaResponse<Void> createUserIdvDocument(Http.Request request,  @NotNull Long userId, IdvDocumentType type, List<Http.MultipartFormData.FilePart<TemporaryFile>> upload, String comment);

}
