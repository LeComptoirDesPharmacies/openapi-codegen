package invalidPackageName;

import invalidPackageName.NotificationSending;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import play.mvc.Result;



@SuppressWarnings("RedundantThrows")
public interface NotificationApiControllerImpInterface {
    Result getNotifications(String authorization, Long number, Long page);

}
