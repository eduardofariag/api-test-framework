package com.eduardograngeiro.apitest.auth;

import com.eduardograngeiro.apitest.config.AuthConfig;
import io.restassured.specification.RequestSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BearerTokenStrategy implements AuthStrategy {

    private static final Logger log = LoggerFactory.getLogger(BearerTokenStrategy.class);
    private final AuthConfig authConfig;

    public BearerTokenStrategy(AuthConfig authConfig) {
        this.authConfig = authConfig;
    }

    @Override
    public RequestSpecification apply(RequestSpecification requestSpec) {
        log.debug("Aplicando Bearer Token Auth");
        return requestSpec.header("Authorization", "Bearer " + authConfig.getToken());
    }
}
