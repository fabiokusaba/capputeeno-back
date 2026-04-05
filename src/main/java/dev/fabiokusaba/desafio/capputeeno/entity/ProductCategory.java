package dev.fabiokusaba.desafio.capputeeno.entity;

public enum ProductCategory {
    MUGS,
    T_SHIRTS;

    public String toApi() {
        return this == MUGS ? "mugs" : "t-shirts";
    }

    public static ProductCategory fromApi(String value) {
        if (value == null) {
            return null;
        }

        return switch (value) {
            case "mugs" -> MUGS;
            case "t-shirts" -> T_SHIRTS;
            default -> throw new IllegalArgumentException("Invalid product category: " + value);
        };
    }
}
