package org.openapitools.configuration;

import feign.RequestInterceptor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.openapitools.api.security.jwt.JsonWebTokenAuthentication;

@Configuration
@EnableConfigurationProperties
public class ClientConfiguration {

  @Value("${spring.application.version}")
  private String appVersion;

  @Bean
  public RequestInterceptor VersionRequestInterceptor() {
    return new ApiKeyRequestInterceptor("header", "x-version", appVersion);
  }

  @Bean
  public RequestInterceptor TokenRequestInterceptor() {
    return new ApiKeyRequestInterceptor("header", "authorization", this.getAuthorizationToken());
  }

  private String getAuthorizationToken() {
     String token = null;
     Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

     if (authentication != null && authentication.getClass().isAssignableFrom(JsonWebTokenAuthentication.class)) {
      JsonWebTokenAuthentication jwtAuthentication = (JsonWebTokenAuthentication) authentication;
      token = jwtAuthentication.getToken();
     }
     return token;
  }
}
