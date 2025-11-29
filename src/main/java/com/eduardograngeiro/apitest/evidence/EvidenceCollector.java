package com.eduardograngeiro.apitest.evidence;

import com.eduardograngeiro.apitest.model.Evidence;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class EvidenceCollector {

    private static final Logger log = LoggerFactory.getLogger(EvidenceCollector.class);

    private final List<Evidence> evidences = new CopyOnWriteArrayList<>();
    private final String testName;

    public EvidenceCollector(String testName) {
        this.testName = testName;
    }

    public void addEvidence(Evidence evidence) {
        evidence.setTestName(testName);
        evidences.add(evidence);
        log.debug("Evidência adicionada: {}", evidence.getEvidenceId());
    }

    public List<Evidence> getEvidences() {
        return Collections.unmodifiableList(new ArrayList<>(evidences));
    }

    public void clear() {
        evidences.clear();
        log.info("Evidências limpas para o teste: {}", testName);
    }

    public int getEvidenceCount() {
        return evidences.size();
    }

    public long getPassedCount() {
        return evidences.stream().filter(Evidence::isPassed).count();
    }

    public long getFailedCount() {
        return evidences.stream().filter(e -> !e.isPassed()).count();
    }

    public String getTestName() {
        return testName;
    }
}
