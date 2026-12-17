package com.example.aicodereview.analysis;

import java.util.List;

public record AnalysisResult(List<Finding> findings, List<String> errors) {

}
