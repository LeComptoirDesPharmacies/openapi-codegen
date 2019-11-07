package actions;

import play.libs.F;
import play.mvc.Action;
import play.mvc.Http;
import play.mvc.Result;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class ForwardHeadersAction extends Action<ForwardHeadersAction> {
    public F.Promise<Result> call(Http.Context ctx) throws Throwable {
        List<String> headersToSaveInSession = Arrays.asList("authorization");

        for (String headerToSave : headersToSaveInSession) {
            String value = ctx.request().getHeader(headerToSave);
            if (Objects.nonNull(value)) {
                Http.Context.current.get().session().put(headerToSave, value);
            }
        }

        return delegate.call(ctx);
    }
}
