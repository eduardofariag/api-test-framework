package com.eduardograngeiro.apitest.performance;

import com.eduardograngeiro.apitest.config.PerformanceConfig;
import com.eduardograngeiro.apitest.model.PerformanceMetrics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class PerformanceMonitor {

    private static final Logger log = LoggerFactory.getLogger(PerformanceMonitor.class);

    private final String testId;
    private final PerformanceConfig config;
    private final Map<String, List<RequestMetric>> metricsPerEndpoint;
    private final LocalDateTime startTime;
    private LocalDateTime endTime;

    public PerformanceMonitor(String testId, PerformanceConfig config) {
        this.testId = testId;
        this.config = config;
        this.metricsPerEndpoint = new ConcurrentHashMap<>();
        this.startTime = LocalDateTime.now();
    }

    public void recordRequest(String endpoint, long duration, boolean success, 
                             int statusCode, long contentLength, LocalDateTime timestamp) {

        RequestMetric metric = new RequestMetric();
        metric.setEndpoint(endpoint);
        metric.setDuration(duration);
        metric.setSuccess(success);
        metric.setStatusCode(statusCode);
        metric.setContentLength(contentLength);
        metric.setTimestamp(timestamp);

        metricsPerEndpoint.computeIfAbsent(endpoint, k -> new CopyOnWriteArrayList<>())
                         .add(metric);

        // Verifica violação de SLA
        if (config.isAlertOnSlaViolation() && duration > config.getMaxResponseTime()) {
            log.warn("⚠️ VIOLAÇÃO DE SLA - Endpoint: {} - Tempo: {}ms - Limite: {}ms",
                    endpoint, duration, config.getMaxResponseTime());
        }

        // Verifica warning
        if (duration > config.getWarningResponseTime() && duration <= config.getMaxResponseTime()) {
            log.warn("⚠️ WARNING - Endpoint: {} - Tempo: {}ms - Warning: {}ms",
                    endpoint, duration, config.getWarningResponseTime());
        }
    }

    public void finishMonitoring() {
        this.endTime = LocalDateTime.now();
        log.info("Monitoramento de performance finalizado para teste: {}", testId);
    }

    public PerformanceMetrics generateMetrics(String endpoint) {
        List<RequestMetric> metrics = metricsPerEndpoint.get(endpoint);

        if (metrics == null || metrics.isEmpty()) {
            log.warn("Nenhuma métrica encontrada para o endpoint: {}", endpoint);
            return null;
        }

        return PerformanceAnalyzer.analyze(testId, endpoint, metrics, config, startTime, endTime);
    }

    public Map<String, PerformanceMetrics> generateAllMetrics() {
        Map<String, PerformanceMetrics> allMetrics = new HashMap<>();

        metricsPerEndpoint.forEach((endpoint, metrics) -> {
            PerformanceMetrics pm = generateMetrics(endpoint);
            if (pm != null) {
                allMetrics.put(endpoint, pm);
            }
        });

        return allMetrics;
    }

    public int getTotalRequests() {
        return metricsPerEndpoint.values().stream()
                .mapToInt(List::size)
                .sum();
    }

    public int getSuccessfulRequests() {
        return metricsPerEndpoint.values().stream()
                .flatMap(List::stream)
                .mapToInt(m -> m.isSuccess() ? 1 : 0)
                .sum();
    }

    public int getFailedRequests() {
        return getTotalRequests() - getSuccessfulRequests();
    }

    // Getters
    public String getTestId() { return testId; }
    public PerformanceConfig getConfig() { return config; }
    public Map<String, List<RequestMetric>> getMetricsPerEndpoint() { return metricsPerEndpoint; }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }

    // Classe interna RequestMetric
    public static class RequestMetric {
        private String endpoint;
        private long duration;
        private boolean success;
        private int statusCode;
        private long contentLength;
        private LocalDateTime timestamp;

        public RequestMetric() {}

        // Getters e Setters
        public String getEndpoint() { return endpoint; }
        public void setEndpoint(String endpoint) { this.endpoint = endpoint; }

        public long getDuration() { return duration; }
        public void setDuration(long duration) { this.duration = duration; }

        public boolean isSuccess() { return success; }
        public void setSuccess(boolean success) { this.success = success; }

        public int getStatusCode() { return statusCode; }
        public void setStatusCode(int statusCode) { this.statusCode = statusCode; }

        public long getContentLength() { return contentLength; }
        public void setContentLength(long contentLength) { this.contentLength = contentLength; }

        public LocalDateTime getTimestamp() { return timestamp; }
        public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    }
}
