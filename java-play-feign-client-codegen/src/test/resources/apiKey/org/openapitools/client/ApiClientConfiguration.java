package org.openapitools.client;

import com.typesafe.config.Config;
import org.openapitools.client.custom.VersionRequestInterceptor;
import utils.RestContext;
import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class ApiClientConfiguration {

    private String apiKey;

    private String baseUrl;

    @Inject
    public ApiClientConfiguration()
    {
        // NOTHING TO DO
    }

    public ApiClientConfiguration withApiKey(String apiKey) {
        this.apiKey = apiKey;
        return this;
    }

    public ApiClientConfiguration withBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
        return this;
    }

    public String getApiKey() {
        return apiKey;
    }

    public String getBaseUrl() {
        return baseUrl;
    }
}