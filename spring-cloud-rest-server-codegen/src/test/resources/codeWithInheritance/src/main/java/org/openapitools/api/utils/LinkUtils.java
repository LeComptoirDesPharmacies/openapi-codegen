package org.openapitools.api.utils;

import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.context.EmbeddedValueResolverAware;
import org.springframework.core.annotation.AnnotationUtils;
import org.springframework.stereotype.Component;
import org.springframework.util.MultiValueMap;
import org.springframework.util.StringValueResolver;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.util.UriComponentsBuilder;

import javax.servlet.http.HttpServletRequest;
import java.lang.reflect.Method;
import java.net.URI;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Component
public class LinkUtils implements EmbeddedValueResolverAware {

    private StringValueResolver resolver;

    @Value("${spring.application.name}")
    private String currentServiceName;

    @Override
    public void setEmbeddedValueResolver(StringValueResolver resolver) {
        this.resolver = resolver;
    }

    public String buildLink(NativeWebRequest request, Class api, String operationId, MultiValueMap<String, String> queryParams, String... variables)
    {
        String urlPrefix = resolver.resolveStringValue(AnnotationUtils.findAnnotation(api, RequestMapping.class).value()[0]);
        String urlTemplate = "";
        for (Method method : api.getMethods())
        {
            if (Objects.equals(method.getAnnotation(ApiOperation.class).nickname(), operationId))
            {
                urlTemplate = method.getAnnotation(RequestMapping.class).value()[0];
                break;
            }
        }


        // Compute hostname
        HttpServletRequest servletRequest = request.getNativeRequest(HttpServletRequest.class);
        String hostname = servletRequest.getServerName();
        String scheme = servletRequest.getScheme();
        int port = servletRequest.getServerPort();
        if (Objects.equals(hostname, "localhost")) // Service mesh
        {
            if (api.isAnnotationPresent(FeignClient.class))
            {
                // We are linking an external resource. We should set the associated service name as hostname
                hostname = resolver.resolveStringValue(AnnotationUtils.findAnnotation(api, FeignClient.class).name());
            }
            else
            {
                // We are linking an internal resource. We should set our service name as hostname
                hostname = currentServiceName;
            }
            scheme = "http";
        }

        String uri = UriComponentsBuilder.newInstance()
                .scheme(scheme)
                .host(hostname)
                .path(urlPrefix+urlTemplate)
                .queryParams(queryParams)
                .buildAndExpand(variables).toUriString();
        return uri;
    }

    public URI convertToUpstream(URI serviceURI)
    {
        // Retrieve upstream port
        String serviceName = serviceURI.getHost();
        String baseUrl = resolver.resolveStringValue("${upstream." + serviceName + "}");

        if (Objects.nonNull(baseUrl)) {
            return UriComponentsBuilder
                    .fromUriString(baseUrl)
                    .path(serviceURI.getPath())
                    .query(serviceURI.getQuery())
                    .build().toUri();
        }
        else
        {
            return serviceURI;
        }
    }
}