package com.swapnil.ecommerce.service;

import com.swapnil.ecommerce.Entity.*;
import java.util.List;
import java.util.Optional;

public interface ProductService {
    Product addProduct(Product product);

    Product updateProduct(Long id, Product product);

    void deleteProduct(Long id);

    List<Product> getAllProducts();

    Optional<Product> getProductById(Long id);
}
