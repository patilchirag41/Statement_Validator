package com.statementvalidator.model;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Represents a Canonical Statement.
 * A single currency enforcement is implied as all entries and balances are expected 
 * to adhere to the overarching statement properties upon construction/parsing.
 */
public record Statement(
        String accountId,
        String statementNumber,
        Balance openingBalance,
        Balance closingBalance,
        List<Entry> entries
) {
    public Statement {
        Objects.requireNonNull(accountId, "accountId must not be null");
        Objects.requireNonNull(openingBalance, "openingBalance must not be null");
        Objects.requireNonNull(closingBalance, "closingBalance must not be null");
        entries = entries != null ? List.copyOf(entries) : Collections.emptyList();
    }
}
