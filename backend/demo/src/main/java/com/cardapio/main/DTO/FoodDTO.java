package com.cardapio.main.DTO;

import java.math.BigDecimal;

public record FoodDTO(
        Long id,
        String name,
        String description,
        String imageUrl,
        BigDecimal price
) {}
