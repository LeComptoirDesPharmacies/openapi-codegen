package org.openapitools.client;

import java.util.Map;
import org.openapitools.client.auth.HttpBearerAuth;
import org.openapitools.client.custom.VersionRequestInterceptor;
import play.Play;
import play.mvc.Http;
import utils.RestContext;
import play.Configuration;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.openapitools.client.ApiClient;

@Singleton
public class ApiClientFactory {

  private Configuration configuration;

  @Inject
  public ApiClientFactory(Configuration configuration)
  {
    this.configuration = configuration;
  }

  /**
   * Create a feign client with LcdpBearerAuth authorization.
   */
  private ApiClient buildBaseClient() {
    HttpBearerAuth authInterceptor = new HttpBearerAuth(null);
    String userToken = Http.Context.current().session().getOrDefault("authorization", "");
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
  public <T extends ApiClient.Api> T buildClient(Class<T> clientClass) {
    ApiClient apiClient = this.buildBaseClient();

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
  public <T extends ApiClient.Api> T buildClientWithUri(Class<T> clientClass) {
    ApiClient apiClient = this.buildBaseClient();

    // Compute basepath
    apiClient.setBasePath("");

    return apiClient.buildClient(clientClass);
  }
}