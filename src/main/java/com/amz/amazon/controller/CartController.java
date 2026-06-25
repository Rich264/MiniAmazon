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

import com.amz.amazon.entity.Cart;
import com.amz.amazon.entity.CartItem;
import com.amz.amazon.service.CartService;

@RestController
@RequestMapping("/cart")
public class CartController {

	 @Autowired
	    private CartService cartService;

	    // Create Cart
	    @PostMapping
	    public Cart createCart(@RequestBody Cart cart) {
	        return cartService.saveCart(cart);
	    }

	    // Get All Carts
	    @GetMapping
	    public List<Cart> getAllCarts() {
	        return cartService.getAllCarts();
	    }

	    // Get Cart By Cart Id
	    @GetMapping("/{cartId}")
	    public Cart getCartById(@PathVariable Long cartId) {
	        return cartService.getCartById(cartId);
	    }

	    // Get Cart By User Id
	    @GetMapping("/user/{userId}")
	    public Cart getCartByUserId(@PathVariable Long userId) {
	        return cartService.getCartByUserId(userId);
	    }

	    // Delete Cart
	    @DeleteMapping("/{cartId}")
	    public String deleteCart(@PathVariable Long cartId) {

	        cartService.deleteCart(cartId);

	        return "Cart deleted successfully";
	    }

	    // Add Product To Cart
	    @PostMapping("/add")
	    public Cart addToCart(
	            @RequestParam Long userId,
	            @RequestParam Long productId,
	            @RequestParam int quantity) {

	        return cartService.addToCart(
	                userId,
	                productId,
	                quantity);
	    }

	    // Remove Item From Cart
	    @DeleteMapping("/remove/{cartItemId}")
	    public String removeFromCart(
	            @PathVariable Long cartItemId) {

	        cartService.removeFromCart(cartItemId);

	        return "Item removed from cart";
	    }

	    // Update Quantity
	    @PutMapping("/update/{cartItemId}")
	    public CartItem updateQuantity(
	            @PathVariable Long cartItemId,
	            @RequestParam int quantity) {

	        return cartService.updateQuantity(
	                cartItemId,
	                quantity);
	    }

	    // Clear Cart
	    @DeleteMapping("/clear/{userId}")
	    public String clearCart(
	            @PathVariable Long userId) {

	        cartService.clearCart(userId);

	        return "Cart cleared successfully";
	    }
}
