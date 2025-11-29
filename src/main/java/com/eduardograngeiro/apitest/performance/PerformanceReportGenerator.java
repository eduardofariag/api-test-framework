package com.eduardograngeiro.apitest.performance;

import com.eduardograngeiro.apitest.model.PerformanceMetrics;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import freemarker.template.Configuration;
import freemarker.template.Template;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.StringWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class PerformanceReportGenerator {

    private static final Logger log = LoggerFactory.getLogger(PerformanceReportGenerator.class);
    private static final String REPORT_DIR = "target/performance-reports";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");

    private final ObjectMapper objectMapper;

    public PerformanceReportGenerator() {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
        this.objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    public String generateHtmlReport(Map<String, PerformanceMetrics> metricsMap, String testName) {
        try {
            createReportDirectory();

            Configuration cfg = new Configuration(Configuration.VERSION_2_3_32);
            cfg.setClassForTemplateLoading(this.getClass(), "/templates");
            cfg.setDefaultEncoding("UTF-8");

            Template template = cfg.getTemplate("performance-report.html");

            // Calcula totais
            int totalRequests = metricsMap.values().stream()
                    .mapToInt(PerformanceMetrics::getTotalRequests)
                    .sum();

            int totalSuccess = metricsMap.values().stream()
                    .mapToInt(PerformanceMetrics::getSuccessfulRequests)
                    .sum();

            int totalFailed = metricsMap.values().stream()
                    .mapToInt(PerformanceMetrics::getFailedRequests)
                    .sum();

            double overallAvg = metricsMap.values().stream()
                    .mapToDouble(PerformanceMetrics::getAvgResponseTime)
                    .average()
                    .orElse(0);

            long slaViolations = metricsMap.values().stream()
                    .filter(PerformanceMetrics::isSlaViolated)
                    .count();

            Map<String, Object> data = new HashMap<>();
            data.put("testName", testName);
            data.put("generatedAt", LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
            data.put("metrics", metricsMap.values());
            data.put("totalRequests", totalRequests);
            data.put("totalSuccess", totalSuccess);
            data.put("totalFailed", totalFailed);
            data.put("overallAvg", String.format("%.2f", overallAvg));
            data.put("slaViolations", slaViolations);
            data.put("chartData", generateChartData(metricsMap));

            StringWriter writer = new StringWriter();
            template.process(data, writer);

            String fileName = String.format("%s/performance_%s_%s.html",
                    REPORT_DIR,
                    testName.replaceAll("[^a-zA-Z0-9]", "_"),
                    LocalDateTime.now().format(FORMATTER));

            Files.writeString(Paths.get(fileName), writer.toString());

            log.info("Relatório HTML de performance gerado: {}", fileName);
            return fileName;

        } catch (Exception e) {
            log.error("Erro ao gerar relatório HTML de performance", e);
            throw new RuntimeException("Falha ao gerar relatório HTML de performance", e);
        }
    }

    public String generateJsonReport(Map<String, PerformanceMetrics> metricsMap, String testName) {
        try {
            createReportDirectory();

            Map<String, Object> report = new HashMap<>();
            report.put("testName", testName);
            report.put("generatedAt", LocalDateTime.now());
            report.put("metrics", metricsMap);

            // Adiciona sumário
            Map<String, Object> summary = new HashMap<>();
            summary.put("totalEndpoints", metricsMap.size());
            summary.put("totalRequests", metricsMap.values().stream()
                    .mapToInt(PerformanceMetrics::getTotalRequests).sum());
            summary.put("totalSuccess", metricsMap.values().stream()
                    .mapToInt(PerformanceMetrics::getSuccessfulRequests).sum());
            summary.put("totalFailed", metricsMap.values().stream()
                    .mapToInt(PerformanceMetrics::getFailedRequests).sum());
            summary.put("overallAvgResponseTime", metricsMap.values().stream()
                    .mapToDouble(PerformanceMetrics::getAvgResponseTime).average().orElse(0));
            summary.put("slaViolations", metricsMap.values().stream()
                    .filter(PerformanceMetrics::isSlaViolated).count());

            report.put("summary", summary);

            String fileName = String.format("%s/performance_%s_%s.json",
                    REPORT_DIR,
                    testName.replaceAll("[^a-zA-Z0-9]", "_"),
                    LocalDateTime.now().format(FORMATTER));

            objectMapper.writeValue(new File(fileName), report);

            log.info("Relatório JSON de performance gerado: {}", fileName);
            return fileName;

        } catch (Exception e) {
            log.error("Erro ao gerar relatório JSON de performance", e);
            throw new RuntimeException("Falha ao gerar relatório JSON de performance", e);
        }
    }

    public String generateCsvReport(Map<String, PerformanceMetrics> metricsMap, String testName) {
        try {
            createReportDirectory();

            StringBuilder csv = new StringBuilder();
            csv.append("Endpoint,Total Requests,Successful,Failed,Min (ms),Max (ms),Avg (ms),Median (ms),P95 (ms),P99 (ms),Throughput (req/s),Error Rate,SLA Violated\n");

            metricsMap.values().forEach(m -> {
                csv.append(String.format("%s,%d,%d,%d,%d,%d,%.2f,%.2f,%.2f,%.2f,%.2f,%.4f,%s\n",
                        m.getEndpoint(),
                        m.getTotalRequests(),
                        m.getSuccessfulRequests(),
                        m.getFailedRequests(),
                        m.getMinResponseTime(),
                        m.getMaxResponseTime(),
                        m.getAvgResponseTime(),
                        m.getMedianResponseTime(),
                        m.getPercentile95(),
                        m.getPercentile99(),
                        m.getThroughput(),
                        m.getErrorRate(),
                        m.isSlaViolated() ? "Yes" : "No"
                ));
            });

            String fileName = String.format("%s/performance_%s_%s.csv",
                    REPORT_DIR,
                    testName.replaceAll("[^a-zA-Z0-9]", "_"),
                    LocalDateTime.now().format(FORMATTER));

            Files.writeString(Paths.get(fileName), csv.toString());

            log.info("Relatório CSV de performance gerado: {}", fileName);
            return fileName;

        } catch (Exception e) {
            log.error("Erro ao gerar relatório CSV de performance", e);
            throw new RuntimeException("Falha ao gerar relatório CSV de performance", e);
        }
    }

    private String generateChartData(Map<String, PerformanceMetrics> metricsMap) {
        // Gera dados para gráficos em formato JSON
        Map<String, Object> chartData = new HashMap<>();

        List<String> endpoints = new ArrayList<>(metricsMap.keySet());
        List<Double> avgTimes = metricsMap.values().stream()
                .map(PerformanceMetrics::getAvgResponseTime)
                .collect(Collectors.toList());
        List<Double> p95Times = metricsMap.values().stream()
                .map(PerformanceMetrics::getPercentile95)
                .collect(Collectors.toList());

        chartData.put("endpoints", endpoints);
        chartData.put("avgTimes", avgTimes);
        chartData.put("p95Times", p95Times);

        try {
            return objectMapper.writeValueAsString(chartData);
        } catch (Exception e) {
            log.error("Erro ao gerar dados do gráfico", e);
            return "{}";
        }
    }

    private void createReportDirectory() {
        try {
            Path path = Paths.get(REPORT_DIR);
            if (!Files.exists(path)) {
                Files.createDirectories(path);
            }
        } catch (Exception e) {
            log.error("Erro ao criar diretório de relatórios", e);
        }
    }
}
