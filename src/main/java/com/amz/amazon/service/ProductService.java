package com.amz.amazon.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.amz.amazon.entity.Product;
import com.amz.amazon.exception.ProductNotFoundException;
import com.amz.amazon.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	private ProductRepository productRepository;

	// Get All Products
	public List<Product> getAllProducts() {
		return productRepository.findAll();
	}

	// Get Product By Id
	public Product getProductById(Long id) {
		return productRepository.findById(id)
				.orElseThrow(() ->
				new ProductNotFoundException("Product not found with id : " + id));
	}

	// Add Product
	public Product addProduct(Product product) {
		return productRepository.save(product);
	}

	// Update Product
	public Product updateProduct(Long id, Product updatedProduct) {

		Product existingProduct = productRepository.findById(id)
				.orElseThrow(() ->
				new ProductNotFoundException("Product not found with id : " + id));

		existingProduct.setName(updatedProduct.getName());
		existingProduct.setDescription(updatedProduct.getDescription());
		existingProduct.setPrice(updatedProduct.getPrice());
		existingProduct.setStock(updatedProduct.getStock());
		existingProduct.setCategory(updatedProduct.getCategory());

		return productRepository.save(existingProduct);
	}

	// Delete Product
	public void deleteProduct(Long id) {

		Product product = productRepository.findById(id)
				.orElseThrow(() ->
				new ProductNotFoundException("Product not found with id : " + id));

		productRepository.delete(product);
	}
}
