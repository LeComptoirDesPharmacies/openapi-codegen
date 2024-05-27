package org.openapitools.api.config;

import org.openapitools.api.security.jwt.JwtSecurityConfigurer;
import org.openapitools.api.security.jwt.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

import java.util.List;

@Configuration
@Order(2)
public class ServicesSecurityConfig {

    private final JwtTokenProvider jwtTokenProvider;
    private final List<ServiceWebSecurityConfigurer> serviceWebSecurityConfigurers;

    @Autowired
    public ServicesSecurityConfig(JwtTokenProvider jwtTokenProvider, List<ServiceWebSecurityConfigurer> serviceWebSecurityConfigurers) {
        this.jwtTokenProvider = jwtTokenProvider;
        this.serviceWebSecurityConfigurers = serviceWebSecurityConfigurers;
    }

    @Bean
    public SecurityFilterChain filterChainServices(HttpSecurity http) throws Exception {
        http
            .httpBasic(AbstractHttpConfigurer::disable)
            .csrf(AbstractHttpConfigurer::disable)
            .sessionManagement(httpSecuritySessionManagementConfigurer -> httpSecuritySessionManagementConfigurer.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .with(new JwtSecurityConfigurer(jwtTokenProvider), Customizer.withDefaults());

        for(ServiceWebSecurityConfigurer configurer : serviceWebSecurityConfigurers)
        {
            configurer.configure(http);
        }

        return http.build();
    }
}