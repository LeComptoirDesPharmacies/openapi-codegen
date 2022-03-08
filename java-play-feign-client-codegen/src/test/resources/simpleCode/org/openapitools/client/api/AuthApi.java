package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;

import org.openapitools.client.model.Credential;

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
   * @param credential Credentials to use in order to create the session (required)
   * @return String
   */
  @RequestLine("POST /session")
  @Headers({
    "Content-Type: application/json",
    "Accept: application/json",
  })
  String login(Credential credential);

  /**
   * Delete an existing session
   * 
   * @param sessionId Session id to delete (required)
   * @param authorization  (optional)
   */
  @RequestLine("DELETE /session/{sessionId}")
  @Headers({
    "Accept: application/json",
    "authorization: {authorization}"
  })
  void logout(@Param("sessionId") Long sessionId, @Param("authorization") String authorization);
}
