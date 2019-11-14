package org.openapitools.client;

import java.util.Map;
import controllers.auth.HttpBearerAuth;
import controllers.custom.VersionRequestInterceptor;
import play.Play;
import play.mvc.Http;
import utils.RestContext;
import org.openapitools.client.ApiClient;

public class ApiClientFactory {

  /**
   * Create a feign client with LcdpBearerAuth authorization.
   */
  private static ApiClient buildBaseClient() {
    HttpBearerAuth authInterceptor = new HttpBearerAuth(null);
    String userToken = Http.Context.current().session().getOrDefault("authorization", "");
    authInterceptor.setBearerToken(userToken);
    VersionRequestInterceptor versionInterceptor = new VersionRequestInterceptor();
    String userVersion = Play.application().configuration().getString("application.version");
    versionInterceptor.setVersion(userVersion);
    ApiClient apiClient = new ApiClient();
    apiClient.addAuthorization("bearerAuth", authInterceptor);
    apiClient.addAuthorization("version", versionInterceptor);

    return apiClient;
  }

  /**
   * Create a feign client with LcdpBearerAuth authorization.
   */
  public static <T extends ApiClient.Api> T buildClient(Class<T> clientClass) {
    ApiClient apiClient = ApiClientFactory.buildBaseClient();

    RestContext restContext = (RestContext)clientClass.getAnnotation(RestContext.class);

    // Compute basepath
    String baseUrl = Play.application().configuration().getString("upstream."+restContext.serviceName());

    String urlPrefix = restContext.prefix();

    apiClient.setBasePath(baseUrl+urlPrefix);

    return apiClient.buildClient(clientClass);
  }

    /**
   * Create a feign client with LcdpBearerAuth authorization.
   */
  public static <T extends ApiClient.Api> T buildClientWithUri(Class<T> clientClass) {
    ApiClient apiClient = ApiClientFactory.buildBaseClient();

    // Compute basepath
    apiClient.setBasePath("");

    return apiClient.buildClient(clientClass);
  }
}