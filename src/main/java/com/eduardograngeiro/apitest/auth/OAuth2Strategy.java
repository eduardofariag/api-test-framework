package com.eduardograngeiro.apitest.auth;

import com.eduardograngeiro.apitest.config.AuthConfig;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OAuth2Strategy implements AuthStrategy {

    private static final Logger log = LoggerFactory.getLogger(OAuth2Strategy.class);
    private final AuthConfig authConfig;
    private String cachedToken;

    public OAuth2Strategy(AuthConfig authConfig) {
        this.authConfig = authConfig;
    }

    @Override
    public RequestSpecification apply(RequestSpecification requestSpec) {
        if (cachedToken == null) {
            cachedToken = obtainToken();
        }
        log.debug("Aplicando OAuth2 Token");
        return requestSpec.header("Authorization", "Bearer " + cachedToken);
    }

    private String obtainToken() {
        log.info("Obtendo token OAuth2 de: {}", authConfig.getTokenUrl());

        String token = RestAssured.given()
                .contentType("application/x-www-form-urlencoded")
                .formParam("grant_type", "client_credentials")
                .formParam("client_id", authConfig.getClientId())
                .formParam("client_secret", authConfig.getClientSecret())
                .formParam("scope", authConfig.getScope())
                .when()
                .post(authConfig.getTokenUrl())
                .then()
                .statusCode(200)
                .extract()
                .path("access_token");

        log.info("Token OAuth2 obtido com sucesso");
        return token;
    }
}
