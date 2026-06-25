package com.amz.amazon.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.amz.amazon.entity.Cart;
import com.amz.amazon.entity.CartItem;
import com.amz.amazon.entity.Product;
import com.amz.amazon.entity.User;
import com.amz.amazon.exception.CartEmptyException;
import com.amz.amazon.exception.ProductNotFoundException;
import com.amz.amazon.repository.CartItemRepository;
import com.amz.amazon.repository.CartRepository;
import com.amz.amazon.repository.ProductRepository;
import com.amz.amazon.repository.UserRepository;

@Service
public class CartService {
	@Autowired
    private CartRepository cartRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

	// Get Cart By User Id
	public Cart getCartByUserId(Long userId) {

		return cartRepository.findByUserId(userId)
				.orElseThrow(() ->
						new CartEmptyException(
								"Cart not found for user id : " + userId));
	}

	// Get Cart By Cart Id
	public Cart getCartById(Long cartId) {

		return cartRepository.findById(cartId)
				.orElseThrow(() ->
						new CartEmptyException(
								"Cart not found"));
	}

	// Save Cart
	public Cart saveCart(Cart cart) {
		return cartRepository.save(cart);
	}

	// Get All Carts
	public List<Cart> getAllCarts() {
		return cartRepository.findAll();
	}

	// Delete Cart
	public void deleteCart(Long cartId) {

		Cart cart = cartRepository.findById(cartId)
				.orElseThrow(() ->
						new CartEmptyException(
								"Cart not found"));

		cartRepository.delete(cart);
	}
 



//Add Product To Cart
public Cart addToCart(Long userId,
                      Long productId,
                      int quantity) {

    User user = userRepository.findById(userId)
            .orElseThrow(() ->
                    new RuntimeException("User not found"));

    Product product = productRepository.findById(productId)
            .orElseThrow(() ->
                    new ProductNotFoundException("Product not found"));

    Cart cart = cartRepository.findByUserId(userId)
            .orElseGet(() -> {
                Cart newCart = new Cart();
                newCart.setUser(user);
                return cartRepository.save(newCart);
            });

    CartItem cartItem = new CartItem();
    cartItem.setCart(cart);
    cartItem.setProduct(product);
    cartItem.setQuantity(quantity);

    cartItemRepository.save(cartItem);

    cart.getItems().add(cartItem);

    return cartRepository.save(cart);
}

// Remove Item From Cart
public void removeFromCart(Long cartItemId) {

    CartItem item = cartItemRepository.findById(cartItemId)
            .orElseThrow(() ->
                    new CartEmptyException("Cart item not found"));

    cartItemRepository.delete(item);
}

// Update Quantity
public CartItem updateQuantity(Long cartItemId,
                               int quantity) {

    CartItem item = cartItemRepository.findById(cartItemId)
            .orElseThrow(() ->
                    new CartEmptyException("Cart item not found"));

    item.setQuantity(quantity);

    return cartItemRepository.save(item);
}



// Clear Cart
public void clearCart(Long userId) {

    Cart cart = cartRepository.findByUserId(userId)
            .orElseThrow(() ->
                    new CartEmptyException("Cart not found"));

    cart.getItems().clear();

    cartRepository.save(cart);
}
}
