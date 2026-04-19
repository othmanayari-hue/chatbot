package com.albaraka.assistant.dto;

/**
 * Detail d'arrondi (round-up) par transaction.
 */
public record RoundUpResultDto(
        long transactionId,
        double transactionAmount,
        double roundUpAmount
) {
}

