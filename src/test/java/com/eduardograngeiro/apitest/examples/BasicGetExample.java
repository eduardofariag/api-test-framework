package com.eduardograngeiro.apitest.examples;

import com.eduardograngeiro.apitest.config.ApiTestConfig;
import com.eduardograngeiro.apitest.executor.ApiTestExecutor;
import com.eduardograngeiro.apitest.model.TestResult;

public class BasicGetExample {

    public static void main(String[] args) {
        System.out.println("=== Exemplo 1: GET Request Simples ===\n");

        // Configuração do teste
        ApiTestConfig config = ApiTestConfig.builder()
                .baseUrl("https://jsonplaceholder.typicode.com")
                .endpoint("/posts/1")
                .method("GET")
                .captureEvidence(true)
                .monitorPerformance(true)
                .build();

        // Executa o teste E GERA RELATÓRIOS
        ApiTestExecutor executor = new ApiTestExecutor(config);
        TestResult result = executor.executeAndGenerateReport();

        // Exibe resultados
        System.out.println("\n✅ Teste concluído!");
        System.out.println("📊 Status: " + (result.isPassed() ? "PASSOU" : "FALHOU"));
        System.out.println("📊 Evidências capturadas: " + result.getEvidences().size());
        System.out.println("📊 Duração: " + result.getTotalDuration() + "ms");
        System.out.println("\n📁 Relatórios gerados em:");
        System.out.println("   - target/evidence-reports/");
        System.out.println("   - target/performance-reports/");
        System.out.println("   - target/consolidated-reports/");
    }
}
