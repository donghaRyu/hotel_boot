package com.alan.cms.position.vo;

import com.alan.cms.common.vo.PageVo;

public class RoomTypeVo extends PageVo {

	private int roomTypeId;
	private String roomTypeCode;
	private String roomTypeName;
	private String account;
	private int companyId;

	public int getRoomTypeId() {
		return roomTypeId;
	}
	public RoomTypeVo setRoomTypeId(int roomTypeId) {
		this.roomTypeId = roomTypeId;
		return this;
	}
	public String getRoomTypeCode() {
		return roomTypeCode;
	}
	public RoomTypeVo setRoomTypeCode(String roomTypeCode) {
		this.roomTypeCode = roomTypeCode;
		return this;
	}
	public String getRoomTypeName() {
		return roomTypeName;
	}
	public RoomTypeVo setRoomTypeName(String roomTypeName) {
		this.roomTypeName = roomTypeName;
		return this;
	}
	public String getAccount() {
		return account;
	}
	public RoomTypeVo setAccount(String account) {
		this.account = account;
		return this;
	}
	public int getCompanyId() {
		return companyId;
	}
	public RoomTypeVo setCompanyId(int companyId) {
		this.companyId = companyId;
		return this;
	}
}
