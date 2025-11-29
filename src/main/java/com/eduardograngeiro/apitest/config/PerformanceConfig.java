package com.eduardograngeiro.apitest.config;

public class PerformanceConfig {

    private long maxResponseTime = 2000;
    private long warningResponseTime = 1000;
    private int numberOfRequests = 1;
    private int concurrentUsers = 1;
    private long delayBetweenRequests = 0;
    private long rampUpTime = 0;
    private boolean calculatePercentiles = true;
    private boolean calculateThroughput = true;
    private boolean detectAnomalies = true;
    private boolean alertOnSlaViolation = true;
    private boolean alertOnErrors = true;
    private double errorRateThreshold = 0.05;
    private boolean generateChart = true;
    private boolean compareWithBaseline = false;
    private String baselineFile;

    // Getters e Setters
    public long getMaxResponseTime() { return maxResponseTime; }
    public void setMaxResponseTime(long maxResponseTime) { this.maxResponseTime = maxResponseTime; }

    public long getWarningResponseTime() { return warningResponseTime; }
    public void setWarningResponseTime(long warningResponseTime) { this.warningResponseTime = warningResponseTime; }

    public int getNumberOfRequests() { return numberOfRequests; }
    public void setNumberOfRequests(int numberOfRequests) { this.numberOfRequests = numberOfRequests; }

    public int getConcurrentUsers() { return concurrentUsers; }
    public void setConcurrentUsers(int concurrentUsers) { this.concurrentUsers = concurrentUsers; }

    public long getDelayBetweenRequests() { return delayBetweenRequests; }
    public void setDelayBetweenRequests(long delayBetweenRequests) { this.delayBetweenRequests = delayBetweenRequests; }

    public long getRampUpTime() { return rampUpTime; }
    public void setRampUpTime(long rampUpTime) { this.rampUpTime = rampUpTime; }

    public boolean isCalculatePercentiles() { return calculatePercentiles; }
    public void setCalculatePercentiles(boolean calculatePercentiles) { this.calculatePercentiles = calculatePercentiles; }

    public boolean isCalculateThroughput() { return calculateThroughput; }
    public void setCalculateThroughput(boolean calculateThroughput) { this.calculateThroughput = calculateThroughput; }

    public boolean isDetectAnomalies() { return detectAnomalies; }
    public void setDetectAnomalies(boolean detectAnomalies) { this.detectAnomalies = detectAnomalies; }

    public boolean isAlertOnSlaViolation() { return alertOnSlaViolation; }
    public void setAlertOnSlaViolation(boolean alertOnSlaViolation) { this.alertOnSlaViolation = alertOnSlaViolation; }

    public boolean isAlertOnErrors() { return alertOnErrors; }
    public void setAlertOnErrors(boolean alertOnErrors) { this.alertOnErrors = alertOnErrors; }

    public double getErrorRateThreshold() { return errorRateThreshold; }
    public void setErrorRateThreshold(double errorRateThreshold) { this.errorRateThreshold = errorRateThreshold; }

    public boolean isGenerateChart() { return generateChart; }
    public void setGenerateChart(boolean generateChart) { this.generateChart = generateChart; }

    public boolean isCompareWithBaseline() { return compareWithBaseline; }
    public void setCompareWithBaseline(boolean compareWithBaseline) { this.compareWithBaseline = compareWithBaseline; }

    public String getBaselineFile() { return baselineFile; }
    public void setBaselineFile(String baselineFile) { this.baselineFile = baselineFile; }
}
