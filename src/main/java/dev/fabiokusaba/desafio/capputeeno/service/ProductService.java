package dev.fabiokusaba.desafio.capputeeno.service;

import dev.fabiokusaba.desafio.capputeeno.dto.ProductDto;
import dev.fabiokusaba.desafio.capputeeno.dto.ProductPaginationDto;
import dev.fabiokusaba.desafio.capputeeno.entity.Product;
import dev.fabiokusaba.desafio.capputeeno.entity.ProductCategory;
import dev.fabiokusaba.desafio.capputeeno.mapper.ProductMapper;
import dev.fabiokusaba.desafio.capputeeno.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.UUID;

import static dev.fabiokusaba.desafio.capputeeno.service.ProductSpecs.categoryEquals;
import static dev.fabiokusaba.desafio.capputeeno.service.ProductSpecs.nameContains;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductPaginationDto list(int page, int perPage, String search, String category, String sort) {
        int safePage = Math.max(1, page);
        int safePerPage = Math.clamp(perPage, 1, 60);

        ProductCategory cat = (category == null || category.isBlank() || "all".equalsIgnoreCase(category))
                ? null
                : ProductCategory.valueOf(category.toUpperCase());

        ProductSort sortEnum = ProductSort.fromApi(sort);

        Sort springSort = switch (sortEnum) {
            case NEWEST -> Sort.by(Sort.Direction.DESC, "createdAt");
            case PRICE_ASC -> Sort.by(Sort.Direction.ASC, "priceInCents");
            case PRICE_DESC -> Sort.by(Sort.Direction.DESC, "priceInCents");
        };

        Pageable pageable = PageRequest.of(safePage, safePerPage, springSort);
        Specification<Product> spec = Specification.where(nameContains(search)).and(categoryEquals(cat));

        Page<Product> result = productRepository.findAll(spec, pageable);

        return new ProductPaginationDto(
                result.getContent().stream().map(productMapper::toDto).toList(),
                result.getTotalElements()
        );
    }

    public ProductDto getById(UUID id) {
        Product product = productRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Product not found"));

        return productMapper.toDto(product);
    }
}
