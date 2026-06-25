package com.amz.amazon.dto;

import java.time.LocalDateTime;
import java.util.List;

public class OrderResponseDTO {

	private Long orderId;
    private Long userId;
    private List<OrderItemResponseDTO> items;
    private double totalAmount;
    private String status;
    private LocalDateTime orderDate;
    
	public OrderResponseDTO() {
	}

	public OrderResponseDTO(Long orderId, Long userId, List<OrderItemResponseDTO> items, double totalAmount,
			String status, LocalDateTime orderDate) {
		super();
		this.orderId = orderId;
		this.userId = userId;
		this.items = items;
		this.totalAmount = totalAmount;
		this.status = status;
		this.orderDate = orderDate;
	}

	public Long getOrderId() {
		return orderId;
	}

	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public List<OrderItemResponseDTO> getItems() {
		return items;
	}

	public void setItems(List<OrderItemResponseDTO> items) {
		this.items = items;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public LocalDateTime getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(LocalDateTime orderDate) {
		this.orderDate = orderDate;
	}
    
    
}
