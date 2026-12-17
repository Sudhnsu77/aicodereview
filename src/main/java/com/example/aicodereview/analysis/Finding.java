package com.example.aicodereview.analysis;

public record Finding(String rule, int line, int priority, String message) {
}
