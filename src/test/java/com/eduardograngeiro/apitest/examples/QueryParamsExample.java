package com.eduardograngeiro.apitest.examples;

import com.eduardograngeiro.apitest.config.ApiTestConfig;
import com.eduardograngeiro.apitest.executor.ApiTestExecutor;
import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

public class QueryParamsExample {

    public static void main(String[] args) {
        System.out.println("=== Exemplo 5: Request com Query Parameters ===\n");

        // Define query parameters
        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("userId", "1");
        queryParams.put("_limit", "5");

        // Configuração do teste
        ApiTestConfig config = ApiTestConfig.builder()
                .baseUrl("https://jsonplaceholder.typicode.com")
                .endpoint("/posts")
                .method("GET")
                .queryParams(queryParams)
                .captureEvidence(true)
                .monitorPerformance(true)
                .build();

        // Executa o teste
        ApiTestExecutor executor = new ApiTestExecutor(config);
        Response response = executor.executeSingleRequest();

        // Exibe resultados
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Time: " + response.getTime() + "ms");
        System.out.println("Total de posts retornados: " + response.jsonPath().getList("$").size());
        System.out.println("\nPrimeiro post:");
        System.out.println(response.jsonPath().getList("$").get(0));

        System.out.println("\n✅ Query executada com sucesso!");
    }
}
