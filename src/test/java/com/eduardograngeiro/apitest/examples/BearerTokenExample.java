package com.eduardograngeiro.apitest.examples;

import com.eduardograngeiro.apitest.config.ApiTestConfig;
import com.eduardograngeiro.apitest.config.AuthConfig;
import com.eduardograngeiro.apitest.executor.ApiTestExecutor;
import io.restassured.response.Response;

public class BearerTokenExample {

    public static void main(String[] args) {
        System.out.println("=== Exemplo 4: Request com Bearer Token ===\n");

        // Configuração de autenticação com token
        AuthConfig authConfig = AuthConfig.bearerToken("seu-token-aqui");

        // Configuração do teste
        ApiTestConfig config = ApiTestConfig.builder()
                .baseUrl("https://httpbin.org")
                .endpoint("/bearer")
                .method("GET")
                .authConfig(authConfig)
                .captureEvidence(true)
                .monitorPerformance(true)
                .maskSensitiveData(true) // Mascara o token nos relatórios
                .build();

        // Executa o teste
        ApiTestExecutor executor = new ApiTestExecutor(config);
        Response response = executor.executeSingleRequest();

        // Exibe resultados
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Time: " + response.getTime() + "ms");
        System.out.println("Response Body:\n" + response.getBody().asPrettyString());

        System.out.println("\n🔒 Token foi mascarado nas evidências para segurança");
    }
}
