package controllers;

import apimodels.NotificationSending;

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
import com.typesafe.config.Config;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayRestServerCodegen", comments = "Generator version: 7.18.0")@actions.ForwardHeader
public class NotificationApiController extends Controller {

    /** Same default static as play.mvc.Results **/
    static int defaultChunkSize = 1024 * 8;

    private final NotificationApiControllerImpInterface imp;
    private final ObjectMapper mapper;
    private final Config configuration;

    static final org.slf4j.Logger LOG = LoggerFactory.getLogger(NotificationApiController.class);

    @Inject
    private NotificationApiController(Config configuration, NotificationApiControllerImp imp) {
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
    public Result getNotifications(Http.Request request) throws IOException {
        Long number = null;
        Long page = null;
        String authorization = null;
        try {
            String valuenumber = request.getQueryString("number");
            if (valuenumber != null) {
                number = Long.parseLong(valuenumber);
            } else {
                number = null;
            }
            String valuepage = request.getQueryString("page");
            if (valuepage != null) {
                page = Long.parseLong(valuepage);
            } else {
                page = null;
            }
            String valueauthorization = request.header("authorization").orElse(null);
            if (valueauthorization != null) {
                authorization = valueauthorization;
            } else {
                authorization = null;
            }
            
        } catch (Exception e)
        {
            // An exception occured while decoding input parameters
            LOG.warn(e.getMessage());
            return Results.status(Http.Status.BAD_REQUEST);
        }
                try {
                            JavaResponse<List<NotificationSending>> obj = imp.getNotifications(request, authorization, number, page);
                                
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
