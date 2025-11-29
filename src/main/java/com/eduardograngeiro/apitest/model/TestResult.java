package com.eduardograngeiro.apitest.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TestResult {

    private String testId;
    private String testName;
    private LocalDateTime executionTime;
    private List<Evidence> evidences = new ArrayList<>();
    private PerformanceMetrics performanceMetrics;
    private boolean passed;
    private String summary;
    private long totalDuration = 0;

    public TestResult() {}

    // Getters e Setters
    public String getTestId() { return testId; }
    public void setTestId(String testId) { this.testId = testId; }

    public String getTestName() { return testName; }
    public void setTestName(String testName) { this.testName = testName; }

    public LocalDateTime getExecutionTime() { return executionTime; }
    public void setExecutionTime(LocalDateTime executionTime) { this.executionTime = executionTime; }

    public List<Evidence> getEvidences() { return evidences; }
    public void setEvidences(List<Evidence> evidences) { this.evidences = evidences; }

    public PerformanceMetrics getPerformanceMetrics() { return performanceMetrics; }
    public void setPerformanceMetrics(PerformanceMetrics performanceMetrics) { this.performanceMetrics = performanceMetrics; }

    public boolean isPassed() { return passed; }
    public void setPassed(boolean passed) { this.passed = passed; }

    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }

    public long getTotalDuration() { return totalDuration; }
    public void setTotalDuration(long totalDuration) { this.totalDuration = totalDuration; }
}
