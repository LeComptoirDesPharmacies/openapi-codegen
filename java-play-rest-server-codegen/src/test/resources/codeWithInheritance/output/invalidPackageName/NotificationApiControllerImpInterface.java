package invalidPackageName;

import invalidPackageName.NotificationSending;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import controllers.JavaResponse;


@SuppressWarnings("RedundantThrows")
public interface NotificationApiControllerImpInterface {
    JavaResponse<List<NotificationSending>> getNotifications(String authorization, Long number, Long page);

}
