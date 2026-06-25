package com.amz.amazon.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.amz.amazon.entity.Order;
import com.amz.amazon.entity.OrderStatus;
import com.amz.amazon.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

	@Autowired
    private OrderService orderService;

    // Place Order
    @PostMapping("/place")
    public Order placeOrder(
            @RequestParam Long userId,
            @RequestParam double totalAmount) {

        return orderService.placeOrder(
                userId,
                totalAmount);
    }

    // Get Order By Id
    @GetMapping("/{orderId}")
    public Order getOrderById(
            @PathVariable Long orderId) {

        return orderService.getOrderById(
                orderId);
    }

    // Get All Orders
    @GetMapping
    public List<Order> getAllOrders() {

        return orderService.getAllOrders();
    }

    // Get Orders By User
    @GetMapping("/user/{userId}")
    public List<Order> getOrdersByUserId(
            @PathVariable Long userId) {

        return orderService.getOrdersByUserId(
                userId);
    }

    // Update Status
    @PutMapping("/{orderId}/status")
    public Order updateStatus(
            @PathVariable Long orderId,
            @RequestParam OrderStatus status) {

        return orderService.updateOrderStatus(
                orderId,
                status);
    }

    // Cancel Order
    @PutMapping("/cancel/{orderId}")
    public Order cancelOrder(
            @PathVariable Long orderId) {

        return orderService.cancelOrder(
                orderId);
    }
}
