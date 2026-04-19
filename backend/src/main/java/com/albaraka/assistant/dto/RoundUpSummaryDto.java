package com.albaraka.assistant.dto;

import java.util.List;

/**
 * Resume global des arrondis.
 */
public record RoundUpSummaryDto(
        double totalRoundUp,
        List<RoundUpResultDto> details
) {
}

