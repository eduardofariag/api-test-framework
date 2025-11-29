package com.eduardograngeiro.apitest.auth;

import io.restassured.specification.RequestSpecification;

public interface AuthStrategy {
    RequestSpecification apply(RequestSpecification requestSpec);
}
