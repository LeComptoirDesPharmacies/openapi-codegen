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
import org.springframework.util.Assert;
import org.springframework.util.StringUtils;

import java.util.StringJoiner;

@Configuration
public class RouteApiWebSecurityConfigurer implements ServiceWebSecurityConfigurer {

    @Override
    public void configure(HttpSecurity http) throws Exception
    {
        http
          .requestMatchers()
            .antMatchers(HttpMethod.DELETE, "/v1/route")
          .and()
          .authorizeRequests()
              .antMatchers(HttpMethod.DELETE, "/v1/route")
                  .access(new StringJoiner(" and ")
                      
                      .add(hasAnyAuthority(
                        "PUB_READ", 
                        "PUB_WRITE"
                      )).toString()
                  )
          .and()
          .requestMatchers()
            .antMatchers(HttpMethod.GET, "/v1/route")
          .and()
          .authorizeRequests()
              .antMatchers(HttpMethod.GET, "/v1/route")
                  .access(new StringJoiner(" and ")
                      .add(hasAnyRole(
                        "ADMINISTRATOR", 
                        "SELLER_BUYER"
                      ))
                      .toString()
                  )
          .and()
          .requestMatchers()
            .antMatchers(HttpMethod.POST, "/v1/route")
          .and()
          .authorizeRequests()
              .antMatchers(HttpMethod.POST, "/v1/route")
                  .access(new StringJoiner(" and ")
                      .add(hasAnyRole(
                        "ADMINISTRATOR", 
                        "SELLER_BUYER"
                      ))
                      .add(hasAnyAuthority(
                        "PUB_READ", 
                        "PUB_WRITE"
                      )).toString()
                  )
          
          ;
    }

    /** THE FOLLOWING CODE COME FROM ExpressionUrlAuthorizationConfigurer class **/
    private static String hasAnyRole(String... authorities) {
		String anyAuthorities = StringUtils.arrayToDelimitedString(authorities,
				"','ROLE_");
		return "hasAnyRole('ROLE_" + anyAuthorities + "')";
	}

	private static String hasRole(String role) {
		Assert.notNull(role, "role cannot be null");
		if (role.startsWith("ROLE_")) {
			throw new IllegalArgumentException(
					"role should not start with 'ROLE_' since it is automatically inserted. Got '"
							+ role + "'");
		}
		return "hasRole('ROLE_" + role + "')";
	}

	private static String hasAuthority(String authority) {
		return "hasAuthority('" + authority + "')";
	}

	private static String hasAnyAuthority(String... authorities) {
		String anyAuthorities = StringUtils.arrayToDelimitedString(authorities, "','");
		return "hasAnyAuthority('" + anyAuthorities + "')";
	}
}