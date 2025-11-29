package com.eduardograngeiro.apitest.model;

import java.time.LocalDateTime;

public class Evidence {

    private String evidenceId;
    private String testName;
    private LocalDateTime timestamp;
    private ApiRequest request;
    private ApiResponse response;
    private boolean passed;
    private String errorMessage;
    private String stackTrace;
    private String environment = "TEST";
    private String testSuite;
    private String testCase;

    public Evidence() {}

    public Evidence(String evidenceId, String testName, LocalDateTime timestamp,
                   ApiRequest request, ApiResponse response, boolean passed,
                   String errorMessage, String stackTrace, String environment,
                   String testSuite, String testCase) {
        this.evidenceId = evidenceId;
        this.testName = testName;
        this.timestamp = timestamp;
        this.request = request;
        this.response = response;
        this.passed = passed;
        this.errorMessage = errorMessage;
        this.stackTrace = stackTrace;
        this.environment = environment;
        this.testSuite = testSuite;
        this.testCase = testCase;
    }

    // Getters e Setters
    public String getEvidenceId() { return evidenceId; }
    public void setEvidenceId(String evidenceId) { this.evidenceId = evidenceId; }

    public String getTestName() { return testName; }
    public void setTestName(String testName) { this.testName = testName; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public ApiRequest getRequest() { return request; }
    public void setRequest(ApiRequest request) { this.request = request; }

    public ApiResponse getResponse() { return response; }
    public void setResponse(ApiResponse response) { this.response = response; }

    public boolean isPassed() { return passed; }
    public void setPassed(boolean passed) { this.passed = passed; }

    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }

    public String getStackTrace() { return stackTrace; }
    public void setStackTrace(String stackTrace) { this.stackTrace = stackTrace; }

    public String getEnvironment() { return environment; }
    public void setEnvironment(String environment) { this.environment = environment; }

    public String getTestSuite() { return testSuite; }
    public void setTestSuite(String testSuite) { this.testSuite = testSuite; }

    public String getTestCase() { return testCase; }
    public void setTestCase(String testCase) { this.testCase = testCase; }
}
