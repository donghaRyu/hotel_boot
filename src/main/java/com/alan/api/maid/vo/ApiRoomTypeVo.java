package com.alan.api.maid.vo;

public class ApiRoomTypeVo {

	private int roomTypeId;
	private String roomTypeCode;
	private String roomTypeName;

	public int getRoomTypeId() {
		return roomTypeId;
	}
	public ApiRoomTypeVo setRoomTypeId(int roomTypeId) {
		this.roomTypeId = roomTypeId;
		return this;
	}
	public String getRoomTypeCode() {
		return roomTypeCode;
	}
	public ApiRoomTypeVo setRoomTypeCode(String roomTypeCode) {
		this.roomTypeCode = roomTypeCode;
		return this;
	}
	public String getRoomTypeName() {
		return roomTypeName;
	}
	public ApiRoomTypeVo setRoomTypeName(String roomTypeName) {
		this.roomTypeName = roomTypeName;
		return this;
	}

}
