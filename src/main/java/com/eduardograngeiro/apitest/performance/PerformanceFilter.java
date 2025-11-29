package com.eduardograngeiro.apitest.performance;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;

public class PerformanceFilter implements Filter {

    private static final Logger log = LoggerFactory.getLogger(PerformanceFilter.class);

    private final PerformanceMonitor performanceMonitor;

    public PerformanceFilter(PerformanceMonitor performanceMonitor) {
        this.performanceMonitor = performanceMonitor;
    }

    @Override
    public Response filter(FilterableRequestSpecification requestSpec,
                          FilterableResponseSpecification responseSpec,
                          FilterContext ctx) {

        String endpoint = requestSpec.getMethod() + " " + requestSpec.getURI();

        long startTime = System.currentTimeMillis();
        LocalDateTime requestTime = LocalDateTime.now();

        Response response = null;
        boolean success = false;

        try {
            response = ctx.next(requestSpec, responseSpec);
            success = response.getStatusCode() >= 200 && response.getStatusCode() < 300;
            return response;

        } catch (Exception e) {
            log.error("Erro durante execução da requisição: {}", endpoint, e);
            throw e;

        } finally {
            long duration = System.currentTimeMillis() - startTime;

            long contentLength = 0;
            if (response != null) {
                try {
                    contentLength = response.getBody().asByteArray().length;
                } catch (Exception e) {
                    log.warn("Não foi possível obter tamanho do conteúdo");
                }
            }

            performanceMonitor.recordRequest(
                    endpoint,
                    duration,
                    success,
                    response != null ? response.getStatusCode() : 0,
                    contentLength,
                    requestTime
            );

            log.debug("Performance registrada - Endpoint: {} - Duração: {}ms - Sucesso: {}",
                    endpoint, duration, success);
        }
    }
}
