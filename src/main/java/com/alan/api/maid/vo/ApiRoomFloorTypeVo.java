package com.alan.api.maid.vo;

public class ApiRoomFloorTypeVo {

	private int roomFloorTypeId;
	private String roomFloorTypeCode;
	private String roomFloorTypeName;

	public int getRoomFloorTypeId() {
		return roomFloorTypeId;
	}
	public ApiRoomFloorTypeVo setRoomFloorTypeId(int roomFloorTypeId) {
		this.roomFloorTypeId = roomFloorTypeId;
		return this;
	}
	public String getRoomFloorTypeCode() {
		return roomFloorTypeCode;
	}
	public ApiRoomFloorTypeVo setRoomFloorTypeCode(String roomFloorTypeCode) {
		this.roomFloorTypeCode = roomFloorTypeCode;
		return this;
	}
	public String getRoomFloorTypeName() {
		return roomFloorTypeName;
	}
	public ApiRoomFloorTypeVo setRoomFloorTypeName(String roomFloorTypeName) {
		this.roomFloorTypeName = roomFloorTypeName;
		return this;
	}

}
