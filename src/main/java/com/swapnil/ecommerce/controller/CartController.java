package com.swapnil.ecommerce.controller;

import com.swapnil.ecommerce.dto.CartRequest;
import com.swapnil.ecommerce.Entity.*;
import com.swapnil.ecommerce.service.CartService;
import com.swapnil.ecommerce.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private UserService userService;

    private Long getUserId(UserDetails userDetails) {
        return userService.findByEmail(userDetails.getUsername()).get().getId();
    }

    @PostMapping("/add")
    public ResponseEntity<?> addToCart(@RequestBody CartRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        try {
            Long userId = getUserId(userDetails);
            cartService.addToCart(userId, request.getProduct_id());
            return ResponseEntity.status(201).body(Map.of("msg", "Product added to cart successfully."));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("msg", e.getMessage()));
        }
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteFromCart(@RequestBody CartRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        try {
            Long userId = getUserId(userDetails);
            cartService.removeFromCart(userId, request.getProduct_id());
            return ResponseEntity.ok(Map.of("msg", "Product removed from cart successfully."));
        } catch (Exception e) {
            return ResponseEntity.status(404).body(Map.of("msg", e.getMessage()));
        }
    }

    @GetMapping("")
    public ResponseEntity<?> getCart(@AuthenticationPrincipal UserDetails userDetails) {
        Long userId = getUserId(userDetails);
        List<CartItem> items = cartService.getCartItems(userId);

        if (items.isEmpty()) {
            return ResponseEntity.status(404).body(Map.of("msg", "Cart is empty."));
        }

        List<Map<String, Object>> cartDetails = new ArrayList<>();
        for (CartItem item : items) {
            Map<String, Object> detail = new HashMap<>();
            detail.put("product_id", item.getProduct().getId());
            detail.put("name", item.getProduct().getName());
            detail.put("description", item.getProduct().getDescription());
            detail.put("price", item.getProduct().getPrice());
            cartDetails.add(detail);
        }

        Double total = cartService.getCartTotal(userId);
        return ResponseEntity.ok(Map.of("cart", cartDetails, "total_amount", total));
    }
}
