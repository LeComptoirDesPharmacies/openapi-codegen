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
public class SearchProductApiWebSecurityConfig {

    private final JwtTokenProvider jwtTokenProvider;

    @Autowired
    public SearchProductApiWebSecurityConfig(JwtTokenProvider jwtTokenProvider) {
        this.jwtTokenProvider = jwtTokenProvider;
    }

    @Bean
    public SecurityFilterChain filterChainSearchProductApi(HttpSecurity http) throws Exception {
        http
            .securityMatchers(matchers -> matchers.requestMatchers(HttpMethod.GET, "/api/v1/products/{productId}")
                            .requestMatchers(HttpMethod.GET, "/api/v1/products")
                            .requestMatchers(HttpMethod.GET, "/api/v1/products/testFreeAccess")
                            )
            .httpBasic(AbstractHttpConfigurer::disable)
            .csrf(AbstractHttpConfigurer::disable)
            .sessionManagement(httpSecuritySessionManagementConfigurer -> httpSecuritySessionManagementConfigurer.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .with(new JwtSecurityConfigurer(jwtTokenProvider), Customizer.withDefaults())
            .authorizeHttpRequests(authorizationManagerRequestMatcherRegistry ->
                authorizationManagerRequestMatcherRegistry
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
                    .requestMatchers(HttpMethod.GET, "/api/v1/products/testFreeAccess")
                        .permitAll()
                )
            ;

        return http.build();
    }
}