package com.amz.amazon.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.amz.amazon.entity.Order;
import com.amz.amazon.entity.OrderStatus;
import com.amz.amazon.entity.Product;
import com.amz.amazon.service.OrderService;
import com.amz.amazon.service.ProductService;

@RestController
@RequestMapping("/admin")
public class AdminController {

	@Autowired
    private ProductService productService;

    @Autowired
    private OrderService orderService;

    // ADD PRODUCT
    @PostMapping("/products")
    public Product addProduct(
            @RequestBody Product product) {

        return productService.addProduct(product);
    }

    // UPDATE PRODUCT
    @PutMapping("/products/{id}")
    public Product updateProduct(
            @PathVariable Long id,
            @RequestBody Product product) {

        return productService.updateProduct(
                id,
                product);
    }

    // DELETE PRODUCT
    @DeleteMapping("/products/{id}")
    public String deleteProduct(
            @PathVariable Long id) {

        productService.deleteProduct(id);

        return "Product deleted successfully";
    }

    // VIEW ALL ORDERS
    @GetMapping("/orders")
    public List<Order> getAllOrders() {

        return orderService.getAllOrders();
    }

    // UPDATE ORDER STATUS
    @PutMapping("/orders/{id}")
    public Order updateOrderStatus(
            @PathVariable Long id,
            @RequestParam OrderStatus status) {

        return orderService.updateOrderStatus(
                id,
                status);
    }
}
