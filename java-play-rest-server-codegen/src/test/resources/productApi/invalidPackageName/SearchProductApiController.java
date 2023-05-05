package invalidPackageName;

import invalidPackageName.PaginatedProducts;
import invalidPackageName.Product;
import invalidPackageName.ProductStatus;
import invalidPackageName.RestError;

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

public class SearchProductApiController extends Controller {

    /** Same default static as play.mvc.Results **/
    static int defaultChunkSize = 1024 * 8;

    private final SearchProductApiControllerImpInterface imp;
    private final ObjectMapper mapper;

    static final org.slf4j.Logger LOG = LoggerFactory.getLogger(SearchProductApiController.class);

    @Inject
    private SearchProductApiController(SearchProductApiControllerImp imp) {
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
    public Result getProduct(Http.Request request, Long productId) throws IOException {
        try {
            // NOTHING TO DO
        } catch (Exception e)
        {
            // An exception occured while decoding input parameters
            LOG.warn(e.getMessage());
            return Results.status(Http.Status.BAD_REQUEST);
        }
        try {

            JavaResponse<Product> obj = imp.getProduct(request, productId);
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
    public Result getProducts(Http.Request request) throws IOException {
        String q = null;
        Long vidalPackageEq = null;
        List<ProductStatus> stEq = null;
        String ptEq = null;
        String sptEq = null;
        List<Long> labEq = null;
        Integer sWaitingSaleOfferCountGte = null;
        String orderBy = null;
        Integer p = null;
        Integer pp = null;
        try {
            String valueq = request.getQueryString("q");
            if (valueq != null) {
                q = valueq;
            } else {
                q = null;
            }
            String valuevidalPackageEq = request.getQueryString("vidalPackage[eq]");
            if (valuevidalPackageEq != null) {
                vidalPackageEq = Long.parseLong(valuevidalPackageEq);
            } else {
                vidalPackageEq = null;
            }
            String[] stEqArray = request.queryString().get("st[eq]");
            List<String> stEqList = OpenAPIUtils.parametersToList("multi", stEqArray);
            stEq = new ArrayList<ProductStatus>();
            for (String curParam : stEqList) {
                if (!curParam.isEmpty()) {
                    //noinspection UseBulkOperation
                    stEq.add(ProductStatus.fromValue(curParam));
                }
            }
            if(stEq.isEmpty()){
                List<String> defaultValues = List.of("VALIDATED","WAITING_FOR_VALIDATION");
                if(!defaultValues.isEmpty()){
                    for (String curParam : defaultValues) {
                        if (!curParam.isEmpty()) {
                            stEq.add(ProductStatus.fromValue(curParam));
                        }
                    }
                }
            }
            String valueptEq = request.getQueryString("pt[eq]");
            if (valueptEq != null) {
                ptEq = valueptEq;
            } else {
                ptEq = null;
            }
            String valuesptEq = request.getQueryString("spt[eq]");
            if (valuesptEq != null) {
                sptEq = valuesptEq;
            } else {
                sptEq = null;
            }
            String[] labEqArray = request.queryString().get("lab[eq]");
            List<String> labEqList = OpenAPIUtils.parametersToList("multi", labEqArray);
            labEq = new ArrayList<Long>();
            for (String curParam : labEqList) {
                if (!curParam.isEmpty()) {
                    //noinspection UseBulkOperation
                    labEq.add(Long.parseLong(curParam));
                }
            }
            if(labEq.isEmpty()){
                List<String> defaultValues = new ArrayList<>();
                if(!defaultValues.isEmpty()){
                    for (String curParam : defaultValues) {
                        if (!curParam.isEmpty()) {
                            labEq.add(Long.parseLong(curParam));
                        }
                    }
                }
            }
            String valuesWaitingSaleOfferCountGte = request.getQueryString("sWaitingSaleOfferCount[gte]");
            if (valuesWaitingSaleOfferCountGte != null) {
                sWaitingSaleOfferCountGte = Integer.parseInt(valuesWaitingSaleOfferCountGte);
            } else {
                sWaitingSaleOfferCountGte = null;
            }
            String valueorderBy = request.getQueryString("orderBy");
            if (valueorderBy != null) {
                orderBy = valueorderBy;
            } else {
                orderBy = "CREATED_AT:desc";
            }
            String valuep = request.getQueryString("p");
            if (valuep != null) {
                p = Integer.parseInt(valuep);
            } else {
                p = null;
            }
            String valuepp = request.getQueryString("pp");
            if (valuepp != null) {
                pp = Integer.parseInt(valuepp);
            } else {
                pp = null;
            }
            
        } catch (Exception e)
        {
            // An exception occured while decoding input parameters
            LOG.warn(e.getMessage());
            return Results.status(Http.Status.BAD_REQUEST);
        }
        try {

            JavaResponse<PaginatedProducts> obj = imp.getProducts(request, q, vidalPackageEq, stEq, ptEq, sptEq, labEq, sWaitingSaleOfferCountGte, orderBy, p, pp);
            return this.buildResult(obj);
        }
        catch (RestException restException) {
            return this.buildResult(restException.buildResponse());
        }
    }

    
    @BodyParser.Of(CustomBodyParser.class)
    public Result testFreeAccess(Http.Request request) throws IOException {
        try {
            // NOTHING TO DO
        } catch (Exception e)
        {
            // An exception occured while decoding input parameters
            LOG.warn(e.getMessage());
            return Results.status(Http.Status.BAD_REQUEST);
        }
        try {

            JavaResponse<Void> obj = imp.testFreeAccess(request);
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
