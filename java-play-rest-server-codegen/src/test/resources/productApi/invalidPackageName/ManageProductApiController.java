package invalidPackageName;

import invalidPackageName.Product;
import invalidPackageName.ProductCreationOrUpdateParameters;
import invalidPackageName.RestError;
import invalidPackageName.UpdateVidalPackageParameters;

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

public class ManageProductApiController extends Controller {

    /** Same default static as play.mvc.Results **/
    static int defaultChunkSize = 1024 * 8;

    private final ManageProductApiControllerImpInterface imp;
    private final ObjectMapper mapper;

    static final org.slf4j.Logger LOG = LoggerFactory.getLogger(ManageProductApiController.class);

    @Inject
    private ManageProductApiController(ManageProductApiControllerImp imp) {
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
        @be.objectify.deadbolt.java.actions.Group({ "ADMINISTRATOR" }), 
        @be.objectify.deadbolt.java.actions.Group({ "SELLER_BUYER" }), 
        @be.objectify.deadbolt.java.actions.Group({ "LABORATORY" }), 
        @be.objectify.deadbolt.java.actions.Group({ "TEST" }), 
        @be.objectify.deadbolt.java.actions.Group({ "HOLLIDAYS" }), 
        @be.objectify.deadbolt.java.actions.Group({ "UNPAID" }), 
        @be.objectify.deadbolt.java.actions.Group({ "LITIGATION" })
    })
    @BodyParser.Of(CustomBodyParser.class)
    public Result createProduct(Http.Request request) throws IOException {
        ProductCreationOrUpdateParameters productCreationOrUpdateParameters = null;
        try {
            JsonNode nodeproductCreationOrUpdateParameters = request.body().asJson();
            if (nodeproductCreationOrUpdateParameters != null) {
                productCreationOrUpdateParameters = mapper.readValue(nodeproductCreationOrUpdateParameters.toString(), ProductCreationOrUpdateParameters.class);
            } else {
                throw new IllegalArgumentException("'ProductCreationOrUpdateParameters' parameter is required");
            }
            
        } catch (Exception e)
        {
            // An exception occured while decoding input parameters
            LOG.warn(e.getMessage());
            return Results.status(Http.Status.BAD_REQUEST);
        }
        try {

            JavaResponse<Product> obj = imp.createProduct(request, productCreationOrUpdateParameters);
            return this.buildResult(obj);
        }
        catch (RestException restException) {
            return this.buildResult(restException.buildResponse());
        }
    }

    
    @be.objectify.deadbolt.java.actions.Restrict({
        @be.objectify.deadbolt.java.actions.Group({ "ADMINISTRATOR" }), 
        @be.objectify.deadbolt.java.actions.Group({ "SELLER_BUYER" }), 
        @be.objectify.deadbolt.java.actions.Group({ "LABORATORY" }), 
        @be.objectify.deadbolt.java.actions.Group({ "TEST" }), 
        @be.objectify.deadbolt.java.actions.Group({ "HOLLIDAYS" }), 
        @be.objectify.deadbolt.java.actions.Group({ "UNPAID" }), 
        @be.objectify.deadbolt.java.actions.Group({ "LITIGATION" })
    })
    @BodyParser.Of(CustomBodyParser.class)
    public Result setProductVidalPackage(Http.Request request, Long productId) throws IOException {
        UpdateVidalPackageParameters updateVidalPackageParameters = null;
        try {
            JsonNode nodeupdateVidalPackageParameters = request.body().asJson();
            if (nodeupdateVidalPackageParameters != null) {
                updateVidalPackageParameters = mapper.readValue(nodeupdateVidalPackageParameters.toString(), UpdateVidalPackageParameters.class);
            } else {
                updateVidalPackageParameters = null;
            }
            
        } catch (Exception e)
        {
            // An exception occured while decoding input parameters
            LOG.warn(e.getMessage());
            return Results.status(Http.Status.BAD_REQUEST);
        }
        try {

            JavaResponse<Void> obj = imp.setProductVidalPackage(request, productId, updateVidalPackageParameters);
            return this.buildResult(obj);
        }
        catch (RestException restException) {
            return this.buildResult(restException.buildResponse());
        }
    }

    
    @be.objectify.deadbolt.java.actions.Restrict({
        @be.objectify.deadbolt.java.actions.Group({ "ADMINISTRATOR" }), 
        @be.objectify.deadbolt.java.actions.Group({ "SELLER_BUYER" }), 
        @be.objectify.deadbolt.java.actions.Group({ "LABORATORY" }), 
        @be.objectify.deadbolt.java.actions.Group({ "TEST" }), 
        @be.objectify.deadbolt.java.actions.Group({ "HOLLIDAYS" }), 
        @be.objectify.deadbolt.java.actions.Group({ "UNPAID" }), 
        @be.objectify.deadbolt.java.actions.Group({ "LITIGATION" })
    })
    @BodyParser.Of(CustomBodyParser.class)
    public Result updateProduct(Http.Request request, Long productId) throws IOException {
        ProductCreationOrUpdateParameters productCreationOrUpdateParameters = null;
        try {
            JsonNode nodeproductCreationOrUpdateParameters = request.body().asJson();
            if (nodeproductCreationOrUpdateParameters != null) {
                productCreationOrUpdateParameters = mapper.readValue(nodeproductCreationOrUpdateParameters.toString(), ProductCreationOrUpdateParameters.class);
            } else {
                throw new IllegalArgumentException("'ProductCreationOrUpdateParameters' parameter is required");
            }
            
        } catch (Exception e)
        {
            // An exception occured while decoding input parameters
            LOG.warn(e.getMessage());
            return Results.status(Http.Status.BAD_REQUEST);
        }
        try {

            JavaResponse<Product> obj = imp.updateProduct(request, productId, productCreationOrUpdateParameters);
            return this.buildResult(obj);
        }
        catch (RestException restException) {
            return this.buildResult(restException.buildResponse());
        }
    }

    private Result buildResult(JavaResponse response)
    {
        Result result;
        // Retrieve the status and content
        if (Objects.isNull(response.getContent())) {
            result = Results
                    .status(response.getStatus());
        } else {
            if (Objects.isNull(response.getContentType()))
                throw new RuntimeException("No content type set for java response : " + response.getContent());

            if (Objects.equals(response.getContentType(), "application/json")) {
                JsonNode jsonNode = mapper.valueToTree(response.getContent());

                result = Results
                        .status(response.getStatus(), jsonNode);
            } else if (Objects.equals(response.getContentType(), "text/plain")) {
                result = Results
                        .status(response.getStatus(), response.getContent().toString());
            } else {
                // Default we consider that response is an input stream
                result = Results
                        .status(response.getStatus(), (InputStream) response.getContent());
            }
        }

        // Add headers to result
        result = result
                .withHeaders(response.getHeaders());

        // If custom content type set, use it
        if (Objects.nonNull(response.getContentType()))
            result = result.as(response.getContentType());

        return result;
    }
}
