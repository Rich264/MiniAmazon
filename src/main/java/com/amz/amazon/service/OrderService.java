package com.amz.amazon.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.amz.amazon.entity.Order;
import com.amz.amazon.entity.OrderStatus;
import com.amz.amazon.entity.User;
import com.amz.amazon.repository.OrderRepository;
import com.amz.amazon.repository.UserRepository;

@Service
public class OrderService {

	@Autowired
	private OrderRepository orderRepository;

	@Autowired
	private UserRepository userRepository;
	
	// Place Order
    public Order placeOrder(Long userId,
                            double totalAmount) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found"));

        Order order = new Order();

        order.setUser(user);
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(OrderStatus.PLACED);
        order.setTotalAmount(totalAmount);

        return orderRepository.save(order);
    }

    // Get Order By Id
    public Order getOrderById(Long orderId) {

        return orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Order not found"));
    }

    // Get All Orders
    public List<Order> getAllOrders() {

        return orderRepository.findAll();
    }

    // Get Orders By User
    public List<Order> getOrdersByUserId(
            Long userId) {

        return orderRepository.findByUserId(userId);
    }

    // Update Order Status
    public Order updateOrderStatus(
            Long orderId,
            OrderStatus status) {

        Order order =
                orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Order not found"));

        order.setStatus(status);

        return orderRepository.save(order);
    }

    // Cancel Order
    public Order cancelOrder(Long orderId) {

        Order order =
                orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Order not found"));

        order.setStatus(
                OrderStatus.CANCELLED);

        return orderRepository.save(order);
    }
	
}
