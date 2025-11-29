package com.eduardograngeiro.apitest.examples;

import com.eduardograngeiro.apitest.config.ApiTestConfig;
import com.eduardograngeiro.apitest.config.PerformanceConfig;
import com.eduardograngeiro.apitest.executor.ApiTestExecutor;
import com.eduardograngeiro.apitest.model.TestResult;

public class CompleteReportExample {

    public static void main(String[] args) {
        System.out.println("=== Exemplo 6: Teste Completo com Geração de Relatórios ===\n");

        // Configuração de performance
        PerformanceConfig perfConfig = new PerformanceConfig();
        perfConfig.setMaxResponseTime(2000);
        perfConfig.setWarningResponseTime(1000);
        perfConfig.setCalculatePercentiles(true);
        perfConfig.setCalculateThroughput(true);
        perfConfig.setAlertOnSlaViolation(true);

        // Configuração do teste
        ApiTestConfig config = ApiTestConfig.builder()
                .baseUrl("https://jsonplaceholder.typicode.com")
                .endpoint("/posts")
                .method("GET")
                .captureEvidence(true)
                .monitorPerformance(true)
                .performanceConfig(perfConfig)
                .prettifyJson(true)
                .build();

        // Executa o teste e gera relatórios
        ApiTestExecutor executor = new ApiTestExecutor(config);
        TestResult result = executor.executeAndGenerateReport();

        // Exibe resumo
        System.out.println("\n📊 RESUMO DO TESTE");
        System.out.println("==================");
        System.out.println("Test ID: " + result.getTestId());
        System.out.println("Passou: " + (result.isPassed() ? "✅ SIM" : "❌ NÃO"));
        System.out.println("Duração Total: " + result.getTotalDuration() + "ms");
        System.out.println("Evidências Coletadas: " + result.getEvidences().size());
        System.out.println("\nResumo: " + result.getSummary());

        if (result.getPerformanceMetrics() != null) {
            System.out.println("\n⚡ MÉTRICAS DE PERFORMANCE");
            System.out.println("==========================");
            System.out.println("Total de Requisições: " + result.getPerformanceMetrics().getTotalRequests());
            System.out.println("Bem-sucedidas: " + result.getPerformanceMetrics().getSuccessfulRequests());
            System.out.println("Falhas: " + result.getPerformanceMetrics().getFailedRequests());
            System.out.println(String.format("Tempo Médio: %.2fms", result.getPerformanceMetrics().getAvgResponseTime()));
            System.out.println(String.format("Tempo Mínimo: %dms", result.getPerformanceMetrics().getMinResponseTime()));
            System.out.println(String.format("Tempo Máximo: %dms", result.getPerformanceMetrics().getMaxResponseTime()));
            System.out.println(String.format("Percentil 95: %.2fms", result.getPerformanceMetrics().getPercentile95()));
            System.out.println(String.format("Percentil 99: %.2fms", result.getPerformanceMetrics().getPercentile99()));
            System.out.println(String.format("Throughput: %.2f req/s", result.getPerformanceMetrics().getThroughput()));
            System.out.println("SLA Violado: " + (result.getPerformanceMetrics().isSlaViolated() ? "❌ SIM" : "✅ NÃO"));
        }

        System.out.println("\n📁 Relatórios gerados em:");
        System.out.println("   - target/evidence-reports/");
        System.out.println("   - target/performance-reports/");
        System.out.println("   - target/consolidated-reports/");
    }
}
