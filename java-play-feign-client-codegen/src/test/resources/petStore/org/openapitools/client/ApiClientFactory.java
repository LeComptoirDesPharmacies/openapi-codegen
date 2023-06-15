package org.openapitools.client;

import com.typesafe.config.Config;
import java.util.Map;
import org.openapitools.client.auth.ApiKeyAuth;
import org.openapitools.client.auth.HttpBearerAuth;
import org.openapitools.client.custom.VersionRequestInterceptor;
import play.mvc.Http;
import utils.RestContext;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiClientConfiguration;
import java.util.Objects;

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
  public <T extends ApiClient.Api> T buildClient(Class<T> clientClass, ApiClientConfiguration configuration) {
    ApiClient apiClient = new ApiClient();

    VersionRequestInterceptor versionInterceptor = new VersionRequestInterceptor();
    String userVersion = this.configuration.getString("application.version");
    versionInterceptor.setVersion(userVersion);
    apiClient.addAuthorization("version", versionInterceptor);

    if (Objects.nonNull(configuration.getApiKey())) {
        ApiKeyAuth apiKeyAuth = new ApiKeyAuth("header", "x-api-key");
        apiKeyAuth.setApiKey(configuration.getApiKey());
        apiClient.addAuthorization("apiKeyAuth", apiKeyAuth);
    }

    // Compute basepath
    RestContext restContext = (RestContext)clientClass.getAnnotation(RestContext.class);

    String baseUrl = configuration.getBaseUrl();
    if (Objects.isNull(baseUrl)) {
        baseUrl = this.configuration.getString("upstream."+restContext.serviceName());
    }

    String urlPrefix = restContext.prefix();

    apiClient.setBasePath(baseUrl+urlPrefix);

    return apiClient.buildClient(clientClass);
  }
}