package com.eduardograngeiro.apitest.report;

import com.eduardograngeiro.apitest.model.Evidence;
import com.eduardograngeiro.apitest.model.PerformanceMetrics;
import freemarker.template.Configuration;
import freemarker.template.Template;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.StringWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HtmlReportGenerator {

    private static final Logger log = LoggerFactory.getLogger(HtmlReportGenerator.class);
    private static final String CONSOLIDATED_REPORT_DIR = "target/consolidated-reports";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");

    public String generateConsolidatedReport(String testName, List<Evidence> evidences,
                                           Map<String, PerformanceMetrics> performanceMetrics,
                                           String evidenceReportPath, String performanceReportPath) {

        try {
            createReportDirectory();

            Configuration cfg = new Configuration(Configuration.VERSION_2_3_32);
            cfg.setClassForTemplateLoading(this.getClass(), "/templates");
            cfg.setDefaultEncoding("UTF-8");

            Template template = cfg.getTemplate("consolidated-report.html");

            // Calcula estatísticas
            int totalEvidences = evidences.size();
            int passedEvidences = (int) evidences.stream().filter(Evidence::isPassed).count();
            int failedEvidences = totalEvidences - passedEvidences;

            int totalRequests = 0;
            int successfulRequests = 0;
            double overallAvg = 0;

            if (performanceMetrics != null && !performanceMetrics.isEmpty()) {
                totalRequests = performanceMetrics.values().stream()
                        .mapToInt(PerformanceMetrics::getTotalRequests)
                        .sum();
                successfulRequests = performanceMetrics.values().stream()
                        .mapToInt(PerformanceMetrics::getSuccessfulRequests)
                        .sum();
                overallAvg = performanceMetrics.values().stream()
                        .mapToDouble(PerformanceMetrics::getAvgResponseTime)
                        .average()
                        .orElse(0);
            }

            Map<String, Object> data = new HashMap<>();
            data.put("testName", testName);
            data.put("generatedAt", LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
            data.put("evidences", evidences);
            data.put("performanceMetrics", performanceMetrics != null ? performanceMetrics.values() : List.of());
            data.put("totalEvidences", totalEvidences);
            data.put("passedEvidences", passedEvidences);
            data.put("failedEvidences", failedEvidences);
            data.put("totalRequests", totalRequests);
            data.put("successfulRequests", successfulRequests);
            data.put("overallAvgResponseTime", String.format("%.2f", overallAvg));
            data.put("evidenceReportPath", evidenceReportPath);
            data.put("performanceReportPath", performanceReportPath);

            StringWriter writer = new StringWriter();
            template.process(data, writer);

            String fileName = String.format("%s/consolidated_%s_%s.html",
                    CONSOLIDATED_REPORT_DIR,
                    testName.replaceAll("[^a-zA-Z0-9]", "_"),
                    LocalDateTime.now().format(FORMATTER));

            Files.writeString(Paths.get(fileName), writer.toString());

            log.info("Relatório consolidado gerado: {}", fileName);
            return fileName;

        } catch (Exception e) {
            log.error("Erro ao gerar relatório consolidado", e);
            throw new RuntimeException("Falha ao gerar relatório consolidado", e);
        }
    }

    private void createReportDirectory() {
        try {
            Path path = Paths.get(CONSOLIDATED_REPORT_DIR);
            if (!Files.exists(path)) {
                Files.createDirectories(path);
            }
        } catch (Exception e) {
            log.error("Erro ao criar diretório de relatórios consolidados", e);
        }
    }
}
