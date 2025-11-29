package com.eduardograngeiro.apitest.model;

import java.time.LocalDateTime;
import java.util.Map;

public class ApiRequest {

    private String requestId;
    private LocalDateTime timestamp;
    private String method;
    private String url;
    private Map<String, String> headers;
    private Map<String, String> queryParams;
    private Map<String, Object> pathParams;
    private String body;
    private String contentType;

    public ApiRequest() {}

    public ApiRequest(String requestId, LocalDateTime timestamp, String method, String url,
                     Map<String, String> headers, Map<String, String> queryParams,
                     Map<String, Object> pathParams, String body, String contentType) {
        this.requestId = requestId;
        this.timestamp = timestamp;
        this.method = method;
        this.url = url;
        this.headers = headers;
        this.queryParams = queryParams;
        this.pathParams = pathParams;
        this.body = body;
        this.contentType = contentType;
    }

    // Getters e Setters
    public String getRequestId() { return requestId; }
    public void setRequestId(String requestId) { this.requestId = requestId; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public Map<String, String> getHeaders() { return headers; }
    public void setHeaders(Map<String, String> headers) { this.headers = headers; }

    public Map<String, String> getQueryParams() { return queryParams; }
    public void setQueryParams(Map<String, String> queryParams) { this.queryParams = queryParams; }

    public Map<String, Object> getPathParams() { return pathParams; }
    public void setPathParams(Map<String, Object> pathParams) { this.pathParams = pathParams; }

    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }

    public String getContentType() { return contentType; }
    public void setContentType(String contentType) { this.contentType = contentType; }
}
