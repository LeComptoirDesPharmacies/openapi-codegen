package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.EncodingUtils;
import org.openapitools.client.model.ApiResponse;

import org.openapitools.client.model.NotificationSending;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.net.URI;
import feign.*;
import org.springframework.web.bind.annotation.RequestHeader;
import utils.RestContext;

@javax.annotation.Generated(value = "fr.lcdp.codegen.JavaPlayFeignClientCodegen")
@RestContext(serviceName = "LCDP REST API", prefix = "/v1")
public interface NotificationApi extends ApiClient.Api {


  /**
   * Request all notifications
   * 
   * @param authorization  (optional)
   * @param number Number of notifications (optional)
   * @param page Page number to search for (optional)
   * @return List&lt;NotificationSending&gt;
   */
  @RequestLine("GET /notification?number={number}&page={page}")
  @Headers({
    "Accept: application/json",
    "authorization: {authorization}"
  })
  List<NotificationSending> getNotifications(@Param("authorization") String authorization, @Param("number") Long number, @Param("page") Long page);

  @RequestLine("GET /notification?number={number}&page={page}")
  @Headers({
    "Accept: application/json",
    "authorization: {authorization}"
  })
  List<NotificationSending> getNotificationsWithAuth(@Param("authorization") String authorization, @Param("number") Long number, @Param("page") Long page,  @RequestHeader("Authorization") String authorization);


  /**
   * Request all notifications
   * Similar to <code>getNotifications</code> but it also returns the http response headers .
   * 
   * @param authorization  (optional)
   * @param number Number of notifications (optional)
   * @param page Page number to search for (optional)
   * @return A ApiResponse that wraps the response boyd and the http headers.
   */
  @RequestLine("GET /notification?number={number}&page={page}")
  @Headers({
    "Accept: application/json",
    "authorization: {authorization}"
  })
  ApiResponse<List<NotificationSending>> getNotificationsWithHttpInfo(@Param("authorization") String authorization, @Param("number") Long number, @Param("page") Long page);

  @RequestLine("GET /notification?number={number}&page={page}")
  @Headers({
    "Accept: application/json",
    "authorization: {authorization}"
  })
  ApiResponse<List<NotificationSending>> getNotificationsWithHttpInfoWithAuth(@Param("authorization") String authorization, @Param("number") Long number, @Param("page") Long page,  @RequestHeader("Authorization") String authorization);

  /**
   * Request all notifications
   * 
   * Note, this is equivalent to the other <code>getNotifications</code> method,
   * but with the query parameters collected into a single Map parameter. This
   * is convenient for services with optional query parameters, especially when
   * used with the {@link GetNotificationsQueryParams} class that allows for
   * building up this map in a fluent style.
   * @param authorization  (optional)
   * @param queryParams Map of query parameters as name-value pairs
   *   <p>The following elements may be specified in the query map:</p>
   *   <ul>
   *   <li>number - Number of notifications (optional)</li>
   *   <li>page - Page number to search for (optional)</li>
   *   </ul>
   * @return List&lt;NotificationSending&gt;
   */
  @RequestLine("GET /notification?number={number}&page={page}")
  @Headers({
  "Accept: application/json",
      "authorization: {authorization}"
  })
  List<NotificationSending> getNotifications(@Param("authorization") String authorization, @QueryMap(encoded=true) GetNotificationsQueryParams queryParams);

  @RequestLine("GET /notification?number={number}&page={page}")
  @Headers({
  "Accept: application/json",
      "authorization: {authorization}"
  })
  List<NotificationSending> getNotificationsWithAuth(@Param("authorization") String authorization, @QueryMap(encoded=true) GetNotificationsQueryParams queryParams, @RequestHeader("Authorization") String authorization);

  /**
  * Request all notifications
  * 
  * Note, this is equivalent to the other <code>getNotifications</code> that receives the query parameters as a map,
  * but this one also exposes the Http response headers
              * @param authorization  (optional)
      * @param queryParams Map of query parameters as name-value pairs
      *   <p>The following elements may be specified in the query map:</p>
      *   <ul>
          *   <li>number - Number of notifications (optional)</li>
          *   <li>page - Page number to search for (optional)</li>
      *   </ul>
          * @return List&lt;NotificationSending&gt;
      */
      @RequestLine("GET /notification?number={number}&page={page}")
      @Headers({
    "Accept: application/json",
          "authorization: {authorization}"
      })
   ApiResponse<List<NotificationSending>> getNotificationsWithHttpInfo(@Param("authorization") String authorization, @QueryMap(encoded=true) GetNotificationsQueryParams queryParams);

      @RequestLine("GET /notification?number={number}&page={page}")
      @Headers({
    "Accept: application/json",
          "authorization: {authorization}"
      })
   ApiResponse<List<NotificationSending>> getNotificationsWithHttpInfoWithAuth(@Param("authorization") String authorization, @QueryMap(encoded=true) GetNotificationsQueryParams queryParams, @RequestHeader("Authorization") String authorization);

   /**
   * A convenience class for generating query parameters for the
   * <code>getNotifications</code> method in a fluent style.
   */
  public static class GetNotificationsQueryParams extends HashMap<String, Object> {
    public GetNotificationsQueryParams number(final Long value) {
      put("number", EncodingUtils.encode(value));
      return this;
    }
    public GetNotificationsQueryParams page(final Long value) {
      put("page", EncodingUtils.encode(value));
      return this;
    }
  }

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
  List<NotificationSending> getNotificationsBaseURI(@Param("baseUri") URI baseUri,@Param("authorization") String authorization,@Param("number") Long number,@Param("page") Long page);

  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
    "authorization: {authorization}"
  })
  List<NotificationSending> getNotificationsBaseURIWithAuth(@Param("baseUri") URI baseUri,@Param("authorization") String authorization,@Param("number") Long number,@Param("page") Long page, @RequestHeader("Authorization") String authorization);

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
  ApiResponse<List<NotificationSending>> getNotificationsBaseURIWithHttpInfo(@Param("baseUri") URI baseUri,@Param("authorization") String authorization,@Param("number") Long number,@Param("page") Long page);

  @RequestLine("GET")
  @Headers({
    "Accept: application/json",
    "authorization: {authorization}"
  })
  ApiResponse<List<NotificationSending>> getNotificationsBaseURIWithHttpInfoWithAuth(@Param("baseUri") URI baseUri,@Param("authorization") String authorization,@Param("number") Long number,@Param("page") Long page, @RequestHeader("Authorization") String authorization);


}
