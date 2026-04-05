package dev.fabiokusaba.desafio.capputeeno.service;

import dev.fabiokusaba.desafio.capputeeno.entity.Product;
import dev.fabiokusaba.desafio.capputeeno.entity.ProductCategory;
import org.springframework.data.jpa.domain.Specification;

public final class ProductSpecs {

    private ProductSpecs() {}


    // Spec Neutra -> não filtra nada
    public static Specification<Product> all() {
        return ((root, query, criteriaBuilder) -> criteriaBuilder.conjunction());
    }

    private static boolean blank(String s) {
        return s == null || s.isBlank();
    }

    // Spec Name Filter -> filtrar por nome
    public static Specification<Product> nameContains(String search) {
        if (blank(search)) {
            return all();
        }

        String like = "%" + search.trim().toLowerCase() + "%";

        return (root, query, criteriaBuilder) ->
                criteriaBuilder.like(criteriaBuilder.lower(root.get("name")), like);
    }

    // Spec Category Filter - filtrar por categoria
    public static Specification<Product> categoryEquals(ProductCategory category) {
        if (category == null) {
            return all();
        }

        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("category"), category);
    }
}
