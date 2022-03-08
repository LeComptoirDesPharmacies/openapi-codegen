package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;

import org.openapitools.client.model.AnyMode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import utils.RestContext;
import feign.*;


@RestContext(serviceName = "title", prefix = "")
public interface DefaultApi extends ApiClient.Api {


  /**
   * 
   * 
   * @return AnyMode
   */
  @RequestLine("GET /modes")
  @Headers({
    "Accept: application/json",
  })
  AnyMode getMode();
}
