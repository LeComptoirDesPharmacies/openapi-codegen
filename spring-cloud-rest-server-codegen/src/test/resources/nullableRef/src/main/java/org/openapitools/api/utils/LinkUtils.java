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
import java.util.Optional;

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
        String hostname = "localhost";
        String scheme = "http";
        String port = null;
        if (Objects.nonNull(request)) {
            HttpServletRequest servletRequest = request.getNativeRequest(HttpServletRequest.class); // Retrieve the original request
            // Note: the header can contains multiple values if we get through multiple proxy, only take the first one (See : https://docs.aws.amazon.com/elasticloadbalancing/latest/classic/x-forwarded-headers.html#x-forwarded-for)
            hostname = Optional.ofNullable(servletRequest.getHeader("X-Forwarded-Host")).map(elt -> elt.split(",")[0]).orElse(servletRequest.getServerName());
            scheme = Optional.ofNullable(servletRequest.getHeader("X-Forwarded-Proto")).map(elt -> elt.split(",")[0]).orElse(servletRequest.getScheme());
            port = Optional.ofNullable(servletRequest.getHeader("X-Forwarded-Port")).map(elt -> elt.split(",")[0]).orElse(Integer.toString(servletRequest.getServerPort()));

            String[] hostAndPort = hostname.split(":", 2);
            if (hostAndPort.length == 2)
            {
                hostname = hostAndPort[0];
                port = hostAndPort[1];
            }
        }

        if (Objects.equals(hostname, "localhost")) // Service mesh
        {
            hostname = currentServiceName;
            scheme = null;
            port = null;
        }

        if ((Objects.equals(scheme, "http") && Objects.equals(port, "80")) || (Objects.equals(scheme, "https") && Objects.equals(port, "443"))) {
            port = null;
        }

        String uri = UriComponentsBuilder.newInstance()
                .scheme(scheme)
                .host(hostname)
                .port(port)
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