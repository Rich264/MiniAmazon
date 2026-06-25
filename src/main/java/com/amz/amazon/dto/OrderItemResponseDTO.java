package com.amz.amazon.dto;

public class OrderItemResponseDTO {

	private Long productId;
	private String productName;
	private double price;
	private int quantity;
	private double totalprice;
	
	public OrderItemResponseDTO() {
	}

	public OrderItemResponseDTO(Long productId, String productName, double price, int quantity, double totalprice) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.price = price;
		this.quantity = quantity;
		this.totalprice = totalprice;
	}

	public Long getProductId() {
		return productId;
	}

	public void setProductId(Long productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public double getTotalprice() {
		return totalprice;
	}

	public void setTotalprice(double totalprice) {
		this.totalprice = totalprice;
	}
	
	
}
