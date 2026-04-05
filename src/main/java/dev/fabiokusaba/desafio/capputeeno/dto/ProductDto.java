package dev.fabiokusaba.desafio.capputeeno.dto;

import lombok.Builder;

import java.util.UUID;

@Builder
public record ProductDto(
        UUID id,
        String name,
        String description,
        String imageUrl,
        String category,
        long priceInCents) {
}
