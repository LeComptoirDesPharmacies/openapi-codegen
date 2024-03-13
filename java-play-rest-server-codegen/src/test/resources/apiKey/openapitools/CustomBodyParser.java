package openapitools;

import org.apache.pekko.util.ByteString;
import com.google.inject.Inject;
import play.api.http.HttpConfiguration;
import play.api.mvc.PlayBodyParsers;
import play.core.j.JavaParsers;
import play.http.HttpErrorHandler;
import play.libs.F;
import play.libs.streams.Accumulator;
import play.mvc.BodyParser;
import play.mvc.Http;
import play.mvc.Result;

import java.util.Locale;

public class CustomBodyParser implements BodyParser<Object> {
    private final HttpErrorHandler errorHandler;
    private final HttpConfiguration httpConfiguration;
    private final PlayBodyParsers parsers;

    @Inject
    public CustomBodyParser(HttpErrorHandler errorHandler, HttpConfiguration httpConfiguration, PlayBodyParsers parsers) {
        this.errorHandler = errorHandler;
        this.httpConfiguration = httpConfiguration;
        this.parsers = parsers;
    }

    /**
     * See @BodyParser.AnyContent.apply
     * @param request
     * @return
     */
    private Accumulator<ByteString, F.Either<Result, Object>> anyContentApply(Http.RequestHeader request) {
        String contentType = request.contentType().map(ct -> ct.toLowerCase(Locale.ENGLISH)).orElse(null);
        BodyParser parser;
        if (contentType == null) {
            parser = new Raw(parsers);
        } else if (contentType.equals("text/plain")) {
            parser = new TolerantText(httpConfiguration, errorHandler);
        } else if (contentType.equals("text/xml") || contentType.equals("application/xml") ||
                parsers.ApplicationXmlMatcher().pattern().matcher(contentType).matches()) {
            parser = new TolerantXml(httpConfiguration, errorHandler);
        } else if (contentType.equals("text/json") || contentType.equals("application/json") || contentType.equals("application/merge-patch+json")) {
            parser = new TolerantJson(httpConfiguration, errorHandler);
        } else if (contentType.equals("application/x-www-form-urlencoded")) {
            parser = new FormUrlEncoded(httpConfiguration, errorHandler);
        } else if (contentType.equals("multipart/form-data")) {
            parser = new MultipartFormData(parsers);
        } else {
            parser = new Raw(parsers);
        }
        final BodyParser<Object> parser1 = BodyParser.widen(parser);
        return parser1.apply(request);
    }

    /**
     * See @BodyParser.Default.apply
     * @param request
     * @return
     */
    @Override
    public Accumulator<ByteString, F.Either<Result, Object>> apply(Http.RequestHeader request) {
        if (request.method().equals("POST") || request.method().equals("PUT") || request.method().equals("PATCH")) {
            return anyContentApply(request);
        } else {
            return (Accumulator) new Empty().apply(request);
        }
    }

}
