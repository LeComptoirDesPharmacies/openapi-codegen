package controllers.myModule;

import apimodels.NotificationSending;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.io.FileInputStream;

public class NotificationApiControllerImp implements NotificationApiControllerImpInterface {
    @Override
    public List<NotificationSending> getNotifications(String authorization, Long number, Long page)  {
        //Do your magic!!!
        return new ArrayList<NotificationSending>();
    }

}
