package invalidPackageName;

import invalidPackageName.NotificationSending;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;


@SuppressWarnings("RedundantThrows")
public interface NotificationApiControllerImpInterface {
    List<NotificationSending> getNotifications(String authorization, Long number, Long page);

}
