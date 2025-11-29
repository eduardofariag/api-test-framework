package com.eduardograngeiro.apitest.evidence;

import com.eduardograngeiro.apitest.model.Evidence;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParser;
import freemarker.template.Configuration;
import freemarker.template.Template;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.StringWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EvidenceReportGenerator {

    private static final Logger log = LoggerFactory.getLogger(EvidenceReportGenerator.class);
    private static final String REPORT_DIR = "target/evidence-reports";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");

    private final Gson gson;
    private final ObjectMapper objectMapper;

    public EvidenceReportGenerator() {
        this.gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();

        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
        this.objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    public String generateHtmlReport(List<Evidence> evidences, String testName) {
        try {
            createReportDirectory();

            Configuration cfg = new Configuration(Configuration.VERSION_2_3_32);
            cfg.setClassForTemplateLoading(this.getClass(), "/templates");
            cfg.setDefaultEncoding("UTF-8");

            Template template = cfg.getTemplate("evidence-report.html");

            long passedCount = evidences.stream().filter(Evidence::isPassed).count();
            long failedCount = evidences.stream().filter(e -> !e.isPassed()).count();

            Map<String, Object> data = new HashMap<>();
            data.put("testName", testName);
            data.put("generatedAt", LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
            data.put("evidences", evidences);
            data.put("totalCount", evidences.size());
            data.put("passedCount", passedCount);
            data.put("failedCount", failedCount);

            StringWriter writer = new StringWriter();
            template.process(data, writer);

            String fileName = String.format("%s/evidence_%s_%s.html",
                    REPORT_DIR,
                    testName.replaceAll("[^a-zA-Z0-9]", "_"),
                    LocalDateTime.now().format(FORMATTER));

            Files.writeString(Paths.get(fileName), writer.toString());

            log.info("Relatório HTML de evidências gerado: {}", fileName);
            return fileName;

        } catch (Exception e) {
            log.error("Erro ao gerar relatório HTML", e);
            throw new RuntimeException("Falha ao gerar relatório HTML", e);
        }
    }

    public String generateJsonReport(List<Evidence> evidences, String testName) {
        try {
            createReportDirectory();

            Map<String, Object> report = new HashMap<>();
            report.put("testName", testName);
            report.put("generatedAt", LocalDateTime.now());
            report.put("evidences", evidences);
            report.put("summary", Map.of(
                    "total", evidences.size(),
                    "passed", evidences.stream().filter(Evidence::isPassed).count(),
                    "failed", evidences.stream().filter(e -> !e.isPassed()).count()
            ));

            String fileName = String.format("%s/evidence_%s_%s.json",
                    REPORT_DIR,
                    testName.replaceAll("[^a-zA-Z0-9]", "_"),
                    LocalDateTime.now().format(FORMATTER));

            objectMapper.writeValue(new File(fileName), report);

            log.info("Relatório JSON de evidências gerado: {}", fileName);
            return fileName;

        } catch (Exception e) {
            log.error("Erro ao gerar relatório JSON", e);
            throw new RuntimeException("Falha ao gerar relatório JSON", e);
        }
    }

    public String prettifyJson(String json) {
        try {
            return gson.toJson(JsonParser.parseString(json));
        } catch (Exception e) {
            return json;
        }
    }

    private void createReportDirectory() {
        try {
            Path path = Paths.get(REPORT_DIR);
            if (!Files.exists(path)) {
                Files.createDirectories(path);
            }
        } catch (Exception e) {
            log.error("Erro ao criar diretório de relatórios", e);
        }
    }
}
