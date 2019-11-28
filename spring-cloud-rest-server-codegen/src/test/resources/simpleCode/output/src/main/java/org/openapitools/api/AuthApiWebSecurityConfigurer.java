package org.openapitools.api;

import org.openapitools.api.config.ServiceWebSecurityConfigurer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;

@Configuration
public class AuthApiWebSecurityConfigurer implements ServiceWebSecurityConfigurer {

    @Override
    public void configure(HttpSecurity http) throws Exception
    {
        http
          .requestMatchers()
            .antMatchers(HttpMethod.POST, "/v1/session")
          .and()
          .authorizeRequests()
              .antMatchers(HttpMethod.POST, "/v1/session")
                  .hasAnyRole(
                      "ADMINISTRATOR"
                  )
          .and()
          .requestMatchers()
            .antMatchers(HttpMethod.DELETE, "/v1/session/{sessionId}")
          .and()
          .authorizeRequests()
              .antMatchers(HttpMethod.DELETE, "/v1/session/{sessionId}")
                  .permitAll()
          
          ;
    }
}