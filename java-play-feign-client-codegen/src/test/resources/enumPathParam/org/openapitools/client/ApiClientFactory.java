package org.openapitools.client;

import com.typesafe.config.Config;
import java.util.Map;
import org.openapitools.client.auth.HttpBearerAuth;
import org.openapitools.client.custom.VersionRequestInterceptor;
import play.mvc.Http;
import utils.RestContext;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.openapitools.client.ApiClient;

@Singleton
public class ApiClientFactory {

  private Config configuration;

  @Inject
  public ApiClientFactory(Config configuration)
  {
    this.configuration = configuration;
  }

  /**
   * Create a feign client with LcdpBearerAuth authorization.
   */
  private ApiClient buildBaseClient(String userToken) {
    HttpBearerAuth authInterceptor = new HttpBearerAuth(null);
    authInterceptor.setBearerToken(userToken);
    VersionRequestInterceptor versionInterceptor = new VersionRequestInterceptor();
    String userVersion = this.configuration.getString("application.version");
    versionInterceptor.setVersion(userVersion);
    ApiClient apiClient = new ApiClient();
    apiClient.addAuthorization("bearerAuth", authInterceptor);
    apiClient.addAuthorization("version", versionInterceptor);

    return apiClient;
  }

  /**
   * Create a feign client with LcdpBearerAuth authorization.
   */
  public <T extends ApiClient.Api> T buildClient(String userToken, Class<T> clientClass) {
    ApiClient apiClient = this.buildBaseClient(userToken);

    RestContext restContext = (RestContext)clientClass.getAnnotation(RestContext.class);

    // Compute basepath
    String baseUrl = this.configuration.getString("upstream."+restContext.serviceName());

    String urlPrefix = restContext.prefix();

    apiClient.setBasePath(baseUrl+urlPrefix);

    return apiClient.buildClient(clientClass);
  }

    /**
   * Create a feign client with LcdpBearerAuth authorization.
   */
  public <T extends ApiClient.Api> T buildClientWithUri(String userToken, Class<T> clientClass) {
    ApiClient apiClient = this.buildBaseClient(userToken);

    // Compute basepath
    apiClient.setBasePath("");

    return apiClient.buildClient(clientClass);
  }
}