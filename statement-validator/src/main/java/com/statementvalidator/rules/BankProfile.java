package com.statementvalidator.rules;

import java.util.List;

public record BankProfile(
        String bankName,
        String statementType,
        List<RuleDefinition> rules
) {}
