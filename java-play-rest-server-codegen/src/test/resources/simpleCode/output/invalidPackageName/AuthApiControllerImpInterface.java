package invalidPackageName;

import invalidPackageName.Credential;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import play.mvc.Result;



@SuppressWarnings("RedundantThrows")
public interface AuthApiControllerImpInterface {
    Result login(Credential credential);

    Result logout(Long sessionId, String authorization);

}
