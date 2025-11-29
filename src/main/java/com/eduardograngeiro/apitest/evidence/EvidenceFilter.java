package com.eduardograngeiro.apitest.evidence;

import com.eduardograngeiro.apitest.model.ApiRequest;
import com.eduardograngeiro.apitest.model.ApiResponse;
import com.eduardograngeiro.apitest.model.Evidence;
import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

public class EvidenceFilter implements Filter {

    private static final Logger log = LoggerFactory.getLogger(EvidenceFilter.class);

    private final EvidenceCollector evidenceCollector;
    private final boolean maskSensitiveData;

    public EvidenceFilter(EvidenceCollector evidenceCollector, boolean maskSensitiveData) {
        this.evidenceCollector = evidenceCollector;
        this.maskSensitiveData = maskSensitiveData;
    }

    @Override
    public Response filter(FilterableRequestSpecification requestSpec,
                          FilterableResponseSpecification responseSpec,
                          FilterContext ctx) {

        String requestId = UUID.randomUUID().toString();
        LocalDateTime timestamp = LocalDateTime.now();

        // Captura Request
        ApiRequest apiRequest = captureRequest(requestSpec, requestId, timestamp);

        // Executa a requisição
        Response response = ctx.next(requestSpec, responseSpec);

        // Captura Response
        ApiResponse apiResponse = captureResponse(response, requestId);

        // Cria evidência
        Evidence evidence = new Evidence();
        evidence.setEvidenceId(UUID.randomUUID().toString());
        evidence.setTimestamp(timestamp);
        evidence.setRequest(apiRequest);
        evidence.setResponse(apiResponse);
        evidence.setPassed(response.getStatusCode() >= 200 && response.getStatusCode() < 300);

        // Adiciona à coleção
        evidenceCollector.addEvidence(evidence);

        log.info("Evidência capturada - Request ID: {} - Status: {} - Tempo: {}ms",
                requestId, response.getStatusCode(), response.getTime());

        return response;
    }

    private ApiRequest captureRequest(FilterableRequestSpecification requestSpec,
                                      String requestId,
                                      LocalDateTime timestamp) {

        Map<String, String> headers = requestSpec.getHeaders().asList().stream()
                .collect(Collectors.toMap(
                        header -> header.getName(),
                        header -> maskSensitiveData ? maskSensitiveHeader(header.getName(), header.getValue()) : header.getValue(),
                        (v1, v2) -> v1
                ));

        Map<String, String> queryParams = new HashMap<>();
        if (requestSpec.getQueryParams() != null) {
            requestSpec.getQueryParams().forEach((key, value) ->
                    queryParams.put(key, value.toString())
            );
        }

        String body = requestSpec.getBody() != null ? requestSpec.getBody().toString() : null;
        if (maskSensitiveData && body != null) {
            body = maskSensitiveBody(body);
        }

        ApiRequest apiRequest = new ApiRequest();
        apiRequest.setRequestId(requestId);
        apiRequest.setTimestamp(timestamp);
        apiRequest.setMethod(requestSpec.getMethod());
        apiRequest.setUrl(requestSpec.getURI());
        apiRequest.setHeaders(headers);
        apiRequest.setQueryParams(queryParams);
        apiRequest.setBody(body);
        apiRequest.setContentType(requestSpec.getContentType());

        return apiRequest;
    }

    private ApiResponse captureResponse(Response response, String requestId) {

        Map<String, String> headers = response.getHeaders().asList().stream()
                .collect(Collectors.toMap(
                        header -> header.getName(),
                        header -> header.getValue(),
                        (v1, v2) -> v1
                ));

        String body = null;
        try {
            body = response.getBody().asString();
        } catch (Exception e) {
            log.warn("Não foi possível capturar o body da response", e);
        }

        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setRequestId(requestId);
        apiResponse.setTimestamp(LocalDateTime.now());
        apiResponse.setStatusCode(response.getStatusCode());
        apiResponse.setStatusLine(response.getStatusLine());
        apiResponse.setHeaders(headers);
        apiResponse.setBody(body);
        apiResponse.setResponseTime(response.getTime());
        apiResponse.setContentLength(response.getBody().asByteArray().length);
        apiResponse.setContentType(response.getContentType());

        return apiResponse;
    }

    private String maskSensitiveHeader(String headerName, String headerValue) {
        String lowerName = headerName.toLowerCase();
        if (lowerName.contains("authorization") ||
            lowerName.contains("token") ||
            lowerName.contains("api-key") ||
            lowerName.contains("password")) {
            return "***MASKED***";
        }
        return headerValue;
    }

    private String maskSensitiveBody(String body) {
        return body.replaceAll("(\"password\"\\s*:\\s*\")([^\"]+)(\")", "$1***MASKED***$3")
                   .replaceAll("(\"token\"\\s*:\\s*\")([^\"]+)(\")", "$1***MASKED***$3")
                   .replaceAll("(\"apiKey\"\\s*:\\s*\")([^\"]+)(\")", "$1***MASKED***$3");
    }
}
