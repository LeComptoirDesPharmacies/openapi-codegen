package org.openapitools.configuration;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import feign.Util;

import java.util.Objects;

public class DynamicApiKeyRequestInterceptor  implements RequestInterceptor {
  private final String location;
  private final String name;
  private AuthorizationToken dynamicValue;

  public DynamicApiKeyRequestInterceptor(String location, String name, AuthorizationToken dynamicValue) {
    this.location = location;
    this.name = name;
    this.dynamicValue = dynamicValue;
  }

  @Override
  public void apply(RequestTemplate requestTemplate) {
    String value = dynamicValue.getToken();

    if (Objects.nonNull(value))
    {
      if(location.equals("header")) {
        requestTemplate.header(name, value);
      } else if(location.equals("query")) {
        requestTemplate.query(name, value);
      }
    }
  }
}