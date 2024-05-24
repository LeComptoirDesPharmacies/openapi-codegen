package org.openapitools.api;

import org.openapitools.api.config.ServiceWebSecurityConfigurer;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import java.util.StringJoiner;

@Configuration
public class RouteApiWebSecurityConfigurer implements ServiceWebSecurityConfigurer {

    @Override
    public void configure(HttpSecurity http) throws Exception
    {
        http
            .authorizeHttpRequests(authorizationManagerRequestMatcherRegistry ->
                authorizationManagerRequestMatcherRegistry
                    .requestMatchers(HttpMethod.DELETE, "/v1/route")
                    
                    .hasAnyAuthority(
                        "PUB_READ", 
                        "PUB_WRITE"
                        )
                    )
                    .requestMatchers(HttpMethod.GET, "/v1/route")
                    .hasAnyRole(
                        "ADMINISTRATOR", 
                        "SELLER_BUYER"
                        )
                    
                    )
                    .requestMatchers(HttpMethod.POST, "/v1/route")
                    .hasAnyRole(
                        "ADMINISTRATOR", 
                        "SELLER_BUYER"
                        )
                    .hasAnyAuthority(
                        "PUB_READ", 
                        "PUB_WRITE"
                        )
                    )
            ;
    }
}