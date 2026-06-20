package com.relatosdepapel.comms.dto;

import java.math.BigDecimal;

public record BookDto(
        Long id,
        String title,
        String author,
        String category,
        BigDecimal price,
        Integer stock,
        Boolean visible,
        String description
) {
}
