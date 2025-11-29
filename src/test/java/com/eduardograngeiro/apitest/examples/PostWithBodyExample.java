package com.eduardograngeiro.apitest.examples;

import com.eduardograngeiro.apitest.config.ApiTestConfig;
import com.eduardograngeiro.apitest.executor.ApiTestExecutor;
import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

public class PostWithBodyExample {

    public static void main(String[] args) {
        System.out.println("=== Exemplo 2: POST Request com Body JSON ===\n");

        // Cria o body JSON
        String jsonBody = """
                {
                    "title": "Teste de API",
                    "body": "Este é um teste do framework",
                    "userId": 1
                }
                """;

        // Headers customizados
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        headers.put("Accept", "application/json");

        // Configuração do teste
        ApiTestConfig config = ApiTestConfig.builder()
                .baseUrl("https://jsonplaceholder.typicode.com")
                .endpoint("/posts")
                .method("POST")
                .headers(headers)
                .requestBody(jsonBody)
                .captureEvidence(true)
                .monitorPerformance(true)
                .build();

        // Executa o teste
        ApiTestExecutor executor = new ApiTestExecutor(config);
        Response response = executor.executeSingleRequest();

        // Valida resposta
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Time: " + response.getTime() + "ms");
        System.out.println("Response Body:\n" + response.getBody().asPrettyString());

        // Validações
        if (response.getStatusCode() == 201) {
            System.out.println("\n✅ POST criado com sucesso!");
        } else {
            System.out.println("\n❌ Falha ao criar POST");
        }
    }
}
