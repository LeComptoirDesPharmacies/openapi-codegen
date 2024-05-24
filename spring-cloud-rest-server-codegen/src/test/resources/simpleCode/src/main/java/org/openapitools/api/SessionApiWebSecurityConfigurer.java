package org.openapitools.api;

import org.openapitools.api.config.ServiceWebSecurityConfigurer;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import java.util.StringJoiner;

@Configuration
public class SessionApiWebSecurityConfigurer implements ServiceWebSecurityConfigurer {

    @Override
    public void configure(HttpSecurity http) throws Exception
    {
        http
            .authorizeHttpRequests(authorizationManagerRequestMatcherRegistry ->
                authorizationManagerRequestMatcherRegistry
                    .requestMatchers(HttpMethod.POST, "/v1/session")
                    .hasAnyRole(
                        "ADMINISTRATOR"
                        )
                    
                    .requestMatchers(HttpMethod.DELETE, "/v1/session/{sessionId}")
                    
                    
                        .permitAll()
            ;
    }
}