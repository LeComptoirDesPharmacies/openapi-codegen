package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;

import org.openapitools.client.model.Credential;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.net.URI;
import utils.RestContext;
import feign.*;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen")
@RestContext(serviceName = "LCDP REST API", prefix = "/v1")
public interface AuthApiWithUri extends ApiClient.Api {


  /**
   * Create a new session
   * 
   * @param credential Credentials to use in order to create the session (required)
   * @return String
   */
  @RequestLine("POST")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  String login(URI baseUri, Credential credential);


  /**
   * Delete an existing session
   * 
   * @param sessionId Session id to delete (required)
   * @param authorization  (optional)
   */
  @RequestLine("DELETE")
  @Headers({
    "Accept: application/json",
    "authorization: {authorization}"
  })
  void logout(URI baseUri, Long sessionId, String authorization);

}
