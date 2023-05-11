package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;

import org.openapitools.client.model.NotificationSending;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.net.URI;
import utils.RestContext;
import feign.*;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen")
@RestContext(serviceName = "LCDP REST API", prefix = "/v1")
public interface NotificationApiWithUri extends ApiClient.Api {


  /**
   * Request all notifications
   * 
   * @param authorization  (optional)
   * @param number Number of notifications (optional)
   * @param page Page number to search for (optional)
   * @return List&lt;NotificationSending&gt;
   */
  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
    "authorization: {authorization}"
  })
  List<NotificationSending> getNotifications(URI baseUri, String authorization, Long number, Long page);

}
