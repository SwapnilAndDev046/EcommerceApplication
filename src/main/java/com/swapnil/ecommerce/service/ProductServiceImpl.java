package com.swapnil.ecommerce.service;

import com.swapnil.ecommerce.Entity.*;
import com.swapnil.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Product updateProduct(Long id, Product productDetails) {
        Product product = productRepository.findById(id).orElse(null);
        if (product != null) {
            if (productDetails.getName() != null)
                product.setName(productDetails.getName());
            if (productDetails.getDescription() != null)
                product.setDescription(productDetails.getDescription());
            if (productDetails.getPrice() != null)
                product.setPrice(productDetails.getPrice());
            if (productDetails.getCategory() != null)
                product.setCategory(productDetails.getCategory());
            return productRepository.save(product);
        }
        return null;
    }

    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }
}
