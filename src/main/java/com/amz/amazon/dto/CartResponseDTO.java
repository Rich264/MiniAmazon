package com.amz.amazon.dto;

import java.util.List;

public class CartResponseDTO {

	private Long userId;
    private List<CartItemResponseDTO> items;
    private double totalAmount;
	public CartResponseDTO() {
	}
	public CartResponseDTO(Long userId, List<CartItemResponseDTO> items, double totalAmount) {
		super();
		this.userId = userId;
		this.items = items;
		this.totalAmount = totalAmount;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public List<CartItemResponseDTO> getItems() {
		return items;
	}
	public void setItems(List<CartItemResponseDTO> items) {
		this.items = items;
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
    
    
}
