package com.alan.mall.shopping.vo;

public class OrderDetailVo extends OrderVo{
	
	private int orderDetailId = 0;
	private int orderId = 0;
	private int productId = 0;
	private int orderDetailQuantity = 0;
	private int orderDetailPrice = 0;
	private String productNameDefault = "";
	
	//multi lang을 위한 alias
	private String productName = "";
	
	public int getOrderDetailId() {
		return orderDetailId;
	}
	public void setOrderDetailId(int orderDetailId) {
		this.orderDetailId = orderDetailId;
	}
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public int getProductId() {
		return productId;
	}
	public void setProductId(int productId) {
		this.productId = productId;
	}
	public int getOrderDetailQuantity() {
		return orderDetailQuantity;
	}
	public void setOrderDetailQuantity(int orderDetailQuantity) {
		this.orderDetailQuantity = orderDetailQuantity;
	}
	public int getOrderDetailPrice() {
		return orderDetailPrice;
	}
	public void setOrderDetailPrice(int orderDetailPrice) {
		this.orderDetailPrice = orderDetailPrice;
	}
	public String getProductNameDefault() {
		return productNameDefault;
	}
	public void setProductNameDefault(String productNameDefault) {
		this.productNameDefault = productNameDefault;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	@Override
	public String toString() {
		return "OrderDetailVo [orderDetailId=" + orderDetailId + ", orderId=" + orderId + ", productId=" + productId
				+ ", orderDetailQuantity=" + orderDetailQuantity + ", orderDetailPrice=" + orderDetailPrice
				+ ", productNameDefault=" + productNameDefault + ", productName=" + productName + "]";
	}

	
}
