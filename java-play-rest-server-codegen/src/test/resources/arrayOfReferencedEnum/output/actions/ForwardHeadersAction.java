package actions;

import play.mvc.Action;
import play.mvc.Http;
import play.mvc.Result;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletionStage;
import org.slf4j.LoggerFactory;

public class ForwardHeadersAction extends Action<ForwardHeadersAction> {
    static final org.slf4j.Logger LOG = LoggerFactory.getLogger(ForwardHeadersAction.class);

    public CompletionStage<Result> call(Http.Context ctx) {
        List<String> headersToSaveInSession = Arrays.asList("authorization");

        for (String headerToSave : headersToSaveInSession) {
            String value = ctx.request().getHeader(headerToSave);
            if (Objects.nonNull(value)) {
                Http.Context.current.get().session().put(headerToSave, value);
            }
        }

        try {
            return delegate.call(ctx);
        } catch (Throwable throwable) {
            LOG.error("Internal Error : ", throwable);
            throw new RuntimeException(throwable);
        }
    }
}
