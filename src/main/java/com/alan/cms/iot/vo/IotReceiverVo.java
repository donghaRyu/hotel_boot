package com.alan.cms.iot.vo;

import com.alan.cms.common.vo.PageVo;

public class IotReceiverVo extends PageVo {

	private int iotReceiverId;
	private int companyId;
	private int roomId;
	private String companyName;
	private String roomName;
	private String receiverMacAddress;
	private String receiverPosition;
	private String receiverAlias;

	public int getIotReceiverId() {
		return iotReceiverId;
	}
	public IotReceiverVo setIotReceiverId(int iotReceiverId) {
		this.iotReceiverId = iotReceiverId;
		return this;
	}
	public int getCompanyId() {
		return companyId;
	}
	public IotReceiverVo setCompanyId(int companyId) {
		this.companyId = companyId;
		return this;
	}
	public int getRoomId() {
		return roomId;
	}
	public IotReceiverVo setRoomId(int roomId) {
		this.roomId = roomId;
		return this;
	}
	public String getCompanyName() {
		return companyName;
	}
	public IotReceiverVo setCompanyName(String companyName) {
		this.companyName = companyName;
		return this;
	}
	public String getRoomName() {
		return roomName;
	}
	public IotReceiverVo setRoomName(String roomName) {
		this.roomName = roomName;
		return this;
	}
	public String getReceiverMacAddress() {
		return receiverMacAddress;
	}
	public IotReceiverVo setReceiverMacAddress(String receiverMacAddress) {
		this.receiverMacAddress = receiverMacAddress;
		return this;
	}
	public String getReceiverPosition() {
		return receiverPosition;
	}
	public IotReceiverVo setReceiverPosition(String receiverPosition) {
		this.receiverPosition = receiverPosition;
		return this;
	}
	public String getReceiverAlias() {
		return receiverAlias;
	}
	public IotReceiverVo setReceiverAlias(String receiverAlias) {
		this.receiverAlias = receiverAlias;
		return this;
	}
	@Override
	public String toString() {
		return "IotReceiverVo [iotReceiverId=" + iotReceiverId + ", companyId=" + companyId + ", roomId=" + roomId
				+ ", receiverMacAddress=" + receiverMacAddress + ", receiverPosition=" + receiverPosition
				+ ", receiverAlias=" + receiverAlias + "]";
	}


}
