package com.alan.cms.iot.vo;

import com.alan.cms.common.vo.PageVo;

public class IotControllerVo extends PageVo{

	private int iotControllerId;
	private int companyId;
	private int roomId;
	private String companyName;
	private String roomName;
	private String controllerMacAddress;
	private String controllerPosition;
	private String controllerAlias;

	public int getIotControllerId() {
		return iotControllerId;
	}
	public IotControllerVo setIotControllerId(int iotControllerId) {
		this.iotControllerId = iotControllerId;
		return this;
	}
	public int getCompanyId() {
		return companyId;
	}
	public IotControllerVo setCompanyId(int companyId) {
		this.companyId = companyId;
		return this;
	}
	public int getRoomId() {
		return roomId;
	}
	public IotControllerVo setRoomId(int roomId) {
		this.roomId = roomId;
		return this;
	}
	public String getCompanyName() {
		return companyName;
	}
	public IotControllerVo setCompanyName(String companyName) {
		this.companyName = companyName;
		return this;
	}
	public String getRoomName() {
		return roomName;
	}
	public IotControllerVo setRoomName(String roomName) {
		this.roomName = roomName;
		return this;
	}
	public String getControllerMacAddress() {
		return controllerMacAddress;
	}
	public IotControllerVo setControllerMacAddress(String controllerMacAddress) {
		this.controllerMacAddress = controllerMacAddress;
		return this;
	}
	public String getControllerPosition() {
		return controllerPosition;
	}
	public IotControllerVo setControllerPosition(String controllerPosition) {
		this.controllerPosition = controllerPosition;
		return this;
	}
	public String getControllerAlias() {
		return controllerAlias;
	}
	public IotControllerVo setControllerAlias(String controllerAlias) {
		this.controllerAlias = controllerAlias;
		return this;
	}
	@Override
	public String toString() {
		return "IotControllerVo [iotControllerId=" + iotControllerId + ", companyId=" + companyId + ", roomId=" + roomId
				+ ", companyName=" + companyName + ", roomName=" + roomName + ", controllerMacAddress="
				+ controllerMacAddress + ", controllerPosition=" + controllerPosition + ", controllerAlias="
				+ controllerAlias + "]";
	}

}
