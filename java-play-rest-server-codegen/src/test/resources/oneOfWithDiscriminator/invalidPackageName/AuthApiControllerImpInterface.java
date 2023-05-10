package invalidPackageName;

import invalidPackageName.AnyAuthenticationCredential;

import play.mvc.Http;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import play.libs.Files.TemporaryFile;
import openapitools.JavaResponse;


@SuppressWarnings("RedundantThrows")
public interface AuthApiControllerImpInterface {
    JavaResponse<Void> login(Http.Request request, AnyAuthenticationCredential anyAuthenticationCredential);

}
