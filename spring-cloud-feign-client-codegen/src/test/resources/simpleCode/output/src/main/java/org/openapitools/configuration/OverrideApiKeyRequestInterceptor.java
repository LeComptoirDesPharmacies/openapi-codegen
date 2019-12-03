package org.openapitools.configuration;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import feign.Util;


public class OverrideApiKeyRequestInterceptor extends ApiKeyRequestInterceptor {

  public OverrideApiKeyRequestInterceptor(String location, String name, String value) {
    super(location, name, value);
  }

  @Override
  public void apply(RequestTemplate requestTemplate) {

    String token = AuthorizationTokenSetCondition.getAuthorizationToken();
    if(token != null)
      requestTemplate.header("authorization", "Bearer " + token);

    super.apply(requestTemplate);
  }
}