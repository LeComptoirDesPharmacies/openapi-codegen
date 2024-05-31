package org.openapitools.api;

import org.openapitools.api.security.jwt.JwtSecurityConfigurer;
import org.openapitools.api.security.jwt.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.authorization.AuthorityAuthorizationManager.hasAnyAuthority;
import static org.springframework.security.authorization.AuthorityAuthorizationManager.hasAnyRole;
import static org.springframework.security.authorization.AuthorizationManagers.allOf;

@Configuration
public class ProductsApiWebSecurityConfig {

    private final JwtTokenProvider jwtTokenProvider;

    @Autowired
    public ProductsApiWebSecurityConfig(JwtTokenProvider jwtTokenProvider) {
        this.jwtTokenProvider = jwtTokenProvider;
    }

    @Bean
    public SecurityFilterChain filterChainProductsApi(HttpSecurity http) throws Exception {
        http
            .securityMatchers(matchers -> matchers.requestMatchers(HttpMethod.POST, "/api/v1/products")
                            .requestMatchers(HttpMethod.POST, "/api/v1/products/{productId}/images")
                            .requestMatchers(HttpMethod.POST, "/api/v1/products/{productId}/proscriptions")
                            .requestMatchers(HttpMethod.DELETE, "/api/v1/products/{productId}/images/{imageId}")
                            .requestMatchers(HttpMethod.DELETE, "/api/v1/products/{productId}/proscriptions/{proscriptionId}")
                            .requestMatchers(HttpMethod.GET, "/api/v1/products/{productId}")
                            .requestMatchers(HttpMethod.GET, "/api/v1/products/{productId}/images/{imageId}")
                            .requestMatchers(HttpMethod.GET, "/api/v1/products/{productId}/images")
                            .requestMatchers(HttpMethod.GET, "/api/v1/products/{productId}/proscriptions")
                            .requestMatchers(HttpMethod.GET, "/api/v1/products/secondary-types")
                            .requestMatchers(HttpMethod.GET, "/api/v1/products/types")
                            .requestMatchers(HttpMethod.GET, "/api/v1/products")
                            .requestMatchers(HttpMethod.PUT, "/api/v1/products/{productId}/vidal-package")
                            .requestMatchers(HttpMethod.GET, "/api/v1/products/testFreeAccess")
                            .requestMatchers(HttpMethod.PATCH, "/api/v1/products/{productId}")
                            )
            .httpBasic(AbstractHttpConfigurer::disable)
            .csrf(AbstractHttpConfigurer::disable)
            .sessionManagement(httpSecuritySessionManagementConfigurer -> httpSecuritySessionManagementConfigurer.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .with(new JwtSecurityConfigurer(jwtTokenProvider), Customizer.withDefaults())
            .authorizeHttpRequests(authorizationManagerRequestMatcherRegistry ->
                authorizationManagerRequestMatcherRegistry
                    .requestMatchers(HttpMethod.POST, "/api/v1/products")
                        .access(allOf(
                        hasAnyRole(
                            "ADMINISTRATOR", 

                            "SELLER_BUYER", 

                            "LABORATORY", 

                            "TEST", 

                            "HOLLIDAYS", 

                            "UNPAID", 

                            "LITIGATION"
                            )
                                              ))
                    .requestMatchers(HttpMethod.POST, "/api/v1/products/{productId}/images")
                        .access(allOf(
                        hasAnyRole(
                            "ADMINISTRATOR", 

                            "LABORATORY"
                            )
                                              ))
                    .requestMatchers(HttpMethod.POST, "/api/v1/products/{productId}/proscriptions")
                        .access(allOf(
                        hasAnyRole(
                            "ADMINISTRATOR"
                            )
                                              ))
                    .requestMatchers(HttpMethod.DELETE, "/api/v1/products/{productId}/images/{imageId}")
                        .access(allOf(
                        hasAnyRole(
                            "ADMINISTRATOR", 

                            "LABORATORY"
                            )
                                              ))
                    .requestMatchers(HttpMethod.DELETE, "/api/v1/products/{productId}/proscriptions/{proscriptionId}")
                        .access(allOf(
                        hasAnyRole(
                            "ADMINISTRATOR"
                            )
                                              ))
                    .requestMatchers(HttpMethod.GET, "/api/v1/products/{productId}")
                        .access(allOf(
                        hasAnyRole(
                            "ADMINISTRATOR", 

                            "SELLER_BUYER", 

                            "LABORATORY", 

                            "TEST", 

                            "HOLLIDAYS", 

                            "UNPAID", 

                            "LITIGATION"
                            )
                                              ))
                    .requestMatchers(HttpMethod.GET, "/api/v1/products/{productId}/images/{imageId}")
                        .access(allOf(
                        hasAnyRole(
                            "ADMINISTRATOR", 

                            "LABORATORY"
                            )
                                              ))
                    .requestMatchers(HttpMethod.GET, "/api/v1/products/{productId}/images")
                        .access(allOf(
                        hasAnyRole(
                            "ADMINISTRATOR", 

                            "LABORATORY"
                            )
                                              ))
                    .requestMatchers(HttpMethod.GET, "/api/v1/products/{productId}/proscriptions")
                        .access(allOf(
                        hasAnyRole(
                            "ADMINISTRATOR"
                            )
                                              ))
                    .requestMatchers(HttpMethod.GET, "/api/v1/products/secondary-types")
                        .access(allOf(
                        hasAnyRole(
                            "ADMINISTRATOR", 

                            "SELLER_BUYER", 

                            "LABORATORY", 

                            "TEST", 

                            "HOLLIDAYS", 

                            "UNPAID", 

                            "LITIGATION"
                            )
                                              ))
                    .requestMatchers(HttpMethod.GET, "/api/v1/products/types")
                        .access(allOf(
                        hasAnyRole(
                            "ADMINISTRATOR", 

                            "SELLER_BUYER", 

                            "LABORATORY", 

                            "TEST", 

                            "HOLLIDAYS", 

                            "UNPAID", 

                            "LITIGATION"
                            )
                                              ))
                    .requestMatchers(HttpMethod.GET, "/api/v1/products")
                        .access(allOf(
                        hasAnyRole(
                            "ADMINISTRATOR", 

                            "SELLER_BUYER", 

                            "LABORATORY", 

                            "TEST", 

                            "HOLLIDAYS", 

                            "UNPAID", 

                            "LITIGATION"
                            )
                                              ))
                    .requestMatchers(HttpMethod.PUT, "/api/v1/products/{productId}/vidal-package")
                        .access(allOf(
                        hasAnyRole(
                            "ADMINISTRATOR", 

                            "SELLER_BUYER", 

                            "LABORATORY", 

                            "TEST", 

                            "HOLLIDAYS", 

                            "UNPAID", 

                            "LITIGATION"
                            )
                                              ))
                    .requestMatchers(HttpMethod.GET, "/api/v1/products/testFreeAccess")
                        .permitAll()
                    .requestMatchers(HttpMethod.PATCH, "/api/v1/products/{productId}")
                        .access(allOf(
                        hasAnyRole(
                            "ADMINISTRATOR", 

                            "SELLER_BUYER", 

                            "LABORATORY", 

                            "TEST", 

                            "HOLLIDAYS", 

                            "UNPAID", 

                            "LITIGATION"
                            )
                                              ))
                )
            ;

        return http.build();
    }
}