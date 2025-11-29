package com.eduardograngeiro.apitest.executor;

import com.eduardograngeiro.apitest.auth.AuthStrategy;
import com.eduardograngeiro.apitest.auth.AuthStrategyFactory;
import com.eduardograngeiro.apitest.config.ApiTestConfig;
import com.eduardograngeiro.apitest.config.AuthConfig;
import com.eduardograngeiro.apitest.config.PerformanceConfig;
import com.eduardograngeiro.apitest.evidence.EvidenceCollector;
import com.eduardograngeiro.apitest.evidence.EvidenceFilter;
import com.eduardograngeiro.apitest.evidence.EvidenceReportGenerator;
import com.eduardograngeiro.apitest.model.PerformanceMetrics;
import com.eduardograngeiro.apitest.model.TestResult;
import com.eduardograngeiro.apitest.performance.PerformanceFilter;
import com.eduardograngeiro.apitest.performance.PerformanceMonitor;
import com.eduardograngeiro.apitest.performance.PerformanceReportGenerator;
import com.eduardograngeiro.apitest.report.HtmlReportGenerator;
import io.restassured.RestAssured;
import io.restassured.filter.Filter;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class ApiTestExecutor {

    private static final Logger log = LoggerFactory.getLogger(ApiTestExecutor.class);

    private final ApiTestConfig config;
    private final EvidenceCollector evidenceCollector;
    private final PerformanceMonitor performanceMonitor;
    private final EvidenceReportGenerator evidenceReportGenerator;
    private final PerformanceReportGenerator performanceReportGenerator;
    private final HtmlReportGenerator htmlReportGenerator;

    private static final List<Filter> BASE_FILTERS = Arrays.asList(
            new io.restassured.filter.log.RequestLoggingFilter(),
            new io.restassured.filter.log.ResponseLoggingFilter()
    );

    public ApiTestExecutor(ApiTestConfig config) {
        this.config = config;
        this.evidenceCollector = new EvidenceCollector(config.getEndpoint());
        this.performanceMonitor = new PerformanceMonitor(
                config.getEndpoint(), 
                config.getPerformanceConfig() != null ? config.getPerformanceConfig() : new PerformanceConfig()
        );
        this.evidenceReportGenerator = new EvidenceReportGenerator();
        this.performanceReportGenerator = new PerformanceReportGenerator();
        this.htmlReportGenerator = new HtmlReportGenerator();

        // Configura RestAssured globalmente
        configureRestAssured();
    }

    private void configureRestAssured() {
        RestAssured.baseURI = config.getBaseUrl();
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();

        // Configura HTTPS relaxado se necessário
        if (config.isRelaxedHttpsValidation()) {
            RestAssured.useRelaxedHTTPSValidation();
        }

        // Configura timeout e redirects via HttpClient
        RestAssured.config = io.restassured.config.RestAssuredConfig.config()
                .httpClient(io.restassured.config.HttpClientConfig.httpClientConfig()
                        .setParam("http.connection.timeout", config.getTimeout())
                        .setParam("http.socket.timeout", config.getTimeout())
                        .setParam("http.protocol.handle-redirects", config.isFollowRedirects())
                );
    }

    public Response executeSingleRequest() {
        log.info("Executando requisição única: {} {}", config.getMethod(), config.getEndpoint());

        try {
            // Monta a lista de filtros
            List<Filter> filters = new ArrayList<>(BASE_FILTERS);

            if (config.isCaptureEvidence()) {
                filters.add(new EvidenceFilter(evidenceCollector, config.isMaskSensitiveData()));
            }

            if (config.isMonitorPerformance()) {
                filters.add(new PerformanceFilter(performanceMonitor));
            }

            // Cria a especificação da requisição
            RequestSpecification requestSpec = RestAssured.given()
                    .filters(filters)
                    .contentType(config.getContentType());

            // Aplica autenticação
            if (config.getAuthConfig() != null && config.getAuthConfig().getAuthType() != AuthConfig.AuthType.NONE) {
                AuthStrategy authStrategy = AuthStrategyFactory.create(config.getAuthConfig());
                requestSpec = authStrategy.apply(requestSpec);
            }

            // Adiciona headers
            config.getHeaders().forEach(requestSpec::header);

            // Adiciona query params
            config.getQueryParams().forEach(requestSpec::queryParam);

            // Adiciona path params
            if (!config.getPathParams().isEmpty()) {
                requestSpec.pathParams(config.getPathParams());
            }

            // Adiciona body
            if (config.getRequestBody() != null && !config.getRequestBody().isEmpty()) {
                requestSpec.body(config.getRequestBody());
            }

            // Executa a requisição
            Response response;
            switch (config.getMethod().toUpperCase()) {
                case "GET":
                    response = requestSpec.get(config.getEndpoint());
                    break;
                case "POST":
                    response = requestSpec.post(config.getEndpoint());
                    break;
                case "PUT":
                    response = requestSpec.put(config.getEndpoint());
                    break;
                case "DELETE":
                    response = requestSpec.delete(config.getEndpoint());
                    break;
                case "PATCH":
                    response = requestSpec.patch(config.getEndpoint());
                    break;
                case "HEAD":
                    response = requestSpec.head(config.getEndpoint());
                    break;
                case "OPTIONS":
                    response = requestSpec.options(config.getEndpoint());
                    break;
                default:
                    throw new IllegalArgumentException("Método HTTP não suportado: " + config.getMethod());
            }

            log.info("Requisição executada com sucesso - Status: {} - Tempo: {}ms", 
                    response.getStatusCode(), response.getTime());

            return response;

        } catch (Exception e) {
            log.error("Erro durante execução da requisição", e);
            throw new RuntimeException("Falha na execução da requisição", e);
        } finally {
            if (config.isMonitorPerformance()) {
                performanceMonitor.finishMonitoring();
            }
        }
    }

    public Response executeWithLoadTest(int numberOfRequests, int concurrentUsers) {
        log.info("Executando teste de carga - {} requisições, {} usuários simultâneos", 
                numberOfRequests, concurrentUsers);

        if (config.getPerformanceConfig() == null) {
            PerformanceConfig perfConfig = new PerformanceConfig();
            perfConfig.setNumberOfRequests(numberOfRequests);
            perfConfig.setConcurrentUsers(concurrentUsers);
            config.setPerformanceConfig(perfConfig);
        }

        // Para simplicidade, executa sequencialmente com delay
        // Para concorrência real, seria necessário usar ExecutorService
        for (int i = 0; i < numberOfRequests; i++) {
            log.debug("Executando requisição {} de {}", i + 1, numberOfRequests);

            executeSingleRequest();

            if (config.getPerformanceConfig().getDelayBetweenRequests() > 0) {
                try {
                    Thread.sleep(config.getPerformanceConfig().getDelayBetweenRequests());
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new RuntimeException("Teste interrompido", e);
                }
            }
        }

        return null; // Retorna null para load test, pois não há uma única response
    }

    public TestResult executeAndGenerateReport() {
        log.info("Iniciando execução completa com geração de relatórios");

        long executionStart = System.currentTimeMillis();

        try {
            Response response = executeSingleRequest();

            // Gera evidências
            String evidenceHtml = null;
            String evidenceJson = null;
            if (config.isCaptureEvidence()) {
                evidenceHtml = evidenceReportGenerator.generateHtmlReport(
                        evidenceCollector.getEvidences(), 
                        config.getEndpoint()
                );
                evidenceJson = evidenceReportGenerator.generateJsonReport(
                        evidenceCollector.getEvidences(), 
                        config.getEndpoint()
                );
            }

            // Gera métricas de performance
            Map<String, PerformanceMetrics> performanceMetrics = null;
            String performanceHtml = null;
            String performanceJson = null;
            String performanceCsv = null;

            if (config.isMonitorPerformance()) {
                performanceMetrics = performanceMonitor.generateAllMetrics();

                performanceHtml = performanceReportGenerator.generateHtmlReport(
                        performanceMetrics, 
                        config.getEndpoint()
                );
                performanceJson = performanceReportGenerator.generateJsonReport(
                        performanceMetrics, 
                        config.getEndpoint()
                );
                performanceCsv = performanceReportGenerator.generateCsvReport(
                        performanceMetrics, 
                        config.getEndpoint()
                );
            }

            // Gera relatório consolidado HTML
            String consolidatedReport = htmlReportGenerator.generateConsolidatedReport(
                    config.getEndpoint(),
                    evidenceCollector.getEvidences(),
                    performanceMetrics,
                    evidenceHtml,
                    performanceHtml
            );

            boolean passed = response.getStatusCode() >= 200 && response.getStatusCode() < 300;

            TestResult testResult = new TestResult();
            testResult.setTestId(config.getEndpoint());
            testResult.setTestName(config.getEndpoint());
            testResult.setExecutionTime(LocalDateTime.now());
            testResult.setEvidences(evidenceCollector.getEvidences());
            testResult.setPerformanceMetrics(performanceMetrics != null && !performanceMetrics.isEmpty() 
                    ? performanceMetrics.values().iterator().next() 
                    : null);
            testResult.setPassed(passed);
            testResult.setSummary(String.format("Status: %d - Tempo: %dms - Evidências: %d", 
                    response.getStatusCode(), 
                    response.getTime(), 
                    evidenceCollector.getEvidenceCount()));
            testResult.setTotalDuration(System.currentTimeMillis() - executionStart);

            log.info("Execução concluída - Passou: {} - Duração total: {}ms", 
                    passed, testResult.getTotalDuration());

            return testResult;

        } catch (Exception e) {
            log.error("Erro na execução completa", e);

            TestResult failedResult = new TestResult();
            failedResult.setTestId(config.getEndpoint());
            failedResult.setTestName(config.getEndpoint());
            failedResult.setExecutionTime(LocalDateTime.now());
            failedResult.setEvidences(evidenceCollector.getEvidences());
            failedResult.setPassed(false);
            failedResult.setSummary("ERRO: " + e.getMessage());
            failedResult.setTotalDuration(System.currentTimeMillis() - executionStart);

            throw new RuntimeException("Falha na execução do teste", e);
        }
    }

    // Método de conveniência para execução rápida
    public static Response quickExecute(String baseUrl, String endpoint, String method, 
                                       Map<String, String> headers, String body) {
        ApiTestConfig config = ApiTestConfig.builder()
                .baseUrl(baseUrl)
                .endpoint(endpoint)
                .method(method)
                .headers(headers)
                .requestBody(body)
                .captureEvidence(false)
                .monitorPerformance(false)
                .build();

        ApiTestExecutor executor = new ApiTestExecutor(config);
        return executor.executeSingleRequest();
    }

    // Getters
    public ApiTestConfig getConfig() {
        return config;
    }

    public EvidenceCollector getEvidenceCollector() {
        return evidenceCollector;
    }

    public PerformanceMonitor getPerformanceMonitor() {
        return performanceMonitor;
    }

    public EvidenceReportGenerator getEvidenceReportGenerator() {
        return evidenceReportGenerator;
    }

    public PerformanceReportGenerator getPerformanceReportGenerator() {
        return performanceReportGenerator;
    }

    public HtmlReportGenerator getHtmlReportGenerator() {
        return htmlReportGenerator;
    }
}
