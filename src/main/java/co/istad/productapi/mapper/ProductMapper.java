package co.istad.productapi.mapper;


import co.istad.productapi.dto.product.ProductRequest;
import co.istad.productapi.dto.product.ProductResponse;
import co.istad.productapi.entity.Product;
import co.istad.productapi.entity.Tag;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring" , uses = {CategoryMapper.class})
public interface ProductMapper {




    @Mapping(target = "tags", source = "tags")
    ProductResponse mapToResponse(Product request);
    Product mapToProduct(ProductRequest request);



    default Set<String> mapToString(Set<Tag> tags ){
        return tags.stream()
                .map(Tag::getName)
                .collect(Collectors.toSet());
    }

}
