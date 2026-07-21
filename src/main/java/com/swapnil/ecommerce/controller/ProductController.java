package com.swapnil.ecommerce.controller;

import com.swapnil.ecommerce.Entity.*;
import com.swapnil.ecommerce.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/addproduct")
    public ResponseEntity<?> addProduct(@RequestBody Product product) {
        if (product.getName() == null || product.getPrice() == null) {
            return ResponseEntity.badRequest().body(Map.of("msg", "Name and price are required."));
        }
        Product newProduct = productService.addProduct(product);
        return ResponseEntity.status(201)
                .body(Map.of("msg", "Product added successfully.", "product_id", newProduct.getId()));
    }

    @PutMapping("/updateproduct/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        Product updatedProduct = productService.updateProduct(id, product);
        if (updatedProduct == null) {
            return ResponseEntity.status(404).body(Map.of("msg", "Product not found."));
        }
        return ResponseEntity.ok(Map.of("msg", "Product updated successfully."));
    }

    @DeleteMapping("/deleteproduct/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id) {
        if (productService.getProductById(id).isEmpty()) {
            return ResponseEntity.status(404).body(Map.of("msg", "Product not found."));
        }
        productService.deleteProduct(id);
        return ResponseEntity.ok(Map.of("msg", "Product deleted successfully."));
    }

    @GetMapping("/products")
    public ResponseEntity<?> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        if (products.isEmpty()) {
            return ResponseEntity.status(404).body(Map.of("msg", "No products found."));
        }
        return ResponseEntity.ok(products);
    }
}
