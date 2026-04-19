package com.albaraka.assistant.dto;

/**
 * Resultat de prediction de solde.
 */
public record BalanceAlertDto(
        double predictedBalanceIn7Days,
        boolean negativeRisk,
        String message
) {
}

