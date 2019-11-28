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
public class PetsApiWebSecurityConfigurer implements ServiceWebSecurityConfigurer {

    @Override
    public void configure(HttpSecurity http) throws Exception
    {
        http
          .requestMatchers()
            .antMatchers(HttpMethod.POST, "/v1/pets")
          .and()
          .authorizeRequests()
              .antMatchers(HttpMethod.POST, "/v1/pets")
                  .permitAll()
          .and()
          .requestMatchers()
            .antMatchers(HttpMethod.GET, "/v1/pets")
          .and()
          .authorizeRequests()
              .antMatchers(HttpMethod.GET, "/v1/pets")
                  .permitAll()
          .and()
          .requestMatchers()
            .antMatchers(HttpMethod.GET, "/v1/pets/{petId}")
          .and()
          .authorizeRequests()
              .antMatchers(HttpMethod.GET, "/v1/pets/{petId}")
                  .permitAll()
          
          ;
    }
}