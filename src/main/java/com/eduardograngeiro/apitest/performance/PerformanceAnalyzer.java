package com.eduardograngeiro.apitest.performance;

import com.eduardograngeiro.apitest.config.PerformanceConfig;
import com.eduardograngeiro.apitest.model.PerformanceMetrics;
import org.apache.commons.math3.stat.descriptive.DescriptiveStatistics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class PerformanceAnalyzer {

    private static final Logger log = LoggerFactory.getLogger(PerformanceAnalyzer.class);

    public static PerformanceMetrics analyze(String testId,
                                            String endpoint,
                                            List<PerformanceMonitor.RequestMetric> metrics,
                                            PerformanceConfig config,
                                            LocalDateTime startTime,
                                            LocalDateTime endTime) {

        log.info("Analisando performance para endpoint: {} - {} requisições", endpoint, metrics.size());

        List<Long> responseTimes = metrics.stream()
                .map(PerformanceMonitor.RequestMetric::getDuration)
                .collect(Collectors.toList());

        int totalRequests = metrics.size();
        int successfulRequests = (int) metrics.stream()
                .filter(PerformanceMonitor.RequestMetric::isSuccess)
                .count();
        int failedRequests = totalRequests - successfulRequests;

        DescriptiveStatistics stats = new DescriptiveStatistics();
        responseTimes.forEach(stats::addValue);

        long minResponseTime = (long) stats.getMin();
        long maxResponseTime = (long) stats.getMax();
        double avgResponseTime = stats.getMean();
        double medianResponseTime = stats.getPercentile(50);

        double percentile95 = config.isCalculatePercentiles() ? stats.getPercentile(95) : 0;
        double percentile99 = config.isCalculatePercentiles() ? stats.getPercentile(99) : 0;

        // Calcula throughput
        double throughput = 0;
        if (config.isCalculateThroughput() && startTime != null && endTime != null) {
            long durationSeconds = Duration.between(startTime, endTime).getSeconds();
            if (durationSeconds > 0) {
                throughput = (double) totalRequests / durationSeconds;
            }
        }

        // Calcula taxa de erro
        double errorRate = totalRequests > 0 ? (double) failedRequests / totalRequests : 0;

        // Calcula total de dados transferidos
        long totalDataTransferred = metrics.stream()
                .mapToLong(PerformanceMonitor.RequestMetric::getContentLength)
                .sum();

        // Verifica violações de SLA
        int slaViolationCount = (int) responseTimes.stream()
                .filter(time -> time > config.getMaxResponseTime())
                .count();

        boolean slaViolated = slaViolationCount > 0;

        // Detecta anomalias
        if (config.isDetectAnomalies()) {
            detectAnomalies(responseTimes, stats);
        }

        // Alerta se taxa de erro ultrapassar threshold
        if (config.isAlertOnErrors() && errorRate > config.getErrorRateThreshold()) {
            log.error("🚨 TAXA DE ERRO ALTA - Endpoint: {} - Taxa: {:.2%} - Threshold: {:.2%}",
                    endpoint, errorRate, config.getErrorRateThreshold());
        }

        PerformanceMetrics performanceMetrics = new PerformanceMetrics();
        performanceMetrics.setTestId(testId);
        performanceMetrics.setEndpoint(endpoint);
        performanceMetrics.setStartTime(startTime);
        performanceMetrics.setEndTime(endTime);
        performanceMetrics.setTotalRequests(totalRequests);
        performanceMetrics.setSuccessfulRequests(successfulRequests);
        performanceMetrics.setFailedRequests(failedRequests);
        performanceMetrics.setResponseTimes(responseTimes);
        performanceMetrics.setMinResponseTime(minResponseTime);
        performanceMetrics.setMaxResponseTime(maxResponseTime);
        performanceMetrics.setAvgResponseTime(avgResponseTime);
        performanceMetrics.setMedianResponseTime(medianResponseTime);
        performanceMetrics.setPercentile95(percentile95);
        performanceMetrics.setPercentile99(percentile99);
        performanceMetrics.setThroughput(throughput);
        performanceMetrics.setErrorRate(errorRate);
        performanceMetrics.setTotalDataTransferred(totalDataTransferred);
        performanceMetrics.setSlaViolated(slaViolated);
        performanceMetrics.setSlaViolationCount(slaViolationCount);

        log.info("Análise concluída - Avg: {:.2f}ms - P95: {:.2f}ms - P99: {:.2f}ms - Throughput: {:.2f} req/s",
                avgResponseTime, percentile95, percentile99, throughput);

        return performanceMetrics;
    }

    private static void detectAnomalies(List<Long> responseTimes, DescriptiveStatistics stats) {
        double mean = stats.getMean();
        double stdDev = stats.getStandardDeviation();
        double threshold = mean + (3 * stdDev);

        long anomalies = responseTimes.stream()
                .filter(time -> time > threshold)
                .count();

        if (anomalies > 0) {
            log.warn("⚠️ ANOMALIAS DETECTADAS - {} requisições com tempo acima de {:.2f}ms (3σ)",
                    anomalies, threshold);
        }
    }
}
