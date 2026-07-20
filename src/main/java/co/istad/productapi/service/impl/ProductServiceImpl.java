package co.istad.productapi.service.impl;
import co.istad.productapi.dto.ProductFilter;
import co.istad.productapi.dto.product.ProductRequest;
import co.istad.productapi.dto.product.ProductResponse;
import co.istad.productapi.dto.product.UpdateProductRequest;
import co.istad.productapi.entity.Product;
import co.istad.productapi.entity.ProductSpecification;
import co.istad.productapi.entity.Tag;
import co.istad.productapi.mapper.ProductMapper;
import co.istad.productapi.repository.CategoryRepository;
import co.istad.productapi.repository.ProductRepository;
import co.istad.productapi.repository.TagRepository;
import co.istad.productapi.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductServiceImpl implements ProductService {


   private final ProductRepository productRepository;
   private final CategoryRepository categoryRepository;
   private final TagRepository tagRepository;

   private final ProductMapper productMapper;

    @Override
    public List<ProductResponse> findAllProducts() {

        return productRepository.findAll()
                .stream()
                .map(productMapper::mapToResponse)
                .toList();
    }

    @Override
    public Page<ProductResponse> findAllProducts(Pageable pageable, ProductFilter filter ) {
        Specification<Product> spec = ProductSpecification.filterProduct(filter);
        return productRepository.findAll(spec, pageable)
               .map(productMapper::mapToResponse);
    }

    @Override
    public ProductResponse createProduct(ProductRequest request) {

        var product = productMapper.mapToProduct(request);


        product.setIsAvailable(true);


        var category = categoryRepository.findById(request.categoryId()).orElseThrow(
                ()-> new NoSuchElementException("Category with id = "+request.categoryId()+ " not found! ")
        );
        product.setCategory(category);


        if(request.tagIds() != null &&  !request.tagIds().isEmpty()) {
            Set<Tag> tags = request.tagIds().stream()
                    .map(tagId -> tagRepository.findById(tagId).orElseThrow(
                            ()-> new NoSuchElementException("Tag with id = "+tagId+ " not found! ")
                    ))
                    .collect(Collectors.toSet());
            product.setTags(tags);
        }


        return productMapper.mapToResponse(productRepository.save(product));

    }


    @Override
    public ProductResponse findProductById(Integer id) {
       var product =  productRepository.findById(id)
               .orElseThrow(()-> new NoSuchElementException("Product with ID = "+id+" not found"));

        return productMapper.mapToResponse(product);
    }

    @Override
    public ProductResponse updateProduct(Integer id , UpdateProductRequest request) {


        var existingProduct = productRepository.findById(id).orElseThrow(()-> new NoSuchElementException("Product with ID = "+id+" not found"));

        if(request.name()!=null)
            existingProduct.setName(request.name());
        if(request.description()!=null)
            existingProduct.setDescription(request.description());
        if(request.price()!=null)
            existingProduct.setPrice(request.price());

        productRepository.save(existingProduct);
        return productMapper.mapToResponse(existingProduct);
    }




    @Override
    public boolean deleteProduct(Integer id) {




        if(productRepository.existsById(id)) {
            productRepository.deleteById(id);
            return true;
        }
        return false;
    }


}
