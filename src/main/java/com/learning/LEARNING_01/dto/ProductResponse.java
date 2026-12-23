package com.learning.LEARNING_01.dto;

import java.math.BigDecimal;

public record ProductResponse(

        Long id,
        String name,
        BigDecimal price,
        Integer quantity
) {
}
