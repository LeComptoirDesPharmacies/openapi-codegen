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
public class ProductsApiWebSecurityConfigurer implements ServiceWebSecurityConfigurer {

    @Override
    public void configure(HttpSecurity http) throws Exception
    {
        http
          .requestMatchers()
            .antMatchers(HttpMethod.POST, "/api/v1/products")
          .and()
          .authorizeRequests()
              .antMatchers(HttpMethod.POST, "/api/v1/products")
                  .access(new StringJoiner(" and ")
                      .add(hasAnyRole(
                        "ADMINISTRATOR", 
                        "SELLER_BUYER", 
                        "LABORATORY", 
                        "TEST", 
                        "HOLLIDAYS", 
                        "UNPAID", 
                        "LITIGATION"
                      ))
                      .toString()
                  )
          .and()
          .requestMatchers()
            .antMatchers(HttpMethod.POST, "/api/v1/products/{productId}/images")
          .and()
          .authorizeRequests()
              .antMatchers(HttpMethod.POST, "/api/v1/products/{productId}/images")
                  .access(new StringJoiner(" and ")
                      .add(hasAnyRole(
                        "ADMINISTRATOR", 
                        "LABORATORY"
                      ))
                      .toString()
                  )
          .and()
          .requestMatchers()
            .antMatchers(HttpMethod.POST, "/api/v1/products/{productId}/proscriptions")
          .and()
          .authorizeRequests()
              .antMatchers(HttpMethod.POST, "/api/v1/products/{productId}/proscriptions")
                  .access(new StringJoiner(" and ")
                      .add(hasAnyRole(
                        "ADMINISTRATOR"
                      ))
                      .toString()
                  )
          .and()
          .requestMatchers()
            .antMatchers(HttpMethod.DELETE, "/api/v1/products/{productId}/images/{imageId}")
          .and()
          .authorizeRequests()
              .antMatchers(HttpMethod.DELETE, "/api/v1/products/{productId}/images/{imageId}")
                  .access(new StringJoiner(" and ")
                      .add(hasAnyRole(
                        "ADMINISTRATOR", 
                        "LABORATORY"
                      ))
                      .toString()
                  )
          .and()
          .requestMatchers()
            .antMatchers(HttpMethod.DELETE, "/api/v1/products/{productId}/proscriptions/{proscriptionId}")
          .and()
          .authorizeRequests()
              .antMatchers(HttpMethod.DELETE, "/api/v1/products/{productId}/proscriptions/{proscriptionId}")
                  .access(new StringJoiner(" and ")
                      .add(hasAnyRole(
                        "ADMINISTRATOR"
                      ))
                      .toString()
                  )
          .and()
          .requestMatchers()
            .antMatchers(HttpMethod.GET, "/api/v1/products/{productId}")
          .and()
          .authorizeRequests()
              .antMatchers(HttpMethod.GET, "/api/v1/products/{productId}")
                  .access(new StringJoiner(" and ")
                      .add(hasAnyRole(
                        "ADMINISTRATOR", 
                        "SELLER_BUYER", 
                        "LABORATORY", 
                        "TEST", 
                        "HOLLIDAYS", 
                        "UNPAID", 
                        "LITIGATION"
                      ))
                      .toString()
                  )
          .and()
          .requestMatchers()
            .antMatchers(HttpMethod.GET, "/api/v1/products/{productId}/images/{imageId}")
          .and()
          .authorizeRequests()
              .antMatchers(HttpMethod.GET, "/api/v1/products/{productId}/images/{imageId}")
                  .access(new StringJoiner(" and ")
                      .add(hasAnyRole(
                        "ADMINISTRATOR", 
                        "LABORATORY"
                      ))
                      .toString()
                  )
          .and()
          .requestMatchers()
            .antMatchers(HttpMethod.GET, "/api/v1/products/{productId}/images")
          .and()
          .authorizeRequests()
              .antMatchers(HttpMethod.GET, "/api/v1/products/{productId}/images")
                  .access(new StringJoiner(" and ")
                      .add(hasAnyRole(
                        "ADMINISTRATOR", 
                        "LABORATORY"
                      ))
                      .toString()
                  )
          .and()
          .requestMatchers()
            .antMatchers(HttpMethod.GET, "/api/v1/products/{productId}/proscriptions")
          .and()
          .authorizeRequests()
              .antMatchers(HttpMethod.GET, "/api/v1/products/{productId}/proscriptions")
                  .access(new StringJoiner(" and ")
                      .add(hasAnyRole(
                        "ADMINISTRATOR"
                      ))
                      .toString()
                  )
          .and()
          .requestMatchers()
            .antMatchers(HttpMethod.GET, "/api/v1/products/secondary-types")
          .and()
          .authorizeRequests()
              .antMatchers(HttpMethod.GET, "/api/v1/products/secondary-types")
                  .access(new StringJoiner(" and ")
                      .add(hasAnyRole(
                        "ADMINISTRATOR", 
                        "SELLER_BUYER", 
                        "LABORATORY", 
                        "TEST", 
                        "HOLLIDAYS", 
                        "UNPAID", 
                        "LITIGATION"
                      ))
                      .toString()
                  )
          .and()
          .requestMatchers()
            .antMatchers(HttpMethod.GET, "/api/v1/products/types")
          .and()
          .authorizeRequests()
              .antMatchers(HttpMethod.GET, "/api/v1/products/types")
                  .access(new StringJoiner(" and ")
                      .add(hasAnyRole(
                        "ADMINISTRATOR", 
                        "SELLER_BUYER", 
                        "LABORATORY", 
                        "TEST", 
                        "HOLLIDAYS", 
                        "UNPAID", 
                        "LITIGATION"
                      ))
                      .toString()
                  )
          .and()
          .requestMatchers()
            .antMatchers(HttpMethod.GET, "/api/v1/products")
          .and()
          .authorizeRequests()
              .antMatchers(HttpMethod.GET, "/api/v1/products")
                  .access(new StringJoiner(" and ")
                      .add(hasAnyRole(
                        "ADMINISTRATOR", 
                        "SELLER_BUYER", 
                        "LABORATORY", 
                        "TEST", 
                        "HOLLIDAYS", 
                        "UNPAID", 
                        "LITIGATION"
                      ))
                      .toString()
                  )
          .and()
          .requestMatchers()
            .antMatchers(HttpMethod.PUT, "/api/v1/products/{productId}/vidal-package")
          .and()
          .authorizeRequests()
              .antMatchers(HttpMethod.PUT, "/api/v1/products/{productId}/vidal-package")
                  .access(new StringJoiner(" and ")
                      .add(hasAnyRole(
                        "ADMINISTRATOR", 
                        "SELLER_BUYER", 
                        "LABORATORY", 
                        "TEST", 
                        "HOLLIDAYS", 
                        "UNPAID", 
                        "LITIGATION"
                      ))
                      .toString()
                  )
          .and()
          .requestMatchers()
            .antMatchers(HttpMethod.GET, "/api/v1/products/testFreeAccess")
          .and()
          .authorizeRequests()
              .antMatchers(HttpMethod.GET, "/api/v1/products/testFreeAccess")
                  .permitAll()
          .and()
          .requestMatchers()
            .antMatchers(HttpMethod.PATCH, "/api/v1/products/{productId}")
          .and()
          .authorizeRequests()
              .antMatchers(HttpMethod.PATCH, "/api/v1/products/{productId}")
                  .access(new StringJoiner(" and ")
                      .add(hasAnyRole(
                        "ADMINISTRATOR", 
                        "SELLER_BUYER", 
                        "LABORATORY", 
                        "TEST", 
                        "HOLLIDAYS", 
                        "UNPAID", 
                        "LITIGATION"
                      ))
                      .toString()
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