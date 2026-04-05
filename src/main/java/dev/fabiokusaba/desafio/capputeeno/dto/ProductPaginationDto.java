package dev.fabiokusaba.desafio.capputeeno.dto;

import java.util.List;

public record ProductPaginationDto(
        List<ProductDto> items,
        long total
) {
}
