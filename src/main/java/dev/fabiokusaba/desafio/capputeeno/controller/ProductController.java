package dev.fabiokusaba.desafio.capputeeno.controller;

import dev.fabiokusaba.desafio.capputeeno.dto.ProductDto;
import dev.fabiokusaba.desafio.capputeeno.dto.ProductPaginationDto;
import dev.fabiokusaba.desafio.capputeeno.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public ProductPaginationDto list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "12") int perPage,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String sort
    ) {
        return productService.list(page, perPage, search, category, sort);
    }

    @GetMapping("/{id}")
    public ProductDto get(@PathVariable UUID id) {
        return productService.getById(id);
    }
}
