package com.hexaware.travelmate.entity;

import java.math.BigDecimal;

public final class Money {

    private final BigDecimal amount;
    private final String currency;

    // Constructor
    public Money(BigDecimal amount, String currency) {

        if (amount == null) {
            throw new IllegalArgumentException("Amount cannot be null");
        }

        if (currency == null || !currency.matches("[A-Z]{3}")) {
            throw new IllegalArgumentException("Invalid currency");
        }

        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }

        this.amount = amount;
        this.currency = currency;
    }

    // Getter for amount
    public BigDecimal getAmount() {
        return amount;
    }

    // Getter for currency
    public String getCurrency() {
        return currency;
    }

    // Display money details
    @Override
    public String toString() {
        return currency + " " + amount;
    }
}
