package co.istad.productapi.restcontrollers;

import co.istad.productapi.dto.ProductFilter;
import co.istad.productapi.dto.product.ProductRequest;
import co.istad.productapi.dto.product.ProductResponse;
import co.istad.productapi.dto.product.UpdateProductRequest;
import co.istad.productapi.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
public class ProductRestController {
    private final ProductService productService;

    @GetMapping
    public Page<ProductResponse> getProducts(ProductFilter filter, Pageable pageable) {
        return productService.findAllProducts(pageable, filter);
    }




    @GetMapping("/{id}")
    public ProductResponse getProductByID(@PathVariable Integer id) {
        return productService.findProductById(id);
    }
    @PostMapping
    public ProductResponse createProduct(@Valid @RequestBody ProductRequest request){
        return productService.createProduct(request);
    }



    @PatchMapping("/{id}")
    public ProductResponse updateProduct(@PathVariable Integer id, @RequestBody UpdateProductRequest request){
        return productService.updateProduct(id, request);
    }

}
