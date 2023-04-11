package com.alan.api.maid.vo;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "모바일 앱 방의 건물 타입 관련 Vo")
public class ApiRoomTypeVo {

	@Schema(description = "방 타입 아이디")
	private int roomTypeId;
	@Schema(description = "방 타입 코드")
	private String roomTypeCode;
	@Schema(description = "방 타입 이름")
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
