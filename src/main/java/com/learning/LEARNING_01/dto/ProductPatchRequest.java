package com.learning.LEARNING_01.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

/**
 * Partial update request: every field is optional (null = leave unchanged).
 */
public record ProductPatchRequest(

        @Size(min = 1, max = 100, message = "name must be between 1 and 100 characters")
        @Pattern(regexp = ".*\\S.*", message = "name cannot be blank")
        String name,

        @Positive(message = "price must be greater than 0")
        @Digits(integer = 8, fraction = 2, message = "price must have at most 8 integer and 2 decimal digits")
        BigDecimal price,

        @PositiveOrZero(message = "quantity cannot be negative")
        Integer quantity
) {
}
