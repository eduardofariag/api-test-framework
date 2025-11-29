package com.eduardograngeiro.apitest.auth;

import com.eduardograngeiro.apitest.config.AuthConfig;
import io.restassured.specification.RequestSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BasicAuthStrategy implements AuthStrategy {

    private static final Logger log = LoggerFactory.getLogger(BasicAuthStrategy.class);
    private final AuthConfig authConfig;

    public BasicAuthStrategy(AuthConfig authConfig) {
        this.authConfig = authConfig;
    }

    @Override
    public RequestSpecification apply(RequestSpecification requestSpec) {
        log.debug("Aplicando Basic Auth");
        return requestSpec.auth().basic(
                authConfig.getUsername(),
                authConfig.getPassword()
        );
    }
}
