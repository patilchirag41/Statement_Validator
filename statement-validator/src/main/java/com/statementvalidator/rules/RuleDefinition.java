package com.statementvalidator.rules;

import java.util.List;

public record RuleDefinition(
        String field,
        RuleType type,
        String errorMessage,
        List<String> allowedValues,
        Integer maxLength,
        String formatRegex
) {}
