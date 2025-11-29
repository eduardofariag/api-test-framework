package com.eduardograngeiro.apitest.examples;

import com.eduardograngeiro.apitest.config.ApiTestConfig;
import com.eduardograngeiro.apitest.config.AuthConfig;
import com.eduardograngeiro.apitest.executor.ApiTestExecutor;
import io.restassured.response.Response;

public class BasicAuthExample {

    public static void main(String[] args) {
        System.out.println("=== Exemplo 3: Request com Basic Auth ===\n");

        // Configuração de autenticação
        AuthConfig authConfig = AuthConfig.basicAuth("user", "passwd");

        // Configuração do teste
        ApiTestConfig config = ApiTestConfig.builder()
                .baseUrl("https://httpbin.org")
                .endpoint("/basic-auth/user/passwd")
                .method("GET")
                .authConfig(authConfig)
                .captureEvidence(true)
                .monitorPerformance(true)
                .build();

        // Executa o teste
        ApiTestExecutor executor = new ApiTestExecutor(config);
        Response response = executor.executeSingleRequest();

        // Exibe resultados
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Time: " + response.getTime() + "ms");
        System.out.println("Response Body:\n" + response.getBody().asPrettyString());

        if (response.getStatusCode() == 200) {
            System.out.println("\n✅ Autenticação bem-sucedida!");
        } else {
            System.out.println("\n❌ Falha na autenticação");
        }
    }
}
