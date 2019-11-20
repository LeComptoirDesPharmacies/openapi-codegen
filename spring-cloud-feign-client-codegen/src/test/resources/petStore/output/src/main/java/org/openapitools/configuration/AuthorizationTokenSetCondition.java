package org.openapitools.configuration;

import org.openapitools.api.security.jwt.JsonWebTokenAuthentication;
import org.springframework.context.annotation.Condition;
import org.springframework.context.annotation.ConditionContext;
import org.springframework.core.type.AnnotatedTypeMetadata;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Objects;

public class AuthorizationTokenSetCondition implements Condition {

    @Override
    public boolean matches(ConditionContext conditionContext, AnnotatedTypeMetadata annotatedTypeMetadata) {

      return Objects.nonNull(this.getAuthorizationToken());
    }

    public static String getAuthorizationToken() {
       String token = null;
       Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

       if (authentication != null && authentication.getClass().isAssignableFrom(JsonWebTokenAuthentication.class)) {
        JsonWebTokenAuthentication jwtAuthentication = (JsonWebTokenAuthentication) authentication;
        token = jwtAuthentication.getToken();
       }
       return token;
    }
}