package dev.fabiokusaba.desafio.capputeeno.mapper;

import dev.fabiokusaba.desafio.capputeeno.dto.ProductDto;
import dev.fabiokusaba.desafio.capputeeno.entity.Product;
import dev.fabiokusaba.desafio.capputeeno.entity.ProductCategory;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public static ProductDto toDto(Product product) {
        return ProductDto.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .imageUrl(product.getImageUrl())
                .category(product.getCategory().toApi())
                .priceInCents(product.getPriceInCents())
                .build();
    }

    public static Product toEntity(ProductDto dto) {
        return Product.builder()
                .name(dto.name())
                .description(dto.description())
                .imageUrl(dto.imageUrl())
                .category(ProductCategory.fromApi(dto.category()))
                .priceInCents(dto.priceInCents())
                .build();
    }
}
