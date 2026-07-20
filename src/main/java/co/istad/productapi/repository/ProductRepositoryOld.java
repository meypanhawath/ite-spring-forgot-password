package co.istad.productapi.repository;


import co.istad.productapi.entity.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Repository
public class ProductRepositoryOld {


 private final List<Product> productList = new ArrayList<>();





    public List<Product> getAllProducts() {
        return productList;
    }

    public Product createProduct(Product product) {
        productList.add(product);
        return product;
    }


    public Product findProductById(Integer id ) {
        return  productList.stream()
                .filter(product -> product.getId() == id)
                .findFirst()
                .orElseThrow(
                        ()-> new NoSuchElementException("Product with ID="+id+" Not Found!")
                );
    }
    public boolean deleteProductById(Integer id) {
        return productList
                .removeIf(product -> product.getId() == id);
    }


    public Product updateProduct(Product updateProduct ){
        for(int i = 0 ; i<productList.size(); i++){
            var product = productList.get(i);
            if(product.getId() == updateProduct.getId()){
                productList.set(i, updateProduct);
                return updateProduct;
            }
        }
        return null;
    }
}
