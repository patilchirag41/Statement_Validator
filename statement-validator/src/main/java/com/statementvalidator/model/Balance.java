package com.statementvalidator.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;
import java.util.Objects;

/**
 * Represents a balance on a statement (opening or closing).
 */
public record Balance(
        String type,
        BigDecimal amount,
        Currency currency,
        CreditDebitIndicator indicator
) {
    public Balance {
        Objects.requireNonNull(type, "type must not be null");
        Objects.requireNonNull(amount, "amount must not be null");
        Objects.requireNonNull(currency, "currency must not be null");
        Objects.requireNonNull(indicator, "indicator must not be null");
    }
}
