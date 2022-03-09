package org.openapitools.client.custom;

import feign.RequestInterceptor;
import feign.RequestTemplate;

/**
 * An interceptor that adds the request header needed to use HTTP bearer authentication.
 */
public class VersionRequestInterceptor implements RequestInterceptor {
  private String version;

  public VersionRequestInterceptor() {
  }

    /**
   * Gets the version
   */
  public String getVersion() {
    return version;
  }

  /**
   * Sets the version
   */
  public void setVersion(String version) {
    this.version = version;
  }

  @Override
  public void apply(RequestTemplate template) {
    if(version == null) {
      return;
    }

    template.header("x-version", version);
  }
}