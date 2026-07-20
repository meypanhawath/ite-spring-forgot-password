package co.istad.productapi.dto.product;

import co.istad.productapi.dto.CategoryResponse;

import java.math.BigDecimal;
import java.util.Set;

public record ProductResponse(
        Integer id ,
        String name,
        String description,
        BigDecimal price,
        String slug,
        String thumbnail,
        Integer qty ,
        CategoryResponse category,

        Set<String> tags
) {
}
