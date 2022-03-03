package org.openapitools.api.security.jwt;

import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;

public class JsonWebTokenAuthentication extends AbstractAuthenticationToken {
    private UserDetails userDetails;

    private String token;

    public JsonWebTokenAuthentication(UserDetails userDetails, String token)
    {
        super(userDetails.getAuthorities());
        this.userDetails = userDetails;
        this.token = token;
        super.setAuthenticated(true);
    }

    @Override
    public Object getCredentials() {
        return this.userDetails.getAuthorities();
    }

    @Override
    public Object getPrincipal() {
        return this.userDetails;
    }

    public String getToken() {
        return this.token;
    }
}
