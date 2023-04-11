package com.alan.mall.shopping.vo;

import com.alan.cms.common.vo.PageVo;

import io.swagger.v3.oas.annotations.media.Schema;

public class OrderVo extends PageVo{
	@Schema(description = "주문 아이디")
	private int orderId = 0;
	@Schema(description = "업체 아이디")
	private int companyId = 0;
	@Schema(description = "업체 이름")
	private String companyName = "";
	@Schema(description = "방 아이디")
	private int roomId = 0;
	@Schema(description = "방 이름")
	private String roomName = "";
	@Schema(description = "주문 총 금액")
	private int orderTotalPrice = 0;
	@Schema(description = "주문 상태")
	private String orderStatus = "";
	@Schema(description = "주문 코드")
	private String orderCode = "";
	@Schema(description = "주문 고객")
	private String orderPerson = "";
	@Schema(description = "주문 고객 핸드폰 번호")
	private String orderPhone = "";
	@Schema(description = "수령 상태")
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
