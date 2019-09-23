package controllers.myModule;

import apimodels.Credential;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.io.FileInputStream;

public class AuthApiControllerImp implements AuthApiControllerImpInterface {
    @Override
    public String login(Credential credential)  {
        //Do your magic!!!
        return new String();
    }

    @Override
    public void logout(Long sessionId, String authorization)  {
        //Do your magic!!!
    }

}
