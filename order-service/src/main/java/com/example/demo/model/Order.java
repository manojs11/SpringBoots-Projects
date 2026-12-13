package com.example.demo.model;

public class Order {

	private Long orderId;
	private String productName;
	private double amount;
	private Long userId;

	public Order() {
	}

	public Order(Long orderId, String productName, double amount, Long userId) {
		this.orderId = orderId;
		this.productName = productName;
		this.amount = amount;
		this.userId = userId;
	}

	public Long getOrderId() {
		return orderId;
	}

	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}
}