package controllers;

import apimodels.Envelope;
import apimodels.HookRequest;
import apimodels.StrictBody;

import com.google.common.base.Splitter;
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
import java.util.Collection;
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

import javax.validation.constraints.*;
import javax.validation.Valid;
import com.typesafe.config.Config;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayRestServerCodegen", comments = "Generator version: 7.26.0")
@actions.ForwardHeader
public class HookApiController extends Controller {

    /** Same default static as play.mvc.Results **/
    static int defaultChunkSize = 1024 * 8;

    private final HookApiControllerImpInterface imp;
    private final ObjectMapper mapper;
    private final Config configuration;

    static final org.slf4j.Logger LOG = LoggerFactory.getLogger(HookApiController.class);

    @Inject
    private HookApiController(Config configuration, HookApiControllerImp imp) {
        this.imp = imp;
        mapper = createObjectMapper();
        this.configuration = configuration;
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


    
    @BodyParser.Of(CustomBodyParser.class)
    public Result hook(Http.Request request) throws IOException {
        HookRequest hookRequest = null;
        try {
            JsonNode nodehookRequest = request.body().asJson();
            if (nodehookRequest != null) {
                hookRequest = mapper.readValue(nodehookRequest.toString(), HookRequest.class);
                if (configuration.getBoolean("useInputBeanValidation")) {
                    OpenAPIUtils.validate(hookRequest);
                }
            } else {
                throw new IllegalArgumentException("'HookRequest' parameter is required");
            }
            
        } catch (Exception e)
        {
            // An exception occured while decoding input parameters
            LOG.warn("Input decoding failed on POST /hooks (hook): {}", e.getMessage());
            return Results.status(Http.Status.BAD_REQUEST);
        }
        try {
            JavaResponse<Void> obj = imp.hook(request, hookRequest);
            return this.buildResult(obj);
        }
        catch (RestException restException) {
            return this.buildResult(restException.buildResponse());
        }


    }

    
    @BodyParser.Of(CustomBodyParser.class)
    public Result strict(Http.Request request) throws IOException {
        StrictBody strictBody = null;
        try {
            JsonNode nodestrictBody = request.body().asJson();
            if (nodestrictBody != null) {
                strictBody = mapper.readValue(nodestrictBody.toString(), StrictBody.class);
                if (configuration.getBoolean("useInputBeanValidation")) {
                    OpenAPIUtils.validate(strictBody);
                }
            } else {
                throw new IllegalArgumentException("'StrictBody' parameter is required");
            }
            
        } catch (Exception e)
        {
            // An exception occured while decoding input parameters
            LOG.warn("Input decoding failed on POST /strict (strict): {}", e.getMessage());
            return Results.status(Http.Status.BAD_REQUEST);
        }
        try {
            JavaResponse<Envelope> obj = imp.strict(request, strictBody);

        if (Objects.nonNull(obj.getContentType()) && configuration.getBoolean("useOutputBeanValidation")) {
            Object content = obj.getContent();
            if (content instanceof Collection contentCollection) {
                for (Object curItem : contentCollection) {
                    OpenAPIUtils.validate(curItem);
                }
            } else if (content instanceof Map<?, ?> contentMap) {
                for (Map.Entry<?, ?> entry : contentMap.entrySet()) {
                    OpenAPIUtils.validate(entry.getValue());
                }
            } else {
                OpenAPIUtils.validate(content);
            }
        }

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
