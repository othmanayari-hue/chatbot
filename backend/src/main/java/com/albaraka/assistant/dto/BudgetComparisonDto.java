package com.albaraka.assistant.dto;

/**
 * Resultat de comparaison de budget par categorie.
 */
public record BudgetComparisonDto(
        String category,
        double previousMonthTotal,
        double currentMonthTotal,
        double evolutionPercent,
        String message
) {
}

