package com.albaraka.assistant.models;

/**
 * Representation simplifiee d'un client (mock).
 */
public record User(
        long userId,
        String fullName,
        String iban,
        double currentBalance
) {
}

