package org.openapitools.api;

import org.openapitools.api.config.ServiceWebSecurityConfigurer;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import java.util.StringJoiner;

@Configuration
public class ProductsApiWebSecurityConfigurer implements ServiceWebSecurityConfigurer {

    @Override
    public void configure(HttpSecurity http) throws Exception
    {
        http
            .authorizeHttpRequests(authorizationManagerRequestMatcherRegistry ->
                authorizationManagerRequestMatcherRegistry
                    .requestMatchers(HttpMethod.POST, "/api/v1/products")
                    .hasAnyRole(
                        "ADMINISTRATOR", 
                        "SELLER_BUYER", 
                        "LABORATORY", 
                        "TEST", 
                        "HOLLIDAYS", 
                        "UNPAID", 
                        "LITIGATION"
                        )
                    
                    )
                    .requestMatchers(HttpMethod.POST, "/api/v1/products/{productId}/images")
                    .hasAnyRole(
                        "ADMINISTRATOR", 
                        "LABORATORY"
                        )
                    
                    )
                    .requestMatchers(HttpMethod.POST, "/api/v1/products/{productId}/proscriptions")
                    .hasAnyRole(
                        "ADMINISTRATOR"
                        )
                    
                    )
                    .requestMatchers(HttpMethod.DELETE, "/api/v1/products/{productId}/images/{imageId}")
                    .hasAnyRole(
                        "ADMINISTRATOR", 
                        "LABORATORY"
                        )
                    
                    )
                    .requestMatchers(HttpMethod.DELETE, "/api/v1/products/{productId}/proscriptions/{proscriptionId}")
                    .hasAnyRole(
                        "ADMINISTRATOR"
                        )
                    
                    )
                    .requestMatchers(HttpMethod.GET, "/api/v1/products/{productId}")
                    .hasAnyRole(
                        "ADMINISTRATOR", 
                        "SELLER_BUYER", 
                        "LABORATORY", 
                        "TEST", 
                        "HOLLIDAYS", 
                        "UNPAID", 
                        "LITIGATION"
                        )
                    
                    )
                    .requestMatchers(HttpMethod.GET, "/api/v1/products/{productId}/images/{imageId}")
                    .hasAnyRole(
                        "ADMINISTRATOR", 
                        "LABORATORY"
                        )
                    
                    )
                    .requestMatchers(HttpMethod.GET, "/api/v1/products/{productId}/images")
                    .hasAnyRole(
                        "ADMINISTRATOR", 
                        "LABORATORY"
                        )
                    
                    )
                    .requestMatchers(HttpMethod.GET, "/api/v1/products/{productId}/proscriptions")
                    .hasAnyRole(
                        "ADMINISTRATOR"
                        )
                    
                    )
                    .requestMatchers(HttpMethod.GET, "/api/v1/products/secondary-types")
                    .hasAnyRole(
                        "ADMINISTRATOR", 
                        "SELLER_BUYER", 
                        "LABORATORY", 
                        "TEST", 
                        "HOLLIDAYS", 
                        "UNPAID", 
                        "LITIGATION"
                        )
                    
                    )
                    .requestMatchers(HttpMethod.GET, "/api/v1/products/types")
                    .hasAnyRole(
                        "ADMINISTRATOR", 
                        "SELLER_BUYER", 
                        "LABORATORY", 
                        "TEST", 
                        "HOLLIDAYS", 
                        "UNPAID", 
                        "LITIGATION"
                        )
                    
                    )
                    .requestMatchers(HttpMethod.GET, "/api/v1/products")
                    .hasAnyRole(
                        "ADMINISTRATOR", 
                        "SELLER_BUYER", 
                        "LABORATORY", 
                        "TEST", 
                        "HOLLIDAYS", 
                        "UNPAID", 
                        "LITIGATION"
                        )
                    
                    )
                    .requestMatchers(HttpMethod.PUT, "/api/v1/products/{productId}/vidal-package")
                    .hasAnyRole(
                        "ADMINISTRATOR", 
                        "SELLER_BUYER", 
                        "LABORATORY", 
                        "TEST", 
                        "HOLLIDAYS", 
                        "UNPAID", 
                        "LITIGATION"
                        )
                    
                    )
                    .requestMatchers(HttpMethod.GET, "/api/v1/products/testFreeAccess")
                        .permitAll()
                    .requestMatchers(HttpMethod.PATCH, "/api/v1/products/{productId}")
                    .hasAnyRole(
                        "ADMINISTRATOR", 
                        "SELLER_BUYER", 
                        "LABORATORY", 
                        "TEST", 
                        "HOLLIDAYS", 
                        "UNPAID", 
                        "LITIGATION"
                        )
                    
                    )
            ;
    }
}