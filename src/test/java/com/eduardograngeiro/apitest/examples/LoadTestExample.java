package com.eduardograngeiro.apitest.examples;

import com.eduardograngeiro.apitest.config.ApiTestConfig;
import com.eduardograngeiro.apitest.config.PerformanceConfig;
import com.eduardograngeiro.apitest.executor.ApiTestExecutor;
import com.eduardograngeiro.apitest.model.PerformanceMetrics;

import java.util.Map;

public class LoadTestExample {

    public static void main(String[] args) {
        System.out.println("=== Exemplo 7: Teste de Carga ===\n");

        // Configuração de performance para teste de carga
        PerformanceConfig perfConfig = new PerformanceConfig();
        perfConfig.setNumberOfRequests(1000);
        perfConfig.setConcurrentUsers(5);
        perfConfig.setDelayBetweenRequests(100); // 100ms entre requisições
        perfConfig.setMaxResponseTime(3000);
        perfConfig.setWarningResponseTime(1500);
        perfConfig.setCalculatePercentiles(true);
        perfConfig.setAlertOnSlaViolation(true);

        // Configuração do teste
        ApiTestConfig config = ApiTestConfig.builder()
                .baseUrl("https://jsonplaceholder.typicode.com")
                .endpoint("/posts")
                .method("GET")
                .captureEvidence(false) // Desabilita evidências para performance
                .monitorPerformance(true)
                .performanceConfig(perfConfig)
                .build();

        // Executa teste de carga
        ApiTestExecutor executor = new ApiTestExecutor(config);

        System.out.println("🚀 Iniciando teste de carga...");
        System.out.println("   - Requisições: " + perfConfig.getNumberOfRequests());
        System.out.println("   - Usuários Simultâneos: " + perfConfig.getConcurrentUsers());
        System.out.println("   - Delay entre requisições: " + perfConfig.getDelayBetweenRequests() + "ms\n");

        executor.executeWithLoadTest(
                perfConfig.getNumberOfRequests(),
                perfConfig.getConcurrentUsers()
        );

        // Gera métricas
        Map<String, PerformanceMetrics> metrics = executor.getPerformanceMonitor().generateAllMetrics();

        // Exibe resultados
        System.out.println("\n📊 RESULTADOS DO TESTE DE CARGA");
        System.out.println("================================");

        metrics.values().forEach(m -> {
            System.out.println("\nEndpoint: " + m.getEndpoint());
            System.out.println("Total de Requisições: " + m.getTotalRequests());
            System.out.println("Bem-sucedidas: " + m.getSuccessfulRequests());
            System.out.println("Falhas: " + m.getFailedRequests());
            System.out.println(String.format("Taxa de Erro: %.2f%%", m.getErrorRate() * 100));
            System.out.println(String.format("Tempo Médio: %.2fms", m.getAvgResponseTime()));
            System.out.println(String.format("Tempo Mínimo: %dms", m.getMinResponseTime()));
            System.out.println(String.format("Tempo Máximo: %dms", m.getMaxResponseTime()));
            System.out.println(String.format("Mediana: %.2fms", m.getMedianResponseTime()));
            System.out.println(String.format("Percentil 95: %.2fms", m.getPercentile95()));
            System.out.println(String.format("Percentil 99: %.2fms", m.getPercentile99()));
            System.out.println(String.format("Throughput: %.2f req/s", m.getThroughput()));
            System.out.println("SLA Violado: " + (m.isSlaViolated() ? "❌ SIM (" + m.getSlaViolationCount() + " violações)" : "✅ NÃO"));
        });

        // Gera relatórios
        executor.getPerformanceReportGenerator().generateHtmlReport(metrics, "LoadTest");
        executor.getPerformanceReportGenerator().generateCsvReport(metrics, "LoadTest");

        System.out.println("\n✅ Teste de carga concluído!");
        System.out.println("📁 Relatórios salvos em: target/performance-reports/");
    }
}
