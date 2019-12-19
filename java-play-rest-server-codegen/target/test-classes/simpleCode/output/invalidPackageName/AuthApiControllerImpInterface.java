package invalidPackageName;

import invalidPackageName.Credential;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import openapitools.JavaResponse;


@SuppressWarnings("RedundantThrows")
public interface AuthApiControllerImpInterface {
    JavaResponse<String> login(Credential credential);

    JavaResponse<Void> logout(Long sessionId, String authorization);

}
