package com.swapnil.ecommerce.controller;

import com.swapnil.ecommerce.dto.OrderRequest;
import com.swapnil.ecommerce.Entity.*;
import com.swapnil.ecommerce.repository.OrderItemRepository;
import com.swapnil.ecommerce.service.OrderService;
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
@RequestMapping("/api")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private UserService userService;

    @Autowired
    private OrderItemRepository orderItemRepository;

    private Long getUserId(UserDetails userDetails) {
        return userService.findByEmail(userDetails.getUsername()).get().getId();
    }

    @PostMapping("/placeorder")
    public ResponseEntity<?> placeOrder(@RequestBody OrderRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        try {
            Long userId = getUserId(userDetails);
            Order order = orderService.placeOrder(userId, request.getShippingDetails());
            return ResponseEntity.status(201)
                    .body(Map.of("msg", "Order placed successfully.", "order_id", order.getId()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("msg", e.getMessage()));
        }
    }

    @GetMapping("/getorders")
    public ResponseEntity<?> getOrders(@AuthenticationPrincipal UserDetails userDetails) {
        Long userId = getUserId(userDetails);
        List<Order> orders = orderService.getUserOrders(userId);

        if (orders.isEmpty()) {
            return ResponseEntity.status(404).body(Map.of("msg", "No orders found."));
        }

        List<Map<String, Object>> orderList = new ArrayList<>();
        for (Order order : orders) {
            Map<String, Object> orderDetails = new HashMap<>();
            orderDetails.put("order_id", order.getId());
            orderDetails.put("order_date", order.getOrderDate());
            orderDetails.put("shipping_details", order.getShippingDetails());
            orderDetails.put("status", order.getStatus());

            List<Map<String, Object>> items = new ArrayList<>();
            List<OrderItem> orderItems = orderItemRepository.findByOrderId(order.getId());

            for (OrderItem item : orderItems) {
                Map<String, Object> itemDetail = new HashMap<>();
                itemDetail.put("product_id", item.getProduct().getId());
                itemDetail.put("name", item.getProduct().getName());
                itemDetail.put("description", item.getProduct().getDescription());
                itemDetail.put("price", item.getProduct().getPrice());
                items.add(itemDetail);
            }
            orderDetails.put("items", items);
            orderList.add(orderDetails);
        }

        return ResponseEntity.ok(orderList);
    }
}
