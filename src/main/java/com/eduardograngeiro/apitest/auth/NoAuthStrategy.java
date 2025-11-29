package com.eduardograngeiro.apitest.auth;

import io.restassured.specification.RequestSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NoAuthStrategy implements AuthStrategy {

    private static final Logger log = LoggerFactory.getLogger(NoAuthStrategy.class);

    @Override
    public RequestSpecification apply(RequestSpecification requestSpec) {
        log.debug("Nenhuma autenticação aplicada (NoAuthStrategy)");
        return requestSpec;
    }
}
