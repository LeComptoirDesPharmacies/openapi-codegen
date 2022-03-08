package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;

import org.openapitools.client.model.AnyAuthenticationCredential;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import utils.RestContext;
import feign.*;


@RestContext(serviceName = "LCDP REST API", prefix = "/v1")
public interface AuthApi extends ApiClient.Api {


  /**
   * Create a new session
   * 
   * @param anyAuthenticationCredential Credentials to use in order to create the session (required)
   */
  @RequestLine("POST /token")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  void login(AnyAuthenticationCredential anyAuthenticationCredential);
}
