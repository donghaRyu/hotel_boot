package com.alan.cms.log.vo;

import java.util.Date;

import com.alan.cms.common.vo.PageVo;

public class RoomNotiLogVo extends PageVo{
	private int roomNotiLogId;
	private String roomNotiType;
	private String roomNotiFlag;
	private int roomId;
	private String roomName;
	private int companyId;
	private String companyName;
	private Date registerDate;
	private String roomMacAddress;

	public int getRoomNotiLogId() {
		return roomNotiLogId;
	}
	public RoomNotiLogVo setRoomNotiLogId(int roomNotiLogId) {
		this.roomNotiLogId = roomNotiLogId;
		return this;
	}
	public String getRoomNotiType() {
		return roomNotiType;
	}
	public RoomNotiLogVo setRoomNotiType(String roomNotiType) {
		this.roomNotiType = roomNotiType;
		return this;
	}
	public String getRoomNotiFlag() {
		return roomNotiFlag;
	}
	public RoomNotiLogVo setRoomNotiFlag(String roomNotiFlag) {
		this.roomNotiFlag = roomNotiFlag;
		return this;
	}
	public int getRoomId() {
		return roomId;
	}
	public RoomNotiLogVo setRoomId(int roomId) {
		this.roomId = roomId;
		return this;
	}
	public String getRoomName() {
		return roomName;
	}
	public RoomNotiLogVo setRoomName(String roomName) {
		this.roomName = roomName;
		return this;
	}
	public int getCompanyId() {
		return companyId;
	}
	public RoomNotiLogVo setCompanyId(int companyId) {
		this.companyId = companyId;
		return this;
	}
	public String getCompanyName() {
		return companyName;
	}
	public RoomNotiLogVo setCompanyName(String companyName) {
		this.companyName = companyName;
		return this;
	}
	public Date getRegisterDate() {
		return registerDate;
	}
	public RoomNotiLogVo setRegisterDate(Date registerDate) {
		this.registerDate = registerDate;
		return this;
	}
	public String getRoomMacAddress() {
		return roomMacAddress;
	}
	public RoomNotiLogVo setRoomMacAddress(String roomMacAddress) {
		this.roomMacAddress = roomMacAddress;
		return this;
	}
}
