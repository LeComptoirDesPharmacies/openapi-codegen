package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.net.URI;
import utils.RestContext;
import feign.*;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen")
@RestContext(serviceName = "LCDP REST API", prefix = "/api/v1")
public interface ManageRfiApiWithUri extends ApiClient.Api {


  /**
   * Contact form
   * 
   */
  @RequestLine("POST")
  @Headers({
    "Accept: application/json",
  })
  void createRfi(URI baseUri);

}
