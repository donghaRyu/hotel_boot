package com.alan.mall.shopping.vo;

import io.swagger.v3.oas.annotations.media.Schema;

public class OrderDetailVo extends OrderVo{
	@Schema(description = "주문 상세정보 아이디")
	private int orderDetailId = 0;
	@Schema(description = "주문 아이디")
	private int orderId = 0;
	@Schema(description = "상품 아이디")
	private int productId = 0;
	@Schema(description = "주문 수량")
	private int orderDetailQuantity = 0;
	@Schema(description = "주문 금액")
	private int orderDetailPrice = 0;
	@Schema(description = "상품 이름(기본)")
	private String productNameDefault = "";
	
	//multi lang을 위한 alias
	@Schema(description = "상품 이름")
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
