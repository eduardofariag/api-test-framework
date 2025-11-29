package com.eduardograngeiro.apitest.model;

import java.time.LocalDateTime;
import java.util.List;

public class PerformanceMetrics {

    private String testId;
    private String endpoint;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private int totalRequests;
    private int successfulRequests;
    private int failedRequests;
    private List<Long> responseTimes;
    private long minResponseTime;
    private long maxResponseTime;
    private double avgResponseTime;
    private double medianResponseTime;
    private double percentile95;
    private double percentile99;
    private double throughput;
    private double errorRate;
    private long totalDataTransferred;
    private boolean slaViolated;
    private int slaViolationCount;

    public PerformanceMetrics() {}

    // Getters e Setters
    public String getTestId() { return testId; }
    public void setTestId(String testId) { this.testId = testId; }

    public String getEndpoint() { return endpoint; }
    public void setEndpoint(String endpoint) { this.endpoint = endpoint; }

    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }

    public int getTotalRequests() { return totalRequests; }
    public void setTotalRequests(int totalRequests) { this.totalRequests = totalRequests; }

    public int getSuccessfulRequests() { return successfulRequests; }
    public void setSuccessfulRequests(int successfulRequests) { this.successfulRequests = successfulRequests; }

    public int getFailedRequests() { return failedRequests; }
    public void setFailedRequests(int failedRequests) { this.failedRequests = failedRequests; }

    public List<Long> getResponseTimes() { return responseTimes; }
    public void setResponseTimes(List<Long> responseTimes) { this.responseTimes = responseTimes; }

    public long getMinResponseTime() { return minResponseTime; }
    public void setMinResponseTime(long minResponseTime) { this.minResponseTime = minResponseTime; }

    public long getMaxResponseTime() { return maxResponseTime; }
    public void setMaxResponseTime(long maxResponseTime) { this.maxResponseTime = maxResponseTime; }

    public double getAvgResponseTime() { return avgResponseTime; }
    public void setAvgResponseTime(double avgResponseTime) { this.avgResponseTime = avgResponseTime; }

    public double getMedianResponseTime() { return medianResponseTime; }
    public void setMedianResponseTime(double medianResponseTime) { this.medianResponseTime = medianResponseTime; }

    public double getPercentile95() { return percentile95; }
    public void setPercentile95(double percentile95) { this.percentile95 = percentile95; }

    public double getPercentile99() { return percentile99; }
    public void setPercentile99(double percentile99) { this.percentile99 = percentile99; }

    public double getThroughput() { return throughput; }
    public void setThroughput(double throughput) { this.throughput = throughput; }

    public double getErrorRate() { return errorRate; }
    public void setErrorRate(double errorRate) { this.errorRate = errorRate; }

    public long getTotalDataTransferred() { return totalDataTransferred; }
    public void setTotalDataTransferred(long totalDataTransferred) { this.totalDataTransferred = totalDataTransferred; }

    public boolean isSlaViolated() { return slaViolated; }
    public void setSlaViolated(boolean slaViolated) { this.slaViolated = slaViolated; }

    public int getSlaViolationCount() { return slaViolationCount; }
    public void setSlaViolationCount(int slaViolationCount) { this.slaViolationCount = slaViolationCount; }
}
