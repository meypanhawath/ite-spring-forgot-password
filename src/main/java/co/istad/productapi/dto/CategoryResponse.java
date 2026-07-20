package co.istad.productapi.dto;

import lombok.Builder;

import java.util.List;

@Builder
public record CategoryResponse(
        Integer id,
        String name,
        String description,

        List<CategoryResponse> subCategories
) {
}
