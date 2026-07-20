package co.istad.productapi.service;

import co.istad.productapi.dto.ProductFilter;
import co.istad.productapi.dto.product.ProductRequest;
import co.istad.productapi.dto.product.ProductResponse;
import co.istad.productapi.dto.product.UpdateProductRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;




public interface ProductService {
    ProductResponse createProduct(ProductRequest product);
    List<ProductResponse> findAllProducts();


    Page<ProductResponse> findAllProducts(Pageable pageable, ProductFilter filter);


    ProductResponse findProductById(Integer id);
    ProductResponse updateProduct(Integer id, UpdateProductRequest request);
    boolean deleteProduct(Integer id);
}
