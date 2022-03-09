package org.openapitools.configuration;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import feign.Util;

import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;

public class DynamicApiKeyRequestInterceptor  implements RequestInterceptor {
  private final String location;
  private final String name;
  private Supplier<String> dynamicValue;

  public DynamicApiKeyRequestInterceptor(String location, String name, Supplier<String> dynamicValue) {
    this.location = location;
    this.name = name;
    this.dynamicValue = dynamicValue;
  }

  @Override
  public void apply(RequestTemplate requestTemplate) {
    String value = dynamicValue.get();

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