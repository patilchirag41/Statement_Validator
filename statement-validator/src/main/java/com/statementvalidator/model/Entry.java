package com.statementvalidator.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Currency;
import java.util.Objects;

/**
 * Represents a single transaction entry within a Statement.
 */
public record Entry(
        String reference,
        BigDecimal amount,
        Currency currency,
        CreditDebitIndicator indicator,
        LocalDate bookingDate,
        LocalDate valueDate,
        String transactionType,
        String narrative
) {
    public Entry {
        Objects.requireNonNull(reference, "reference must not be null");
        Objects.requireNonNull(amount, "amount must not be null");
        Objects.requireNonNull(currency, "currency must not be null");
        Objects.requireNonNull(indicator, "indicator must not be null");
    }
}
