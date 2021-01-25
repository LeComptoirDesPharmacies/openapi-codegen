package invalidPackageName;


import openapitools.JavaResponse;
import openapitools.RestException;
import openapitools.CustomBodyParser;
import feign.RequestLine;
import org.slf4j.LoggerFactory;
import play.api.mvc.Codec;
import play.libs.Files.TemporaryFile;
import play.mvc.Controller;
import play.mvc.Result;
import play.mvc.Results;
import play.mvc.Http;
import play.mvc.BodyParser;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.Objects;
import com.fasterxml.jackson.core.JsonEncoding;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.annotation.JsonInclude;
import javax.inject.Inject;
import javax.inject.Singleton;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.MapperFeature;
import org.openapitools.jackson.nullable.JsonNullableModule;
import java.io.File;
import helpers.ClientRole;
import java.io.IOException;
import java.util.stream.Collectors;
import openapitools.OpenAPIUtils;
import com.fasterxml.jackson.core.type.TypeReference;


@actions.ForwardHeader

public class AuthApiController extends Controller {

    /** Same default static as play.mvc.Results **/
    static int defaultChunkSize = 1024 * 8;

    private final AuthApiControllerImpInterface imp;
    private final ObjectMapper mapper;

    static final org.slf4j.Logger LOG = LoggerFactory.getLogger(AuthApiController.class);

    @Inject
    private AuthApiController(AuthApiControllerImp imp) {
        this.imp = imp;
        mapper = createObjectMapper();
    }

    private static ObjectMapper createObjectMapper() {
      ObjectMapper mapper = new ObjectMapper();


      mapper.registerModule(new JavaTimeModule());
      mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS); // Write date as ISO instead of timestamp
      mapper.disable(MapperFeature.ALLOW_COERCION_OF_SCALARS); // Do not decode wrong primitive (ex : "true" instead of true)
      mapper.registerModule(new JsonNullableModule()); // Allow management of 'nullable: true' on schema field
      mapper.setSerializationInclusion(JsonInclude.Include.NON_NULL); // Do not serialize 'null'. If you want null capability, set 'nullable: true' on your field in yaml
      return mapper;
    }


    
    @be.objectify.deadbolt.java.actions.Restrict({
        @be.objectify.deadbolt.java.actions.Group({ "PUB_READ" }), 
        @be.objectify.deadbolt.java.actions.Group({ "PUB_WRITE" })
    })
    @BodyParser.Of(CustomBodyParser.class)
    public Result deleteRoute(Http.Request request) throws IOException {
        try {
            // NOTHING TO DO
        } catch (Exception e)
        {
            // An exception occured while decoding input parameters
            LOG.warn(e.getMessage());
            return Results.status(Http.Status.BAD_REQUEST);
        }
        try {

            JavaResponse<Void> obj = imp.deleteRoute(request);
            return this.buildResult(obj);
        }
        catch (RestException restException) {
            return this.buildResult(restException.buildResponse());
        }
    }

    
    @be.objectify.deadbolt.java.actions.Restrict({
        @be.objectify.deadbolt.java.actions.Group({ "ADMINISTRATOR" }), 
        @be.objectify.deadbolt.java.actions.Group({ "SELLER_BUYER" })
    })
    @BodyParser.Of(CustomBodyParser.class)
    public Result getRoute(Http.Request request) throws IOException {
        try {
            // NOTHING TO DO
        } catch (Exception e)
        {
            // An exception occured while decoding input parameters
            LOG.warn(e.getMessage());
            return Results.status(Http.Status.BAD_REQUEST);
        }
        try {

            JavaResponse<String> obj = imp.getRoute(request);
            return this.buildResult(obj);
        }
        catch (RestException restException) {
            return this.buildResult(restException.buildResponse());
        }
    }

    
    @be.objectify.deadbolt.java.actions.Restrict({
        @be.objectify.deadbolt.java.actions.Group({ "ADMINISTRATOR", "PUB_READ" }), 
        @be.objectify.deadbolt.java.actions.Group({ "ADMINISTRATOR", "PUB_WRITE" }), 
        @be.objectify.deadbolt.java.actions.Group({ "SELLER_BUYER", "PUB_READ" }), 
        @be.objectify.deadbolt.java.actions.Group({ "SELLER_BUYER", "PUB_WRITE" })
    })
    @BodyParser.Of(CustomBodyParser.class)
    public Result postRoute(Http.Request request) throws IOException {
        try {
            // NOTHING TO DO
        } catch (Exception e)
        {
            // An exception occured while decoding input parameters
            LOG.warn(e.getMessage());
            return Results.status(Http.Status.BAD_REQUEST);
        }
        try {

            JavaResponse<String> obj = imp.postRoute(request);
            return this.buildResult(obj);
        }
        catch (RestException restException) {
            return this.buildResult(restException.buildResponse());
        }
    }

    private Result buildResult(JavaResponse response)
    {
        String[] headers = response.getHeaders();

        if (Objects.isNull(response.getContent()))
        {
            return Results
                    .status(response.getStatus())
                    .withHeaders(headers);
        }

        if (response.getContent() instanceof InputStream)
        {
            return Results
                    .status(response.getStatus(), (InputStream)response.getContent())
                    .withHeaders(headers);
        }

        JsonNode result = mapper.valueToTree(response.getContent());

        return Results
                .status(response.getStatus(), result, JsonEncoding.UTF8)
                .withHeaders(headers);
    }
}
