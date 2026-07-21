package com.swapnil.ecommerce.service;

import com.swapnil.ecommerce.Entity.CartItem;
import java.util.List;

public interface CartService {
    void addToCart(Long userId, Long productId);

    void removeFromCart(Long userId, Long productId);

    List<CartItem> getCartItems(Long userId);

    Double getCartTotal(Long userId);

    void clearCart(Long userId);
}
