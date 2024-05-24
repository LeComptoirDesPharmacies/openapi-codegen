package org.openapitools.api;

import org.openapitools.api.config.ServiceWebSecurityConfigurer;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import java.util.StringJoiner;

@Configuration
public class PetsApiWebSecurityConfigurer implements ServiceWebSecurityConfigurer {

    @Override
    public void configure(HttpSecurity http) throws Exception
    {
        http
            .authorizeHttpRequests(authorizationManagerRequestMatcherRegistry ->
                authorizationManagerRequestMatcherRegistry
                    .requestMatchers(HttpMethod.POST, "/v1/pets")
                    
                    
                        .permitAll()
                    .requestMatchers(HttpMethod.GET, "/v1/pets")
                    
                    
                        .permitAll()
                    .requestMatchers(HttpMethod.GET, "/v1/pets/{petId}")
                    
                    
                        .permitAll()
            ;
    }
}