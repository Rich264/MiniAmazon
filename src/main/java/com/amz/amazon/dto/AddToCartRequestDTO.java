package com.amz.amazon.dto;

public class AddToCartRequestDTO {

	private Long productId;
	private int quantity;
	
	public AddToCartRequestDTO(Long productId, int quantity) {
		super();
		this.productId = productId;
		this.quantity = quantity;
	}
	public AddToCartRequestDTO() {
	}
	public Long getProductId() {
		return productId;
	}
	public void setProductId(Long productId) {
		this.productId = productId;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
	
}
