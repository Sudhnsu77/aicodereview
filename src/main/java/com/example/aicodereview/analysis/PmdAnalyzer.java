package com.example.aicodereview.analysis;

import net.sourceforge.pmd.PMDConfiguration;
import net.sourceforge.pmd.PmdAnalysis;
import net.sourceforge.pmd.lang.document.FileId;
import net.sourceforge.pmd.reporting.Report;
import org.springframework.stereotype.Component;

@Component
public class PmdAnalyzer {
    public AnalysisResult analyze(String fileName, String code) {
        try (PmdAnalysis pmd = PmdAnalysis.create(new PMDConfiguration())) {

            // 1. Give the teacher a rulebook
            pmd.addRuleSet(pmd.newRuleSetLoader()
                    .loadFromResource("rulesets/java/quickstart.xml"));

            // 2. Hand over the student's paper
            pmd.files().addSourceFile(FileId.fromPathLikeString(fileName), code);

            // 3. Check it
            Report report = pmd.performAnalysisAndCollectReport();

            // 4. Copy each red mark into our Finding
            var findings = report.getViolations().stream()
                    .map(v -> new Finding(v.getRule().getName(), v.getBeginLine(),
                            v.getRule().getPriority().getPriority(), v.getDescription()))
                    .toList();

            // 5. Note anything PMD couldn't read
            var errors = report.getProcessingErrors().stream()
                    .map(e -> e.getMsg())
                    .toList();

            return new AnalysisResult(findings, errors);
        }
    }

}
