package com.eduardograngeiro.apitest.auth;

import com.eduardograngeiro.apitest.config.AuthConfig;
import io.restassured.specification.RequestSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ApiKeyStrategy implements AuthStrategy {

    private static final Logger log = LoggerFactory.getLogger(ApiKeyStrategy.class);
    private final AuthConfig authConfig;

    public ApiKeyStrategy(AuthConfig authConfig) {
        this.authConfig = authConfig;
    }

    @Override
    public RequestSpecification apply(RequestSpecification requestSpec) {
        if (authConfig.getApiKeyLocation() == AuthConfig.ApiKeyLocation.HEADER) {
            log.debug("Aplicando API Key no Header: {}", authConfig.getApiKeyName());
            return requestSpec.header(authConfig.getApiKeyName(), authConfig.getApiKeyValue());
        } else {
            log.debug("Aplicando API Key como Query Param: {}", authConfig.getApiKeyName());
            return requestSpec.queryParam(authConfig.getApiKeyName(), authConfig.getApiKeyValue());
        }
    }
}
