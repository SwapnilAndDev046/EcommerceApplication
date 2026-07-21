package com.swapnil.ecommerce.service;

import com.swapnil.ecommerce.Entity.*;
import java.util.List;

public interface OrderService {
    Order placeOrder(Long userId, String shippingDetails);

    List<Order> getUserOrders(Long userId);
}
