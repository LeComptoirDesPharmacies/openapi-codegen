package invalidPackageName;

import invalidPackageName.Credential;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;


@SuppressWarnings("RedundantThrows")
public interface AuthApiControllerImpInterface {
    String login(Credential credential);

    void logout(Long sessionId, String authorization);

}
