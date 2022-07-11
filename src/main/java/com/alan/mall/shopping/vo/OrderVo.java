package com.alan.mall.shopping.vo;

import com.alan.cms.common.vo.PageVo;

public class OrderVo extends PageVo{
	private int orderId = 0;
	private int companyId = 0;
	private String companyName = "";
	private int roomId = 0;
	private String roomName = "";
	private int orderTotalPrice = 0;
	private String orderStatus = "";
	private String orderCode = "";
	private String orderPerson = "";
	private String orderPhone = "";
	private String receiptStatus = "";
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public int getCompanyId() {
		return companyId;
	}
	public void setCompanyId(int companyId) {
		this.companyId = companyId;
	}
	public int getRoomId() {
		return roomId;
	}
	public void setRoomId(int roomId) {
		this.roomId = roomId;
	}
	public int getOrderTotalPrice() {
		return orderTotalPrice;
	}
	public void setOrderTotalPrice(int orderTotalPrice) {
		this.orderTotalPrice = orderTotalPrice;
	}
	public String getOrderStatus() {
		return orderStatus;
	}
	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public String getRoomName() {
		return roomName;
	}
	public void setRoomName(String roomName) {
		this.roomName = roomName;
	}
	public String getOrderCode() {
		return orderCode;
	}
	public void setOrderCode(String orderCode) {
		this.orderCode = orderCode;
	}
	public String getOrderPerson() {
		return orderPerson;
	}
	public void setOrderPerson(String orderPerson) {
		this.orderPerson = orderPerson;
	}
	public String getOrderPhone() {
		return orderPhone;
	}
	public void setOrderPhone(String orderPhone) {
		this.orderPhone = orderPhone;
	}
	
	public String getReceiptStatus() {
		return receiptStatus;
	}
	public void setReceiptStatus(String receiptStatus) {
		this.receiptStatus = receiptStatus;
	}
	@Override
	public String toString() {
		return "OrderVo [orderId=" + orderId + ", companyId=" + companyId + ", companyName=" + companyName + ", roomId="
				+ roomId + ", roomName=" + roomName + ", orderTotalPrice=" + orderTotalPrice + ", orderStatus="
				+ orderStatus + ", orderCode=" + orderCode + ", orderPerson=" + orderPerson + ", orderPhone="
				+ orderPhone + ", receiptStatus=" + receiptStatus + "]";
	}
	
	
	
	
}
