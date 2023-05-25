package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;

import org.openapitools.client.model.AnyMode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.net.URI;
import utils.RestContext;
import feign.*;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen")
@RestContext(serviceName = "title", prefix = "")
public interface DefaultApiWithUri extends ApiClient.Api {


  /**
   * 
   * 
   * @return AnyMode
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
  })
  AnyMode getMode(URI baseUri);

}
