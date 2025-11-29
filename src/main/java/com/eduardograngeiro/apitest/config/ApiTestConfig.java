package com.eduardograngeiro.apitest.config;

import java.util.HashMap;
import java.util.Map;

public class ApiTestConfig {

    private String baseUrl;
    private String endpoint;
    private String method;

    private Map<String, String> headers = new HashMap<>();
    private Map<String, String> queryParams = new HashMap<>();
    private Map<String, Object> pathParams = new HashMap<>();

    private String requestBody;
    private AuthConfig authConfig;

    private int timeout = 30000;
    private boolean followRedirects = true;
    private boolean relaxedHttpsValidation = false;
    private String contentType = "application/json";

    // Configurações de evidência
    private boolean captureEvidence = true;
    private boolean maskSensitiveData = true;
    private boolean prettifyJson = true;

    // Configurações de performance
    private boolean monitorPerformance = true;
    private PerformanceConfig performanceConfig;

    // Getters e Setters
    public String getBaseUrl() { return baseUrl; }
    public void setBaseUrl(String baseUrl) { this.baseUrl = baseUrl; }

    public String getEndpoint() { return endpoint; }
    public void setEndpoint(String endpoint) { this.endpoint = endpoint; }

    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }

    public Map<String, String> getHeaders() { return headers; }
    public void setHeaders(Map<String, String> headers) { this.headers = headers; }

    public Map<String, String> getQueryParams() { return queryParams; }
    public void setQueryParams(Map<String, String> queryParams) { this.queryParams = queryParams; }

    public Map<String, Object> getPathParams() { return pathParams; }
    public void setPathParams(Map<String, Object> pathParams) { this.pathParams = pathParams; }

    public String getRequestBody() { return requestBody; }
    public void setRequestBody(String requestBody) { this.requestBody = requestBody; }

    public AuthConfig getAuthConfig() { return authConfig; }
    public void setAuthConfig(AuthConfig authConfig) { this.authConfig = authConfig; }

    public int getTimeout() { return timeout; }
    public void setTimeout(int timeout) { this.timeout = timeout; }

    public boolean isFollowRedirects() { return followRedirects; }
    public void setFollowRedirects(boolean followRedirects) { this.followRedirects = followRedirects; }

    public boolean isRelaxedHttpsValidation() { return relaxedHttpsValidation; }
    public void setRelaxedHttpsValidation(boolean relaxedHttpsValidation) { this.relaxedHttpsValidation = relaxedHttpsValidation; }

    public String getContentType() { return contentType; }
    public void setContentType(String contentType) { this.contentType = contentType; }

    public boolean isCaptureEvidence() { return captureEvidence; }
    public void setCaptureEvidence(boolean captureEvidence) { this.captureEvidence = captureEvidence; }

    public boolean isMaskSensitiveData() { return maskSensitiveData; }
    public void setMaskSensitiveData(boolean maskSensitiveData) { this.maskSensitiveData = maskSensitiveData; }

    public boolean isPrettifyJson() { return prettifyJson; }
    public void setPrettifyJson(boolean prettifyJson) { this.prettifyJson = prettifyJson; }

    public boolean isMonitorPerformance() { return monitorPerformance; }
    public void setMonitorPerformance(boolean monitorPerformance) { this.monitorPerformance = monitorPerformance; }

    public PerformanceConfig getPerformanceConfig() { return performanceConfig; }
    public void setPerformanceConfig(PerformanceConfig performanceConfig) { this.performanceConfig = performanceConfig; }

    // Builder pattern manual
    public static class Builder {
        private ApiTestConfig config = new ApiTestConfig();

        public Builder baseUrl(String baseUrl) {
            config.setBaseUrl(baseUrl);
            return this;
        }

        public Builder endpoint(String endpoint) {
            config.setEndpoint(endpoint);
            return this;
        }

        public Builder method(String method) {
            config.setMethod(method);
            return this;
        }

        public Builder headers(Map<String, String> headers) {
            config.setHeaders(headers);
            return this;
        }

        public Builder queryParams(Map<String, String> queryParams) {
            config.setQueryParams(queryParams);
            return this;
        }

        public Builder pathParams(Map<String, Object> pathParams) {
            config.setPathParams(pathParams);
            return this;
        }

        public Builder requestBody(String requestBody) {
            config.setRequestBody(requestBody);
            return this;
        }

        public Builder authConfig(AuthConfig authConfig) {
            config.setAuthConfig(authConfig);
            return this;
        }

        public Builder timeout(int timeout) {
            config.setTimeout(timeout);
            return this;
        }

        public Builder followRedirects(boolean followRedirects) {
            config.setFollowRedirects(followRedirects);
            return this;
        }

        public Builder relaxedHttpsValidation(boolean relaxedHttpsValidation) {
            config.setRelaxedHttpsValidation(relaxedHttpsValidation);
            return this;
        }

        public Builder contentType(String contentType) {
            config.setContentType(contentType);
            return this;
        }

        public Builder captureEvidence(boolean captureEvidence) {
            config.setCaptureEvidence(captureEvidence);
            return this;
        }

        public Builder maskSensitiveData(boolean maskSensitiveData) {
            config.setMaskSensitiveData(maskSensitiveData);
            return this;
        }

        public Builder prettifyJson(boolean prettifyJson) {
            config.setPrettifyJson(prettifyJson);
            return this;
        }

        public Builder monitorPerformance(boolean monitorPerformance) {
            config.setMonitorPerformance(monitorPerformance);
            return this;
        }

        public Builder performanceConfig(PerformanceConfig performanceConfig) {
            config.setPerformanceConfig(performanceConfig);
            return this;
        }

        public ApiTestConfig build() {
            return config;
        }
    }

    public static Builder builder() {
        return new Builder();
    }
}
