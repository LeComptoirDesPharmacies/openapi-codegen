package controllers;

import apimodels.NotificationSending;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import play.libs.Files.TemporaryFile;
import openapitools.JavaResponse;

import javax.validation.constraints.*;
import javax.validation.Valid;

@SuppressWarnings("RedundantThrows")
public interface NotificationApiControllerImpInterface {
    JavaResponse<List<NotificationSending>> getNotifications(Http.Request request, String authorization,  @DecimalMin("1") @DecimalMax("10") Long number,  @DecimalMin("1") @DecimalMax("10") Long page);

}
