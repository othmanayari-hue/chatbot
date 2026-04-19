package com.albaraka.assistant.models;

import java.time.LocalDate;

/**
 * Transaction bancaire mockee.
 */
public record Transaction(
        long transactionId,
        long userId,
        double amount,
        String category,
        TransactionType transactionType,
        LocalDate bookingDate,
        boolean recurring,
        String description
) {
}

