package com.eduardograngeiro.apitest.model;

import java.time.LocalDateTime;
import java.util.Map;

public class ApiResponse {

    private String requestId;
    private LocalDateTime timestamp;
    private int statusCode;
    private String statusLine;
    private Map<String, String> headers;
    private String body;
    private long responseTime;
    private long contentLength;
    private String contentType;

    public ApiResponse() {}

    public ApiResponse(String requestId, LocalDateTime timestamp, int statusCode, String statusLine,
                      Map<String, String> headers, String body, long responseTime,
                      long contentLength, String contentType) {
        this.requestId = requestId;
        this.timestamp = timestamp;
        this.statusCode = statusCode;
        this.statusLine = statusLine;
        this.headers = headers;
        this.body = body;
        this.responseTime = responseTime;
        this.contentLength = contentLength;
        this.contentType = contentType;
    }

    // Getters e Setters
    public String getRequestId() { return requestId; }
    public void setRequestId(String requestId) { this.requestId = requestId; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public int getStatusCode() { return statusCode; }
    public void setStatusCode(int statusCode) { this.statusCode = statusCode; }

    public String getStatusLine() { return statusLine; }
    public void setStatusLine(String statusLine) { this.statusLine = statusLine; }

    public Map<String, String> getHeaders() { return headers; }
    public void setHeaders(Map<String, String> headers) { this.headers = headers; }

    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }

    public long getResponseTime() { return responseTime; }
    public void setResponseTime(long responseTime) { this.responseTime = responseTime; }

    public long getContentLength() { return contentLength; }
    public void setContentLength(long contentLength) { this.contentLength = contentLength; }

    public String getContentType() { return contentType; }
    public void setContentType(String contentType) { this.contentType = contentType; }
}
