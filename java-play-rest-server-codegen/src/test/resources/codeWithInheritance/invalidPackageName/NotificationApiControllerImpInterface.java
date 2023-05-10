package invalidPackageName;

import invalidPackageName.NotificationSending;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import play.libs.Files.TemporaryFile;
import openapitools.JavaResponse;


@SuppressWarnings("RedundantThrows")
public interface NotificationApiControllerImpInterface {
    JavaResponse<List<NotificationSending>> getNotifications(Http.Request request, String authorization, Long number, Long page);

}
