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
public class RouteApiWebSecurityConfig {

    private final JwtTokenProvider jwtTokenProvider;

    @Autowired
    public RouteApiWebSecurityConfig(JwtTokenProvider jwtTokenProvider) {
        this.jwtTokenProvider = jwtTokenProvider;
    }

    @Bean
    public SecurityFilterChain filterChainRouteApi(HttpSecurity http) throws Exception {
        http
            .securityMatchers(matchers -> matchers.requestMatchers(HttpMethod.DELETE, "/v1/route")
                            .requestMatchers(HttpMethod.GET, "/v1/route")
                            .requestMatchers(HttpMethod.POST, "/v1/route")
                            )
            .httpBasic(AbstractHttpConfigurer::disable)
            .csrf(AbstractHttpConfigurer::disable)
            .sessionManagement(httpSecuritySessionManagementConfigurer -> httpSecuritySessionManagementConfigurer.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .with(new JwtSecurityConfigurer(jwtTokenProvider), Customizer.withDefaults())
            .authorizeHttpRequests(authorizationManagerRequestMatcherRegistry ->
                authorizationManagerRequestMatcherRegistry
                    .requestMatchers(HttpMethod.DELETE, "/v1/route")
                        .access(allOf(
                                                hasAnyAuthority(
                            "PUB_READ", 

                            "PUB_WRITE"
                            )
                      ))
                    .requestMatchers(HttpMethod.GET, "/v1/route")
                        .access(allOf(
                        hasAnyRole(
                            "ADMINISTRATOR", 

                            "SELLER_BUYER"
                            )
                                              ))
                    .requestMatchers(HttpMethod.POST, "/v1/route")
                        .access(allOf(
                        hasAnyRole(
                            "ADMINISTRATOR", 

                            "SELLER_BUYER"
                            ),
                        hasAnyAuthority(
                            "PUB_READ", 

                            "PUB_WRITE"
                            )
                      ))
                )
            ;

        return http.build();
    }
}